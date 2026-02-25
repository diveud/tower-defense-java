.PHONY: all
all: docs tests clean

classes:
	@mkdir -p classes
	javac -d classes -sourcepath src src/balloon/*.java src/board/*.java src/demo/*.java src/game/*.java src/util/*.java

tests:
	@mkdir -p test/classes
	javac -d test/classes -cp classes:junit-console.jar -sourcepath test test/balloon/*.java test/board/*.java test/game/*.java test/util/*.java

docs:
	javadoc -d docs -sourcepath src -subpackages balloon:board:demo:game:util

jar:
	jar cfe livrable2a.jar demo.Livrable2a -C classes .
	jar cfe livrable2b.jar demo.Livrable2b -C classes .

runtests :
	java -jar junit-console.jar --class-path classes:test/classes --scan-class-path

clean:
	rm -rf docs
	rm -rf classes
	rm -rf test/classes
	rm -rf out/

