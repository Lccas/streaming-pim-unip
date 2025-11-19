Write-Host "Instalando .NET 8.0 SDK..." -ForegroundColor Green
Write-Host ""

winget install Microsoft.DotNet.SDK.8 --accept-package-agreements --accept-source-agreements

Write-Host ""
Write-Host "Instalação concluída!" -ForegroundColor Green
Write-Host ""
Write-Host "IMPORTANTE: Feche e reabra o PowerShell para usar o comando 'dotnet'" -ForegroundColor Yellow
Write-Host ""
Write-Host "Após reabrir, execute:" -ForegroundColor Cyan
Write-Host "  cd StreamingPIM.Modelagem" -ForegroundColor White
Write-Host "  dotnet restore" -ForegroundColor White
Write-Host "  dotnet run" -ForegroundColor White

