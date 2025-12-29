# ADR用药记录批量插入API测试脚本 (JSON格式)

Write-Host "=== ADR用药记录批量插入API测试 ===" -ForegroundColor Cyan
Write-Host "使用JSON格式API" -ForegroundColor Yellow

$url = "http://localhost:8080/api/batch-insert/adr-drug-record"
$headers = @{
    "Content-Type" = "application/json"
}
$body = @{
    "csvFilePath" = "adr_drug_record_entity_final_million.txt"
} | ConvertTo-Json

Write-Host "请求URL: $url"
Write-Host "请求头: Content-Type = application/json"
Write-Host "请求体: $body"

try {
    $response = Invoke-RestMethod -Method POST -Uri $url -Headers $headers -Body $body -TimeoutSec 1800
    Write-Host "=== API响应 ===" -ForegroundColor Green
    $response | ConvertTo-Json -Depth 10
    Write-Host "=== 响应完成 ===" -ForegroundColor Green
} catch {
    Write-Host "API调用失败: $_" -ForegroundColor Red
    Write-Host "响应状态码: $_.Exception.Response.StatusCode" -ForegroundColor Red
    Write-Host "错误详情: $_.Exception.Message" -ForegroundColor Red
}

Write-Host "`n=== 测试完成 ===" -ForegroundColor Cyan