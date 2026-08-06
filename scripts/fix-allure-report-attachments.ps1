<#
.SYNOPSIS
  Post-processes the Allure single-file HTML report to fix blank request/response
  evidence panels (iframe shows nothing because Allure 2.24.0's single-file bundle
  builds the attachment iframe's data: URI with a hardcoded default MIME type of
  "application/octet-stream" instead of the attachment's real "text/html" type,
  so Chrome refuses to render it inline and instead treats it as a download).

  This script patches the embedded app-bundle JavaScript (base64-encoded inside a
  <script src="data:text/javascript;base64,..."> tag in index.html) so the default
  MIME type used to build the attachment source data: URI is "text/html" instead
  of "application/octet-stream". This only changes the *default* used when no
  explicit type is passed (which is exactly the code path used to build the
  iframe/attachment sourceUrl), so it does not affect explicit download links.

.PARAMETER ReportPath
  Path to the generated single-file Allure index.html (default: evidencias\allure-report\index.html)
#>
param(
    [string]$ReportPath = "evidencias\allure-report\index.html"
)

$content = Get-Content $ReportPath -Raw
$pattern = '<script[^>]*src="data:text/javascript;base64,([A-Za-z0-9+/=]+)"[^>]*></script>'
$matches = [regex]::Matches($content, $pattern)

$targetMatch = $null
$decodedText = $null
foreach ($m in $matches) {
    $bytes = [Convert]::FromBase64String($m.Groups[1].Value)
    $text = [System.Text.Encoding]::UTF8.GetString($bytes)
    if ($text.Contains('octet-stream')) {
        $targetMatch = $m
        $decodedText = $text
        break
    }
}

if (-not $targetMatch) {
    Write-Warning "Could not find the app-bundle script containing 'octet-stream' in $ReportPath. No changes made."
    exit 1
}

$needle = '"application/octet-stream"'
$idx = $decodedText.IndexOf($needle)
if ($idx -lt 0) {
    Write-Warning "Expected default MIME literal not found. No changes made."
    exit 1
}

$patchedText = $decodedText.Substring(0, $idx) + '"text/html"' + $decodedText.Substring($idx + $needle.Length)
$patchedB64 = [Convert]::ToBase64String([System.Text.Encoding]::UTF8.GetBytes($patchedText))

$newContent = $content.Substring(0, $targetMatch.Groups[1].Index) + $patchedB64 + $content.Substring($targetMatch.Groups[1].Index + $targetMatch.Groups[1].Length)
Set-Content -Path $ReportPath -Value $newContent -NoNewline -Encoding UTF8

Write-Output "Patched $ReportPath : attachment iframe default MIME type is now text/html (request/response evidence now renders inline)."
