#===============================================================================
# build-all.ps1
# Script de compilacao do Gash's Compact Multiblocks para todas as versoes.
#
# PRE-REQUISITO: Baixe o MDK de cada carregador/versao e coloque na pasta
# correspondente (ex: neoforge-1.21.1/ deve conter o conteudo do MDK NeoForge 1.21.1).
#
# Uso:
#   .\scripts\build-all.ps1
#===============================================================================
$ErrorActionPreference = "Stop"
$root = Split-Path -Parent $MyInvocation.MyCommand.Definition
$root = Resolve-Path "$root/.."

Write-Host "=== Build do Gash's Compact Multiblocks ===" -ForegroundColor Cyan
Write-Host "Diretorio raiz: $root" -ForegroundColor Gray

$modules = @(
    @{ name = "NeoForge 1.21.1"; dir = "neoforge-1.21.1"; java = "21" },
    @{ name = "Forge 1.20.1";    dir = "forge-1.20.1";    java = "17" },
    @{ name = "NeoForge 26.1.2"; dir = "neoforge-26.1.2"; java = "21" },
    @{ name = "NeoForge 26.3";   dir = "neoforge-26.3";   java = "21" }
)

foreach ($m in $modules) {
    $modDir = Join-Path $root $m.dir
    $buildGradle = Join-Path $modDir "build.gradle"
    
    Write-Host "`n--- $($m.name) (Java $($m.java)) ---" -ForegroundColor Yellow
    
    if (-not (Test-Path $buildGradle)) {
        Write-Host "  [SKIP] build.gradle nao encontrado em $modDir" -ForegroundColor DarkYellow
        continue
    }
    
    # Verificar se tem gradlew ou MDK
    $gradlew = Join-Path $modDir "gradlew"
    $mdkMarker = Join-Path $modDir "src" "main" "resources" "META-INF" "mods.toml"
    
    if (-not (Test-Path $gradlew)) {
        Write-Host "  [WARN] gradlew nao encontrado. Baixe o MDK e rode 'gradlew wrapper' primeiro." -ForegroundColor DarkYellow
        continue
    }
    
    Write-Host "  Compilando com gradlew..." -ForegroundColor Cyan
    & "$gradlew" --offline build 2>&1
    if ($LASTEXITCODE -ne 0) {
        Write-Host "  [ERRO] Falha na compilacao de $($m.name)" -ForegroundColor Red
    } else {
        Write-Host "  [OK] $($m.name) compilado com sucesso" -ForegroundColor Green
        $jar = Join-Path $modDir "build" "libs" "gashscompactmultiblocks-1.0.0.jar"
        if (Test-Path $jar) {
            Write-Host "  Artefato: $jar" -ForegroundColor Green
        }
    }
}

Write-Host "`n=== Build concluido ===" -ForegroundColor Cyan
