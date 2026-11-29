@echo off
cd /d "%~dp0"
if not exist node_modules (
  echo Memasang paket, tunggu sebentar...
  call npm install
)
echo Menjalankan server (tekan Ctrl+C untuk berhenti)...
call npm run dev
pause
