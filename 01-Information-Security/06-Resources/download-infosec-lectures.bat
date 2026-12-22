@echo off
setlocal
rem Information Security - download lecture audio as MP3 with yt-dlp
rem Put this file next to yt-dlp.exe and double-click it.
rem MP3 needs ffmpeg (ffmpeg.exe next to this file, or installed in PATH).
rem Without ffmpeg the audio is saved as .m4a instead (works the same for transcription).
cd /d "%~dp0"
set "PATH=%~dp0;%PATH%"
where deno >nul 2>&1 || echo [!] deno.exe not found next to this file. YouTube downloads may fail without it.
set "OUT=InfoSec-Lectures"
if not exist "%OUT%" mkdir "%OUT%"

echo Updating yt-dlp (YouTube changes often; old versions stop working)...
"%~dp0yt-dlp.exe" -U
echo.
set "FMT=mp3"
if not exist "%~dp0ffmpeg.exe" (
  where ffmpeg >nul 2>&1 || set "FMT=m4a"
)
if "%FMT%"=="m4a" (
  echo [i] ffmpeg not found - saving as .m4a instead of .mp3
)

call :dl 01 https://youtu.be/XZVM5NgDSVY
call :dl 02 https://youtu.be/NAZGIa6CLCA
call :dl 03 https://youtu.be/DvuTj3r3IQw
call :dl 04 https://youtu.be/MDI82oEeRlA
call :dl 05 https://youtu.be/nYBYgVOxTWo
call :dl 06 https://youtu.be/FKhWCbGSsC8
call :dl 07 https://youtu.be/RsD4yzAeo80
call :dl 08 https://youtu.be/5-JnxZE39ww
call :dl 09 https://youtu.be/oSF-b2Z6PyE
call :dl 10 https://youtu.be/fiOrHsVnkuQ
call :dl 11 https://youtu.be/Pz6TU4M2M5o
call :dl 12 https://youtu.be/zX1Q1rmAmyM
call :dl 13 https://youtu.be/WBXYtSnRJe4
call :dl 14 https://youtu.be/Gav1xVsIYeQ
call :dl 15 https://youtu.be/Q1rPHPMw6Ak
call :dl 16 https://youtu.be/wELAF2s6U24
call :dl 17 https://youtu.be/BewQseJ-f5Q
call :dl 18 https://youtu.be/yOY7qvXVW3c
call :dl 19 https://youtu.be/TLTmcidmuYU
call :dl 20 https://youtu.be/U2TAEoluTDw
call :dl 21 https://youtu.be/gaYDzuuKv9M

echo.
echo Done. Files are in: "%~dp0%OUT%"
pause
exit /b

:dl
echo.
echo ===== Lecture %1 =====
if exist "%OUT%\Lecture-%1.mp3" (echo Already downloaded, skipping. & exit /b)
if exist "%OUT%\Lecture-%1.m4a" (echo Already downloaded, skipping. & exit /b)
if "%FMT%"=="mp3" (
  "%~dp0yt-dlp.exe" -f bestaudio -x --audio-format mp3 --audio-quality 64K --no-playlist -o "%OUT%\Lecture-%1.%%(ext)s" "%2"
) else (
  "%~dp0yt-dlp.exe" -f "bestaudio[ext=m4a]/bestaudio" --no-playlist -o "%OUT%\Lecture-%1.%%(ext)s" "%2"
)
if errorlevel 1 echo [!] Lecture %1 FAILED - run the file again later.
exit /b
