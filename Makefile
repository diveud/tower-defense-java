.PHONY: all classes tests docs doc jar runtests clean

all: classes docs jar

classes:
	@mkdir -p classes
	javac -d classes -sourcepath src src/balloon/*.java src/board/*.java src/demo/*.java src/evolution/*.java src/projectile/*.java src/tower/*.java src/util/*.java src/util/listchooser/*.java src/util/listchooser/util/*.java src/gui/*.java

tests: classes
	@mkdir -p tests/classes
	javac -d tests/classes -cp classes:junit-console.jar -sourcepath tests tests/balloon/*.java tests/board/*.java tests/evolution/*.java tests/projectile/*.java tests/tower/*.java tests/util/*.java

docs:
	@mkdir -p docs
	javadoc -d docs -sourcepath src -subpackages balloon:board:demo:evolution:projectile:tower:util:gui

# Alias pour que "make doc" et "make docs" fonctionnent tous les deux
doc: docs

jar: classes
	@mkdir -p jar
	jar cfe jar/towerdefense-a-interactive.jar demo.MainAInteractive -C classes .
	jar cfe jar/towerdefense-b-interactive.jar demo.MainBInteractive -C classes .
	jar cfe jar/towerdefense-a-random.jar demo.MainANonInteractive -C classes .
	jar cfe jar/towerdefense-b-random.jar demo.MainBNonInteractive -C classes .
	jar cfe jar/towerdefense-gui.jar gui.MainGUI -C classes .

runtests: tests
	java -jar junit-console.jar --class-path classes:tests/classes --scan-class-path

clean:
	rm -rf docs
	rm -rf classes
	rm -rf tests/classes
	rm -rf out/
	rm -f jar/*.jar