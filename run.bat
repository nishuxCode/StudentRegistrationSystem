@echo off
cd /d E:\StudentRegistrationSystem

echo Compiling Java files...
javac -d out -cp lib\mysql-connector-j-9.4.0.jar src\com\student\app\*.java

echo Copying resources...
xcopy /Y /I src\com\student\app\icon out\icon
echo Running Login Page...
java -cp out;lib\mysql-connector-j-9.4.0.jar com.student.app.LoginPage

pause
