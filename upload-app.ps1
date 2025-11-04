# PowerShell script to upload app to BrowserStack
$username = "rajanikanthbathu_WUnhdY"
$accessKey = "KEHb8pPZskzWaixebkbH"
$appPath = "BStackSampleApp.ipa"

# Create credentials
$credentials = [Convert]::ToBase64String([Text.Encoding]::ASCII.GetBytes("${username}:${accessKey}"))

# Check if app file exists
if (-not (Test-Path $appPath)) {
    Write-Host "Error: $appPath not found in current directory" -ForegroundColor Red
    exit 1
}

Write-Host "Uploading $appPath to BrowserStack..." -ForegroundColor Yellow

try {
    # Create multipart form data
    $boundary = [System.Guid]::NewGuid().ToString()
    $LF = "`r`n"
    
    # Read file content
    $fileBytes = [System.IO.File]::ReadAllBytes($appPath)
    
    # Create form data
    $bodyLines = (
        "--$boundary",
        "Content-Disposition: form-data; name=`"file`"; filename=`"BStackSampleApp.ipa`"",
        "Content-Type: application/octet-stream$LF",
        [System.Text.Encoding]::GetEncoding("iso-8859-1").GetString($fileBytes),
        "--$boundary--$LF"
    ) -join $LF
    
    # Make the request
    $response = Invoke-RestMethod -Uri "https://api-cloud.browserstack.com/app-automate/upload" `
        -Method Post `
        -Headers @{
            "Authorization" = "Basic $credentials"
            "Content-Type" = "multipart/form-data; boundary=$boundary"
        } `
        -Body $bodyLines
    
    Write-Host "Upload successful!" -ForegroundColor Green
    Write-Host "App URL: $($response.app_url)" -ForegroundColor Cyan
    Write-Host "Custom ID: $($response.custom_id)" -ForegroundColor Cyan
    Write-Host "Shareable ID: $($response.shareable_id)" -ForegroundColor Cyan
    
    Write-Host "`nNext steps:" -ForegroundColor Yellow
    Write-Host "1. Copy the app_url above (starts with bs://)" -ForegroundColor White
    Write-Host "2. Update browserstack.properties with the new app_url" -ForegroundColor White
    Write-Host "3. Run the test again: mvn test -P browserstack-test" -ForegroundColor White
    
} catch {
    Write-Host "Upload failed: $($_.Exception.Message)" -ForegroundColor Red
    Write-Host "Response: $($_.Exception.Response)" -ForegroundColor Red
}
