javac -encoding UTF-8 -d out (Get-ChildItem -Path src -Recurse -Filter *.java).FullName
java "-Dfile.encoding=UTF-8" -cp out ui.Start