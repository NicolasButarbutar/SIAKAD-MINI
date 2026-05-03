compile:
	javac -d bin -cp "libs/*" src/model/*.java src/repository/*.java src/service/*.java src/util/*.java src/Main.java

run: 
	java -cp "bin:libs/*" Main