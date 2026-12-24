#===============================================================================
# remover-mod-temporario.ps1
# Remove o mod instalado temporariamente por test-instance.ps1.
# Usar apos verificar o funcionamento, especialmente em LostLabs (26.3).
#===============================================================================
param(
    [Parameter(Mandatory=$true)][string]$Instance,
    [string]$ModJarName = "gashscompactmultiblocks-1.0.0.jar"
)

$instance = Resolve-Path $Instance
$modsDir  = Join-Path $instance "mods"
$destJar  = Join-Path $modsDir $ModJarName
$marker   = Join-Path $modsDir "$ModJarName.gash-temp"

if (Test-Path $destJar) { Remove-Item $destJar -Force; Write-Host "[OK] Removido: $destJar" -ForegroundColor Green }
if (Test-Path $marker)  { Remove-Item $marker -Force;  Write-Host "[OK] Removido marcador: $marker" -ForegroundColor Green }
if (-not (Test-Path $destJar) -and -not (Test-Path $marker)) {
    Write-Host "Nenhum mod temporario encontrado em $modsDir" -ForegroundColor DarkYellow
}
