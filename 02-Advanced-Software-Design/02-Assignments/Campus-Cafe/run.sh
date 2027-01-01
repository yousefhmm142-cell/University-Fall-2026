#!/bin/sh
set -e
cd "$(dirname "$0")"
[ -d out ] || ./build.sh
java -cp out cafe.Main
