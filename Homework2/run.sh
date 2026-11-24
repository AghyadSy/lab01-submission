cd "$(dirname "$0")" || exit 1
rm -rf out
javac -d out $(find src -name '*.java') || exit 1
java -cp out app.Main
