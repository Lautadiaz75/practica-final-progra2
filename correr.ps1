# Compila un proyecto y corre una clase.
# Uso (parado en la carpeta Practica_Final):
#   powershell -ExecutionPolicy Bypass -File .\correr.ps1 etapa1.CorregirEtapa1
#   powershell -ExecutionPolicy Bypass -File .\correr.ps1 etapa2.CorregirEtapa2 Soluciones
param(
    [Parameter(Mandatory = $true)][string]$Clase,
    [string]$Proyecto = "Practica"
)
[Console]::OutputEncoding = [System.Text.Encoding]::UTF8
$src = Join-Path $PSScriptRoot "$Proyecto\src"
$out = Join-Path $PSScriptRoot "$Proyecto\bin"
$archivos = Get-ChildItem -Path $src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -nowarn -XDsuppressNotes -d $out $archivos
if ($LASTEXITCODE -eq 0) {
    java "-Dstdout.encoding=UTF-8" -cp $out $Clase
} else {
    Write-Host "`nNo compila: arreglá los errores de arriba (archivo y número de línea)." -ForegroundColor Red
}
