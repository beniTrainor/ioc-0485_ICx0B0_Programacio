NAME	:= DA2_0485_EAC2_Trainor_A
ODT_TO_PDF := libreoffice --headless --convert-to pdf
ODT	:= $(NAME).odt
PDF	:= $(NAME).pdf
SRC	:= ElectroMove.java \
	Vehicle.java \
	PuntCarrega.java \
	Coordenades.java \
	InputUtils.java
MAIN	:= ElectroMove

$(NAME): $(SRC) $(ODT)
	$(ODT_TO_PDF) $(ODT)
	zip -r $(NAME).zip $(SRC) $(PDF)

all: $(NAME)

run: $(SRC)
	javac $(SRC) && java $(MAIN)

OBJ:= $(SRC:.java=.class)

clean:
	rm -f $(OBJ)

fclean: clean
	rm -f $(NAME).zip

re: fclean all
