JAVAC = javac
JFLAGS = -g

MAIN_CLASS = Octopunks

SOURCES = AssembleurParser.java Entity.java File.java Instruction.java JumpInstruction.java Level.java Octopunks.java Piece.java PieceType.java Point.java Porte.java Queue.java Register.java Robot.java Stack.java


CLASSES_DIR = classes

JAR_FILE = octopunks.jar

default: build

$(CLASSES_DIR):
	mkdir -p $(CLASSES_DIR)

build: $(CLASSES_DIR)
	$(JAVAC) $(JFLAGS) -d $(CLASSES_DIR) $(SOURCES)

run: build
	java -cp $(CLASSES_DIR) $(MAIN_CLASS)

jar: build
	jar cvfe $(JAR_FILE) $(MAIN_CLASS) -C $(CLASSES_DIR) .

clean:
	rm -rf $(CLASSES_DIR) $(JAR_FILE)
