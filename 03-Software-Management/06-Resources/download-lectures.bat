@echo off
setlocal
title SPM Lectures Downloader
rem ============================================================
rem  Download the Software Project Management lectures (YouTube)
rem  as 360p MP4 (video + audio in one file), into SPM-Lectures\
rem  Already-downloaded lectures are skipped automatically.
rem  Best place for this file: a new folder such as C:\SPM
rem  (a short path with English letters only).
rem  Then upload the SPM-Lectures folder to Google Drive and
rem  share it as "Anyone with the link".
rem ============================================================
cd /d "%~dp0"
set "PATH=%~dp0;%PATH%"
echo Working folder: %CD%
if not exist "SPM-Lectures" mkdir "SPM-Lectures"

where curl >nul 2>nul
if errorlevel 1 (
  echo.
  echo ERROR: curl was not found. This script needs Windows 10 or 11.
  goto :end
)

if not exist "yt-dlp.exe" (
  echo Downloading yt-dlp ...
  curl -L --fail -o yt-dlp.exe https://github.com/yt-dlp/yt-dlp/releases/latest/download/yt-dlp.exe
)
if not exist "yt-dlp.exe" (
  echo.
  echo ERROR: yt-dlp.exe could not be downloaded, or Windows Defender removed it.
  echo Check the internet connection, or allow yt-dlp.exe in Windows Security, then run this file again.
  goto :end
)
if not exist "deno.exe" (
  echo Downloading deno - the JavaScript runtime yt-dlp needs for YouTube ...
  curl -L --fail -o deno.zip https://github.com/denoland/deno/releases/latest/download/deno-x86_64-pc-windows-msvc.zip
  if exist "deno.zip" tar -xf deno.zip
  if exist "deno.zip" del deno.zip
)
if not exist "deno.exe" echo WARNING: deno.exe is missing. Downloads may still work; if they fail, run this file again.

call :get 01 "Section 3.1 - Assessing Value and Risks" 34qpbkEuOKw
call :get 02 "Section 3.2 - Formalizing the Project Goals" 2AKOAGrOXnA
call :get 03 "Section 3.3 - Deciding the Work" oYz51bFdbRU
call :get 04 "Section 3.5 - Scheduling a Plan - Part 1" TbE9KXO_Tz4
call :get 05 "Section 3.5 - Scheduling a Plan - Part 2" jOPoRknzDTI
call :get 06 "PERT Example" brzR5fHqugg
call :get 07 "Section 3.6 - Optimizing a Plan - Part 1" WBhi_Yoh0N4
call :get 08 "Section 3.6 - Optimizing a Plan - Part 2" Vgc3H6T0RjU
call :get 09 "Section 3.10 - Project Closing" l15_rSA_CkI
call :get 10 "Chapter 6 - Software Project Pricing - Part 1" 7Akgh_EXdxc
call :get 11 "Chapter 6 - Software Project Pricing - Part 2" 9oPPWUjRvv4
call :get 12 "Chapter 6 - Software Project Pricing - Part 3" PXtix9gPM-E
call :get 13 "Chapter 6 - Software Project Pricing - Part 4" D92s8jj-5hI
call :get 14 "Use Case Points - Part 1" X5UJ5RVBCO4
call :get 15 "Use Case Points - Part 2" 71gj90S9Usk
call :get 16 "SLOC Standard - Part 1" B2m2rw3XJlc
call :get 17 "SLOC Standard - Part 2" KaKdrWoUbgA
call :get 18 "Chapter 5 - Managing People - Part 1" ZVVTVnYSKSw
call :get 19 "Chapter 5 - Managing People - Part 2" B9wfG-aFK1g
call :get 20 "Chapter 5 - Managing People - Part 3" sibRnGMlRg4
call :get 21 "Chapter 5 - Managing People - Part 4" hzArFBYnRaQ

echo.
echo ============================================================
echo  Done. Files are in: %CD%\SPM-Lectures
echo  Upload that folder to Google Drive, share it as
echo  "Anyone with the link", then tell Claude.
echo  If some lectures failed, run this file again: finished
echo  lectures are skipped and the others are retried.
echo ============================================================

:end
echo.
pause
exit /b

:get
echo.
echo ---- Lecture %~1: %~2 ----
yt-dlp.exe --remote-components ejs:github --no-playlist -f "18/best[height<=480]/best/bestaudio" -o "SPM-Lectures\L%~1 - %~2.%%(ext)s" "https://youtu.be/%~3"
exit /b
