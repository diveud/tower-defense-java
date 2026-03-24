.PHONY: all
all: classes docs

classes:
	@mkdir -p classes
	javac -d classes -sourcepath src src/balloon/*.java src/board/*.java src/demo/*.java src/evolution/*.java src/game/*.java src/projectile/*.java src/tower/*.java src/util/*.java

tests:
	@mkdir -p test/classes
	javac -d test/classes -cp classes:junit-console.jar -sourcepath test test/balloon/*.java test/board/*.java test/game/*.java test/projectile/*.java test/tower/*.java test/util/*.java

docs:
	javadoc -d docs -sourcepath src -subpackages balloon:board:demo:game:util

jar:
	jar cfe livrable3a.jar demo.Livrable3a -C classes .
	jar cfe livrable3b.jar demo.Livrable3b -C classes .

runtests :
	java -jar junit-console.jar --class-path classes:test/classes --scan-class-path

clean:
	rm -rf docs
	rm -rf classes
	rm -rf test/classes
	rm -rf out/
	rm -rf livrable3a.jar
	rm -rf livrable3b.jar

