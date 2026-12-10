#!/bin/bash

set -e

rm -rf out
mkdir -p out

javac -cp /usr/share/java/junit-platform-console-standalone.jar -d out *.java tests/*.java

java -jar /usr/share/java/junit-platform-console-standalone.jar execute --class-path out --scan-class-path --fail-if-no-tests
