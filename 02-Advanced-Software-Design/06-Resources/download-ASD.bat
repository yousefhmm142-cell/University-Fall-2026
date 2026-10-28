@echo off
REM ============================================================
REM  Advanced Software Design - lecture audio downloader
REM  Put this file next to yt-dlp.exe and double-click it.
REM  Audio is saved to the ASD-Audio folder as MP3.
REM  MP3 needs ffmpeg.exe (next to this file or installed);
REM  without it the audio is saved as M4A instead.
REM  Already-downloaded lectures are skipped automatically.
REM ============================================================
setlocal
cd /d "%~dp0"
set "OUT=ASD-Audio"
if not exist "%OUT%" mkdir "%OUT%"

echo Updating yt-dlp...
yt-dlp.exe -U

set "FMT=-x --audio-format mp3 --audio-quality 0"
if exist "ffmpeg.exe" set "FMT=%FMT% --ffmpeg-location ."
where ffmpeg >nul 2>&1 || if not exist "ffmpeg.exe" (
    echo.
    echo ffmpeg not found: saving as M4A instead of MP3.
    set "FMT=-f bestaudio[ext=m4a]/bestaudio"
)

REM --- Lectures 1-4: already transcribed, no need to download ---
REM call :dl 01 https://youtu.be/kJRJvl9bHMk
REM call :dl 02 https://youtu.be/g2kvjli00Zg
REM call :dl 03 https://youtu.be/jozWCtD5Z1s
REM call :dl 04 https://youtu.be/kLLgcOE7bV4

call :dl 05 https://youtu.be/o5W7R2c-1iM
call :dl 06 https://youtu.be/lUOhckt6pYI
call :dl 07 https://youtu.be/NxFSEUMaNPM
call :dl 08 https://youtu.be/cUSylIQpn6g

REM --- New lectures: copy the line below, remove REM, set number and link ---
REM call :dl 09 https://youtu.be/XXXXXXXXXXX

echo.
echo Done. Files are in the %OUT% folder.
pause
exit /b

:dl
echo.
echo ===== Lecture %1 =====
yt-dlp.exe %FMT% -o "%OUT%\ASD_Lecture_%1.%%(ext)s" "%2"
exit /b
