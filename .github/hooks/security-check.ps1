$eventData = $input | Out-String | ConvertFrom-Json

$toolName = $eventData.toolName
$toolArgs = $eventData.toolArgs

$command = $toolArgs.command

$dangerousPatterns = @(
    'rm\s+-rf',
    'Remove-Item.*-Recurse.*-Force',
    'git\s+push.*--force',
    'DROP\s+TABLE',
    'DROP\s+DATABASE',
    'docker\s+system\s+prune'
)

foreach ($pattern in $dangerousPatterns) {

    if ($command -match $pattern) {

        @{
            permissionDecision = "deny"
            permissionDecisionReason = "Blocked by security policy"
        } | ConvertTo-Json -Compress

        exit 0
    }
}

Write-Output '{}'