<#
.SYNOPSIS
    Sets up the IslandCityTycoon project by copying Kenney asset packs into the project.
.DESCRIPTION
    Copies the Kenney Isometric City PNG tiles and detail sprites into the project's
    assets folder so the game can load them at runtime via res://assets/isometric/.
#>

$ProjectDir = $PSScriptRoot
$ParentDir = Split-Path $ProjectDir -Parent

# Kenney Isometric City pack
$IsometricSrc = Join-Path $ParentDir "kenney_isometric-city"
$IsometricPngSrc = Join-Path $IsometricSrc "PNG"
$IsometricDetailsSrc = Join-Path $IsometricSrc "Details"
$IsometricDest = Join-Path $ProjectDir "assets\isometric"

Write-Host "=== Island City Tycoon - Asset Setup ===" -ForegroundColor Cyan
Write-Host ""

# Check if source exists
if (-not (Test-Path $IsometricPngSrc)) {
    Write-Host "ERROR: Cannot find Kenney Isometric City pack at:" -ForegroundColor Red
    Write-Host "  $IsometricPngSrc" -ForegroundColor Yellow
    Write-Host ""
    Write-Host "Expected folder structure:" -ForegroundColor Yellow
    Write-Host "  <parent>/" -ForegroundColor Gray
    Write-Host "    kenney_isometric-city/" -ForegroundColor Gray
    Write-Host "      PNG/" -ForegroundColor Gray
    Write-Host "        cityTiles_000.png ... cityTiles_127.png" -ForegroundColor Gray
    Write-Host "    IslandCityTycoon/" -ForegroundColor Gray
    Write-Host "      (this project)" -ForegroundColor Gray
    exit 1
}

# Create destination
if (-not (Test-Path $IsometricDest)) {
    New-Item -ItemType Directory -Path $IsometricDest -Force | Out-Null
    Write-Host "Created: $IsometricDest" -ForegroundColor Green
}

# Copy PNG tiles
$pngFiles = Get-ChildItem -Path $IsometricPngSrc -Filter "*.png"
Write-Host "Copying $($pngFiles.Count) isometric tile PNGs..." -ForegroundColor White
foreach ($file in $pngFiles) {
    Copy-Item -Path $file.FullName -Destination $IsometricDest -Force
}
Write-Host "  Done." -ForegroundColor Green

# Copy detail sprites if they exist
if (Test-Path $IsometricDetailsSrc) {
    $detailFiles = Get-ChildItem -Path $IsometricDetailsSrc -Filter "*.png"
    if ($detailFiles.Count -gt 0) {
        $detailDest = Join-Path $ProjectDir "assets\details"
        if (-not (Test-Path $detailDest)) {
            New-Item -ItemType Directory -Path $detailDest -Force | Out-Null
        }
        Write-Host "Copying $($detailFiles.Count) detail PNGs..." -ForegroundColor White
        foreach ($file in $detailFiles) {
            Copy-Item -Path $file.FullName -Destination $detailDest -Force
        }
        Write-Host "  Done." -ForegroundColor Green
    }
}

Write-Host ""
Write-Host "=== Setup Complete ===" -ForegroundColor Cyan
Write-Host "Asset folder: $IsometricDest" -ForegroundColor White
Write-Host "You can now open the project in Godot 4 and run it." -ForegroundColor White
