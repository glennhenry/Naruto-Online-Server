param(
    [Parameter(Mandatory=$true)][string]$SourceSwf,
    [Parameter(Mandatory=$true)][string]$FfdecJar,
    [string]$Java = 'java',
    [Parameter(Mandatory=$true)][string]$VersionTag
)
$ErrorActionPreference = 'Stop'
if ($VersionTag -notmatch '^[A-Za-z0-9_.-]+$') { throw 'Invalid version tag' }
$repo = (Resolve-Path (Join-Path $PSScriptRoot '../..')).Path
$targetDir = Join-Path $repo "workspace/client-overrides/$VersionTag/flash/core"
New-Item -ItemType Directory -Force -Path $targetDir | Out-Null
& $Java -jar $FfdecJar -replace $SourceSwf (Join-Path $targetDir 'naruto.core.swf') `
    'com.tencent.morefun.framework.log.handler.IDELogHander' (Join-Path $PSScriptRoot 'IDELogHander.as')
if ($LASTEXITCODE -ne 0) { throw 'FFDec failed to compile the diagnostic copy' }
