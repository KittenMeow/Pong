SRC := src
OBJ := obj
SRC_FILES := $(wildcard $(SRC)/*.java)
OBJ_FILES := $(wildcard $(OBJ)/*.class)

all: compile run

compile: $(SRC_FILES)
	@ mkdir -p $(OBJ)
	javac -d ./$(OBJ) $^

run: $(OBJ_FILES)
	java -cp $(OBJ) Main

clean: 
	rm -rf ./$(OBJ)

