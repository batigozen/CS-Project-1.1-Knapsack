@echo off
setlocal enabledelayedexpansion

set "totalLines=0"

for /r %%i in (*.java) do (
    set /a lines=0
    for /f %%j in ('type "%%i" ^| find /c /v ""') do set /a lines+=%%j
    set /a totalLines+=lines
    echo %%i: !lines! lines
)

echo.
echo Total lines of code: %totalLines%
