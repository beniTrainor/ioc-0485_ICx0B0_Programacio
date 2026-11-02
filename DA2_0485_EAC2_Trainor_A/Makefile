NAME	:= DA2_0485_EAC2_Trainor_A
PDF	:= $(NAME).pdf
SRC	:= ElectroMove.java \
	Vehicle.java \
	PuntCarrega.java \
	Coordenades.java \
	InputUtils.java
MAIN	:= ElectroMove

$(NAME): $(SRC) $(PDF)
	zip -r $(NAME).zip $(SRC) $(PDF)

all: $(NAME)

run: $(SRC)
	javac $(SRC) && java $(MAIN)

OBJ:= $(SRC:.java=.class)

clean:
	rm -f $(OBJ)
