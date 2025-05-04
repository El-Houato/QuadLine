SOURCE_PATH := src/main/java/com
SOURCE_PATH_TEST := src/test/java/com

BIN_PATH := bin
BIN_PATH_TEST := bin-test

JUNIT_JAR := lib/junit-platform-console-standalone-1.12.0.jar
SVG_JAR := lib/svgSalamander-1.1.4.jar

JACKSON_CORE := lib/jackson-core-2.15.0.jar
JACKSON_ANNOTATION := lib/jackson-annotations-2.15.0.jar
JACKSON_DATABIND := lib/jackson-databind-2.15.0.jar

.PHONY: test run all clean compile.test run.test compile.main run.main

.test: compile.test run.test
.run: compile.main run.main
all: clean test run

# Check OS type for rm and mkdir commands
ifeq ($(OS),Windows_NT)
RM = rmdir /s /q
MKDIR = mkdir
SEP = ;
else
RM = rm -rf
MKDIR = mkdir -p
SEP = :
endif

# -------------------------
# |       Test code       |
# -------------------------
compile.test:
	@javac -d $(BIN_PATH_TEST) -sourcepath $(SOURCE_PATH):$(SOURCE_PATH_TEST) \
		-classpath "$(JUNIT_JAR)$(SEP)$(SVG_JAR)$(SEP)$(BIN_PATH_TEST)$(SEP)$(JACKSON_ANNOTATION)$(SEP)$(JACKSON_DATABIND)$(SEP)$(JACKSON_CORE)" \
		$(wildcard $(SOURCE_PATH)/util/graph/*.java) \
		$(wildcard $(SOURCE_PATH)/util/sound/*.java) \
		$(wildcard $(SOURCE_PATH)/util/json/*.java) \
		$(wildcard $(SOURCE_PATH)/util/theme/*.java) \
		$(wildcard $(SOURCE_PATH)/util/*.java) \
		\
		$(wildcard $(SOURCE_PATH)/model/*.java) \
		\
		$(wildcard $(SOURCE_PATH)/view/components/*.java) \
		$(wildcard $(SOURCE_PATH)/view/ui/*.java) \
		$(wildcard $(SOURCE_PATH)/view/*.java) \
		\
		$(wildcard $(SOURCE_PATH)/core/graph/*.java) \
		$(wildcard $(SOURCE_PATH)/core/segments/*.java) \
		$(wildcard $(SOURCE_PATH)/core/tiles/behaviour/*.java) \
		$(wildcard $(SOURCE_PATH)/core/tiles/*.java) \
		$(wildcard $(SOURCE_PATH)/core/*.java) \
		\
		$(wildcard $(SOURCE_PATH)/controller/*.java) \
		\
		$(wildcard $(SOURCE_PATH)/*.java) \
		\
		$(wildcard $(SOURCE_PATH_TEST)/*.java)

run.test:
	@java -jar "$(JUNIT_JAR)" --class-path "$(BIN_PATH_TEST)$(SEP)$(SVG_JAR)" --scan-class-path

test: compile.test run.test

# -------------------------
# |       Main code       |
# -------------------------
compile.main:
	@javac -d $(BIN_PATH) -sourcepath $(SOURCE_PATH) \
		-classpath "$(SVG_JAR)$(SEP)$(BIN_PATH)$(SEP)$(JACKSON_ANNOTATION)$(SEP)$(JACKSON_DATABIND)$(SEP)$(JACKSON_CORE)" \
		$(wildcard $(SOURCE_PATH)/util/graph/*.java) \
		$(wildcard $(SOURCE_PATH)/util/sound/*.java) \
		$(wildcard $(SOURCE_PATH)/util/json/*.java) \
		$(wildcard $(SOURCE_PATH)/util/theme/*.java) \
		$(wildcard $(SOURCE_PATH)/util/*.java) \
		\
		$(wildcard $(SOURCE_PATH)/model/*.java) \
		\
		$(wildcard $(SOURCE_PATH)/view/components/*.java) \
		$(wildcard $(SOURCE_PATH)/view/ui/*.java) \
		$(wildcard $(SOURCE_PATH)/view/*.java) \
		\
		$(wildcard $(SOURCE_PATH)/core/graph/*.java) \
		$(wildcard $(SOURCE_PATH)/core/segments/*.java) \
		$(wildcard $(SOURCE_PATH)/core/tiles/behaviour/*.java) \
		$(wildcard $(SOURCE_PATH)/core/tiles/*.java) \
		$(wildcard $(SOURCE_PATH)/core/*.java) \
		\
		$(wildcard $(SOURCE_PATH)/controller/*.java) \
		\
		$(wildcard $(SOURCE_PATH)/*.java)

run.main:
	@java -cp "$(BIN_PATH)$(SEP)$(SVG_JAR)$(SEP)$(JACKSON_ANNOTATION)$(SEP)$(JACKSON_DATABIND)$(SEP)$(JACKSON_CORE)" com.Main

run: compile.main run.main

clean:
	-@$(RM) $(BIN_PATH) $(BIN_PATH_TEST)

	-@$(MKDIR) $(BIN_PATH)
	-@$(MKDIR) $(BIN_PATH_TEST)
