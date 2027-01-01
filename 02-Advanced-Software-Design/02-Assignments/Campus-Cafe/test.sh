#!/bin/sh
# Compiles and runs the JUnit tests
set -e
cd "$(dirname "$0")"
./build.sh
JUNIT=lib/junit-platform-console-standalone-1.10.2.jar
rm -rf out-test && mkdir out-test
javac -encoding UTF-8 -cp "out:$JUNIT" -d out-test test/cafe/*.java
java -jar "$JUNIT" execute -cp out:out-test --scan-classpath out-test --disable-banner --disable-ansi-colors --details-theme=ascii
