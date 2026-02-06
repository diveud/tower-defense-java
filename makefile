.PHONY: all
all: doc test clean

compile:
	@echo "Compilation en cours"
	@mkdir -p classes
	javac -d classes -sourcepath src src/balloon/*.java src/board/*.java src/demo/*.java src/game/*.java src/util/*.java

compile-tests: compile
	@echo "Compilation des tests en cours"
	@mkdir -p test/classes
	javac -d test/classes -cp classes:junit-console.jar -sourcepath test test/balloon/*.java test/board/*.java test/game/*.java test/util/*.java

doc:
	@echo "Génération de la doc"
	javadoc -d docs -sourcepath src -subpackages balloon:board:demo:game:util

test: compile-tests
	java -jar junit-console.jar -classpath test/classes:classes -scan-classpath

clean:
	rm -rf docs
	rm -rf classes
	rm -rf test/classes
	rm -rf out/