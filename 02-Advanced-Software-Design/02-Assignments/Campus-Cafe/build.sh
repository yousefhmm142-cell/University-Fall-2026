#!/bin/sh
# Compiles the application into out/
set -e
cd "$(dirname "$0")"
rm -rf out && mkdir out
find src -name '*.java' > sources.txt
javac -encoding UTF-8 -d out @sources.txt
rm sources.txt
echo "Build finished."
