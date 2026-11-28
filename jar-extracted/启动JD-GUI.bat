@echo off
chcp 65001 >nul
set "JAVA_HOME=D:\Program Files\Java\jdk8\jdk-1.8.411\jre"
set "PATH=%JAVA_HOME%\bin;%PATH%"

if exist "%~dp0jd-gui.exe" (
  start "" "%~dp0jd-gui.exe"
  exit /b 0
)

echo 请把本脚本复制到 jd-gui.exe 所在目录后再双击。
echo 或把下面路径改成你的 jd-gui.exe 实际位置。
pause
