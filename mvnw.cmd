@REM ----------------------------------------------------------------------------
@REM Maven Wrapper startup batch script
@REM ----------------------------------------------------------------------------
@IF "%__MVNW_ARG0_NAME__%"=="" (SET __MVNW_ARG0_NAME__=%~nx0)
@SET @@MVNW_JAVA_HOME=%JAVA_HOME%
@SET MAVEN_PROJECTBASEDIR=%~dp0
@SET MAVEN_OPTS=%MAVEN_OPTS% -Dfile.encoding=UTF-8

@SET WRAPPER_JAR="%MAVEN_PROJECTBASEDIR%.mvn\wrapper\maven-wrapper.jar"
@SET WRAPPER_LAUNCHER=org.apache.maven.wrapper.MavenWrapperMain
@SET WRAPPER_URL=https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.2.0/maven-wrapper-3.2.0.jar

@SET DOWNLOAD_URL=https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/3.9.6/apache-maven-3.9.6-bin.zip

@IF EXIST "%USERPROFILE%\.m2\wrapper\dists\apache-maven-3.9.6-bin\" (
  FOR /D %%d IN ("%USERPROFILE%\.m2\wrapper\dists\apache-maven-3.9.6-bin\*") DO (
    IF EXIST "%%d\apache-maven-3.9.6\bin\mvn.cmd" (
      SET MVN="%%d\apache-maven-3.9.6\bin\mvn.cmd"
      GOTO :run
    )
  )
)

@ECHO Downloading Maven 3.9.6...
@powershell -Command "& {[Net.ServicePointManager]::SecurityProtocol=[Net.SecurityProtocolType]::Tls12; $d='%USERPROFILE%\.m2\wrapper\dists\apache-maven-3.9.6-bin\downloaded'; New-Item -ItemType Directory -Force $d | Out-Null; Invoke-WebRequest -Uri '%DOWNLOAD_URL%' -OutFile \"$d\maven.zip\"; Expand-Archive \"$d\maven.zip\" $d -Force}"
@SET MVN="%USERPROFILE%\.m2\wrapper\dists\apache-maven-3.9.6-bin\downloaded\apache-maven-3.9.6\bin\mvn.cmd"

:run
@%MVN% %*
