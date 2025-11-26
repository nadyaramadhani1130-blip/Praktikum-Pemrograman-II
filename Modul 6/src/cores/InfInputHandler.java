package cores;
import java.util.Scanner;
import cores.input.validator.ValidatorStrategy;

public interface InfInputHandler {
    int getMenuChoice(Scanner scan, ValidatorStrategy valid);
    String readLine(Scanner scan, String prompt, ValidatorStrategy valid);
}