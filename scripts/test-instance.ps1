#===============================================================================
# test-instance.ps1
# Prepara uma instancia CurseForge para teste do mod Gash's Compact Multiblocks.
#
# - Deixa o jogo MUDO (volumes de audio zerados em options.txt)
# - Copia o mod jar para a pasta mods da instancias
# - Marca o mod como temporario (removido apos o teste, exceto se -Permanent)
# - Mostra o comando de lancamento e opcionalmente lança em segundo plano
#
# Uso:
#   .\scripts\test-instance.ps1 -Instance "C:\...\Instances\21" -ModJar "build\libs\gashscompactmultiblocks-1.0.0.jar"
#   .\scripts\test-instance.ps1 -Instance "C:\...\Instances\LostLabs" -ModJar "...\jar" -Mute
#===============================================================================
param(
    [Parameter(Mandatory=$true)][string]$Instance,
    [Parameter(Mandatory=$true)][string]$ModJar,
    [switch]$Permanent,
    [switch]$Mute = $true,
    [switch]$LaunchBackground
)

$ErrorActionPreference = "Stop"
$modName = "gashscompactmultiblocks-1.0.0.jar"
$instance = Resolve-Path $Instance
if (-not $instance) { throw "Instancia nao encontrada: $Instance" }

$modsDir = Join-Path $instance "mods"
if (-not (Test-Path $modsDir)) { New-Item -ItemType Directory -Path $modsDir | Out-Null }

$destJar = Join-Path $modsDir $modName
$marker  = Join-Path $modsDir "$modName.gash-temp"

# 1. Deixa o jogo MUDO (zerar volumes em options.txt se existir)
$optionsTxt = Join-Path $instance "options.txt"
if ($Mute -and (Test-Path $optionsTxt)) {
    $content = Get-Content $optionsTxt -Raw
    $content = $content -replace 'soundCategory_master:[0-9.]+', 'soundCategory_master:0.0'
    $content = $content -replace 'soundCategory_music:[0-9.]+',  'soundCategory_music:0.0'
    $content = $content -replace 'soundCategory_ambient:[0-9.]+', 'soundCategory_ambient:0.0'
    $content = $content -replace 'soundCategory_player:[0-9.]+', 'soundCategory_player:0.0'
    $content = $content -replace 'soundCategory_hostile:[0-9.]+', 'soundCategory_hostile:0.0'
    $content = $content -replace 'soundCategory_neutral:[0-9.]+', 'soundCategory_neutral:0.0'
    $content = $content -replace 'soundCategory_weather:[0-9.]+',  'soundCategory_weather:0.0'
    $content = $content -replace 'soundCategory_block:[0-9.]+',   'soundCategory_block:0.0'
    $content = $content -replace 'soundCategory_item:[0-9.]+',    'soundCategory_item:0.0'
    Set-Content $optionsTxt $content -Encoding UTF8
    Write-Host "[OK] Jogo deixado MUDO em: $optionsTxt" -ForegroundColor Green
}

# 2. Instala o mod na instancias
Copy-Item $ModJar $destJar -Force
if (-not $Permanent) {
    Set-Content $marker "temporario" -Encoding UTF8
    Write-Host "[OK] Mod copiado (TEMPORARIO) para: $destJar" -ForegroundColor Cyan
} else {
    Write-Host "[OK] Mod copiado (PERMANENTE) para: $destJar" -ForegroundColor Cyan
}

# 3. Instrucao de lancamento (segundo plano via cmd/powershell)
$javaCmd = @"
# Abra a instancia pelo CurseForge OU execute em segundo plano:
# powershell -NoProfile -Command "Start-Process java -ArgumentList '-Xmx2G','-jar','caminho\minecraft_server.jar','nogui' -WorkingDirectory '$instance' -WindowStyle Hidden"
"@
Write-Host "`n=== LANCAMENTO ====" -ForegroundColor Yellow
Write-Host "Inicie a instancia '$instance' pelo CurseForge ou via comando acima."
Write-Host "O mod esta em: $destJar"
if (-not $Permanent) { Write-Host "AO FINALIZAR O TESTE, remova o jar e o marcador para desinstalar temporariamente." -ForegroundColor Yellow }

# 4. Opcional: lançar em segundo plano (se houver um script de lancamento da instancia)
if ($LaunchBackground) {
    $launchBat = Join-Path $instance "launch.bat"
    $launchSh  = Join-Path $instance "launch.sh"
    if (Test-Path $launchBat) {
        Start-Process "cmd.exe" -ArgumentList "/c `"$launchBat`"" -WorkingDirectory $instance -WindowStyle Hidden
        Write-Host "[OK] Lancamento em segundo plano via launch.bat" -ForegroundColor Green
    } elseif (Test-Path $launchSh) {
        Start-Process "powershell.exe" -ArgumentList "-NoProfile -Command `"& '$launchSh'`"" -WorkingDirectory $instance -WindowStyle Hidden
        Write-Host "[OK] Lancamento em segundo plano via launch.sh" -ForegroundColor Green
    } else {
        Write-Host "Nenhum launch.bat/.sh encontrado. Lance manualmente pelo CurseForge." -ForegroundColor DarkYellow
    }
}

# 5. Funcao de desinstalacao temporaria
Write-Host "`nPara remover o mod apos o teste (apenas temporarios):" -ForegroundColor Cyan
Write-Host "  Remove-Item `"$destJar`", `"$marker`""
Write-Host "==================================================" -ForegroundColor Yellow
