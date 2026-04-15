.PHONY: all
all: classes docs

classes:
	@mkdir -p classes
	javac -d classes -sourcepath src src/balloon/*.java src/board/*.java src/demo/*.java src/evolution/*.java src/projectile/*.java src/tower/*.java src/util/*.java src/gui/*.java

tests:
	@mkdir -p test/classes
	javac -d test/classes -cp classes:junit-console.jar -sourcepath test test/balloon/*.java test/board/*.java test/evolution/*.java test/projectile/*.java test/tower/*.java test/util/*.java

docs:
	javadoc -d docs -sourcepath src -subpackages balloon:board:demo:evolution:projectile:tower:util:gui

jar:
	jar cfe livrable3a.jar demo.Livrable3a -C classes .
	jar cfe livrable3b.jar demo.Livrable3b -C classes .
	jar cfe livrable4a.jar demo.Livrable4a -C classes .
	jar cfe livrable4b.jar demo.Livrable4b -C classes .
	jar cfe livrable5.jar demo.Livrable5 -C classes .
	jar cfe MainGUI.jar gui.MainGUI -C classes .

runtests :
	java -jar junit-console.jar --class-path classes:test/classes --scan-class-path

clean:
	rm -rf docs
	rm -rf classes
	rm -rf test/classes
	rm -rf out/
	rm -rf livrable3a.jar livrable3b.jar livrable4a.jar livrable4b.jar MainGUI.jar

