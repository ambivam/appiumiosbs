# PowerShell script to check BrowserStack account status
$username = "rajanikanthbathu_WUnhdY"
$accessKey = "KEHb8pPZskzWaixebkbH"

# Create credentials
$credentials = [Convert]::ToBase64String([Text.Encoding]::ASCII.GetBytes("${username}:${accessKey}"))

Write-Host "Checking BrowserStack account status..." -ForegroundColor Yellow

try {
    # Check account plan
    $planResponse = Invoke-RestMethod -Uri "https://api-cloud.browserstack.com/app-automate/plan.json" `
        -Headers @{"Authorization" = "Basic $credentials"}
    
    Write-Host "Account Plan:" -ForegroundColor Green
    Write-Host "  Parallel Sessions: $($planResponse.parallel_sessions_max_allowed)" -ForegroundColor White
    Write-Host "  Running Sessions: $($planResponse.parallel_sessions_running)" -ForegroundColor White
    Write-Host "  Queued Sessions: $($planResponse.queued_sessions)" -ForegroundColor White
    
    # Check recent apps
    $appsResponse = Invoke-RestMethod -Uri "https://api-cloud.browserstack.com/app-automate/recent_apps" `
        -Headers @{"Authorization" = "Basic $credentials"}
    
    Write-Host "`nRecent Apps:" -ForegroundColor Green
    foreach ($app in $appsResponse) {
        Write-Host "  App: $($app.app_name) - URL: $($app.app_url)" -ForegroundColor White
        Write-Host "  Uploaded: $($app.uploaded_at)" -ForegroundColor Gray
    }
    
} catch {
    Write-Host "Error checking account: $($_.Exception.Message)" -ForegroundColor Red
    if ($_.Exception.Response) {
        $reader = New-Object System.IO.StreamReader($_.Exception.Response.GetResponseStream())
        $responseBody = $reader.ReadToEnd()
        Write-Host "Response: $responseBody" -ForegroundColor Red
    }
}
