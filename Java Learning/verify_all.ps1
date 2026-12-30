$ErrorActionPreference = "Stop"

$root = Split-Path -Parent $MyInvocation.MyCommand.Path
$javaFiles = Get-ChildItem -Path $root -Recurse -Filter "*.java" | Sort-Object FullName

# Also include root FirstJavaCode.java if present
$starter = Join-Path (Split-Path -Parent $root) "FirstJavaCode.java"
if (Test-Path $starter) {
    $javaFiles = @((Get-Item $starter)) + $javaFiles
}

$buildBase = Join-Path ([System.IO.Path]::GetTempPath()) ("java-curriculum-verify-" + [System.Guid]::NewGuid().ToString("N"))
New-Item -ItemType Directory -Path $buildBase -Force | Out-Null

$passed = 0
$failed = 0
$failures = @()

try {
    foreach ($file in $javaFiles) {
        $className = [System.IO.Path]::GetFileNameWithoutExtension($file.Name)
        $outDir = Join-Path $buildBase ($file.Directory.Name + "_" + $className)
        New-Item -ItemType Directory -Path $outDir -Force | Out-Null

        Write-Host ">>> Testing: $($file.FullName)" -ForegroundColor Cyan

        & javac -encoding UTF-8 -d $outDir $file.FullName
        if ($LASTEXITCODE -ne 0) {
            Write-Host "  [COMPILE FAIL] $className" -ForegroundColor Red
            $failed++
            $failures += "COMPILE: $($file.FullName)"
            continue
        }

        & java -cp $outDir $className | Out-Null
        if ($LASTEXITCODE -ne 0) {
            Write-Host "  [RUN FAIL] $className" -ForegroundColor Red
            $failed++
            $failures += "RUN: $($file.FullName)"
            continue
        }

        Write-Host "  [OK] $className" -ForegroundColor Green
        $passed++
    }
} finally {
    if (Test-Path $buildBase) {
        Remove-Item -Recurse -Force $buildBase -ErrorAction SilentlyContinue
    }
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Yellow
Write-Host "VERIFICATION SUMMARY: $passed PASSED, $failed FAILED (Total: $($passed + $failed))" -ForegroundColor Yellow
Write-Host "========================================" -ForegroundColor Yellow

if ($failed -gt 0) {
    Write-Host "Failures:" -ForegroundColor Red
    $failures | ForEach-Object { Write-Host "  - $_" -ForegroundColor Red }
    exit 1
}
