SOURCE_PATH := src/main/java/com
SOURCE_PATH_TEST := src/test/java/com

BIN_PATH := bin
BIN_PATH_TEST := bin-test

.PHONY: test run all clean compile.test run.test compile.main run.main

.test: compile.test run.test
.run: compile.main run.main
all: clean test run

# Check OS type for rm and mkdir commands
# Here before variables SPACES are NEEDED and no TABULATIONS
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
		$(wildcard $(SOURCE_PATH)/util/graph/*.java) \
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
		$(wildcard $(SOURCE_PATH)/core/tiles/*.java) \
		$(wildcard $(SOURCE_PATH)/core/*.java) \
		\
		$(wildcard $(SOURCE_PATH)/controller/*.java) \
		\
		$(wildcard $(SOURCE_PATH)/*.java) \
		\
		$(wildcard $(SOURCE_PATH_TEST)/*.java)

run.test:
	@java -ea -cp $(BIN_PATH_TEST) com.TestMain

test: compile.test run.test

# -------------------------
# |       Main code       |
# -------------------------
compile.main:
	@javac -d $(BIN_PATH) -sourcepath $(SOURCE_PATH) \
		$(wildcard $(SOURCE_PATH)/util/graph/*.java) \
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
		$(wildcard $(SOURCE_PATH)/core/tiles/*.java) \
		$(wildcard $(SOURCE_PATH)/core/*.java) \
		\
		$(wildcard $(SOURCE_PATH)/controller/*.java) \
		\
		$(wildcard $(SOURCE_PATH)/*.java)

run.main:
	@java -cp $(BIN_PATH) com.Main

run: compile.main run.main

clean:
	-@$(RM) $(BIN_PATH) $(BIN_PATH_TEST)

	-@$(MKDIR) $(BIN_PATH)
	-@$(MKDIR) $(BIN_PATH_TEST)