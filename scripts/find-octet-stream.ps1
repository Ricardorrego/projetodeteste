$content = Get-Content evidencias\allure-report\index.html -Raw
$pattern = '<script[^>]*src="data:text/javascript;base64,([A-Za-z0-9+/=]+)"[^>]*></script>'
$matches = [regex]::Matches($content, $pattern)
Write-Output "Total script blocks: $($matches.Count)"
$idx = 0
foreach ($m in $matches) {
  $b64 = $m.Groups[1].Value
  $bytes = [Convert]::FromBase64String($b64)
  $text = [System.Text.Encoding]::UTF8.GetString($bytes)
  if ($text -match 'octet-stream') {
    Write-Output "Match in block $idx, length $($text.Length)"
  }
  $idx++
}
