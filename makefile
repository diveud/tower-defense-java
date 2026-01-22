.PHONY: all
all: doc test clean

compile:
	@echo "Compilation en cours"
	@mkdir -p classes
	javac -sourcepath src src/board/*.java src/util/*.java -d classes

compile-tests: compile
	@echo "Compilation des tests en cours"
	@mkdir -p test/classes
	javac -classpath junit-console.jar:classes test/board/*.java test/util/*.java -d test/classes

doc:
	@echo "Génération de la doc"
	javadoc -sourcepath src -subpackages board:util -d docs

test: compile-tests
	java -jar junit-console.jar -classpath test/classes:classes -scan-classpath

clean:
	rm -rf docs
	rm -rf classes
	rm -rf test/classes
	rm -rf out/