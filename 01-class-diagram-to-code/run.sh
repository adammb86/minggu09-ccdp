#!/bin/sh
# Compile semua file di src/ lalu jalankan Main.
set -e
cd "$(dirname "$0")"
rm -rf out
mkdir -p out
javac -d out $(find src -name '*.java')
java -cp out week01.Main
