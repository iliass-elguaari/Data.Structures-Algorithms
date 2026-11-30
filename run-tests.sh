#!/usr/bin/env bash
# Compiles every topic and runs each *Test class. Exits non-zero if any test fails.
set -e
cd "$(dirname "$0")"
rm -rf out && mkdir -p out
javac -d out $(find . -name "*.java" -not -path "./out/*")
status=0
for test in $(find . -name "*Test.java" -not -path "./out/*" | sort); do
  name=$(basename "$test" .java)
  echo "== $name"
  java -cp out "$name" || status=1
  echo
done
exit $status
