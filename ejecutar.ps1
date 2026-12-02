$ErrorActionPreference = "Stop"
$raiz = Split-Path -Parent $PSScriptRoot
$out = Join-Path $raiz "salida"
New-Item -ItemType Directory -Force -Path $out | Out-Null
$fuentes = Get-ChildItem (Join-Path $raiz "src/main/java") -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d $out $fuentes
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
java -cp $out mx.edu.patrones.Main
