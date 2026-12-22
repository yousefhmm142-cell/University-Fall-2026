@echo off
REM ============================================================
REM  Advanced Software Design - lecture audio downloader
REM  Put this file next to yt-dlp.exe and double-click it.
REM  Audio is saved to the ASD-Audio folder as MP3.
REM  MP3 needs ffmpeg.exe (next to this file or installed);
REM  without it the audio is saved as M4A instead.
REM  Lectures already in ASD-Audio are skipped, so only new ones download.
REM ============================================================
setlocal
cd /d "%~dp0"
set "OUT=ASD-Audio"
if not exist "%OUT%" mkdir "%OUT%"

REM To update yt-dlp (only if downloads start failing), run once: yt-dlp.exe -U

set "FMT=-x --audio-format mp3 --audio-quality 0"
if exist "ffmpeg.exe" set "FMT=%FMT% --ffmpeg-location ."
where ffmpeg >nul 2>&1 || if not exist "ffmpeg.exe" (
    echo.
    echo ffmpeg not found: saving as M4A instead of MP3.
    set "FMT=-f bestaudio[ext=m4a]/bestaudio"
)

call :dl 01 https://youtu.be/kJRJvl9bHMk
call :dl 02 https://youtu.be/g2kvjli00Zg
call :dl 03 https://youtu.be/jozWCtD5Z1s
call :dl 04 https://youtu.be/kLLgcOE7bV4

call :dl 05 https://youtu.be/o5W7R2c-1iM
call :dl 06 https://youtu.be/lUOhckt6pYI
call :dl 07 https://youtu.be/NxFSEUMaNPM
call :dl 08 https://youtu.be/cUSylIQpn6g
call :dl 09 https://youtu.be/kczhCPmtxs4
call :dl 10 https://youtu.be/YjMJzLTNesU
call :dl 11 https://youtu.be/VaV0TdLtzj0
call :dl 12 https://youtu.be/BL0oqBffYC8
call :dl 13 https://youtu.be/q_Ud5_9HjDM
call :dl 14 https://youtu.be/_uV-vN971j8
call :dl 15 https://youtu.be/_OfyP2htAuE
call :dl 16 https://youtu.be/PJ7kToza_LM
call :dl 17 https://youtu.be/zz4KEDCN1fM
call :dl 18 https://youtu.be/dAyoDF2shuE
call :dl 19 https://youtu.be/buSEzo3uDaI
call :dl 20 https://youtu.be/BS0_CU36mms

REM --- New lectures: copy the line below, remove REM, set number and link ---
REM call :dl 21 https://youtu.be/XXXXXXXXXXX

REM --- Make small copies (mono 16kHz, ~5MB each) for uploading ---
set "HASFF=0"
where ffmpeg >nul 2>&1 && set "HASFF=1"
if exist "ffmpeg.exe" set "HASFF=1"
if "%HASFF%"=="1" (
    if not exist "%OUT%\small" mkdir "%OUT%\small"
    for %%F in ("%OUT%\*.mp3" "%OUT%\*.m4a") do (
        if not exist "%OUT%\small\%%~nF.mp3" (
            echo Shrinking %%~nxF ...
            ffmpeg -loglevel error -y -i "%%F" -ac 1 -ar 16000 -b:a 24k "%OUT%\small\%%~nF.mp3"
        )
    )
    echo Small copies are in %OUT%\small
) else (
    echo ffmpeg not found: small copies were not made.
)

echo.
echo Done. Files are in the %OUT% folder.
pause
exit /b

:dl
echo.
echo ===== Lecture %1 =====
if exist "%OUT%\ASD_Lecture_%1.mp3" (echo Already downloaded, skipping. & exit /b)
if exist "%OUT%\ASD_Lecture_%1.m4a" (echo Already downloaded, skipping. & exit /b)
yt-dlp.exe %FMT% -o "%OUT%\ASD_Lecture_%1.%%(ext)s" "%2"
exit /b
