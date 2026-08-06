$content = Get-Content evidencias\allure-report\index.html -Raw
$pattern = '<script[^>]*src="data:text/javascript;base64,([A-Za-z0-9+/=]+)"[^>]*></script>'
$matches = [regex]::Matches($content, $pattern)
$m = $matches[2]
$b64 = $m.Groups[1].Value
$bytes = [Convert]::FromBase64String($b64)
$text = [System.Text.Encoding]::UTF8.GetString($bytes)
$idx = $text.IndexOf('octet-stream')
$start = [Math]::Max(0, $idx - 400)
$len = [Math]::Min(800, $text.Length - $start)
Write-Output $text.Substring($start, $len)
