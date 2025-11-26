package cores;
import java.util.Scanner;
import cores.input.validator.ValidatorStrategy;

public class InputHandler implements InfInputHandler {
    @Override
    public int getMenuChoice(Scanner scan, ValidatorStrategy valid){
        while (true) {
            String line = scan.nextLine();
            if(valid == null || valid.validate(line)){
                try {
                    return Integer.parseInt(line);
                }catch (NumberFormatException e){
                    System.out.println("Input tidak valid. Mohon coba kembali.");
                }
            } else {
                System.out.println(valid.message());
            }
            System.out.println("Coba lagi");
        }
    }

    @Override
    public String readLine(Scanner scan, String prompt, ValidatorStrategy valid){
        while (true) {
            System.out.print(prompt);
            String line = scan.nextLine();
            if (valid == null || valid.validate(line)){
                return line;
            } else {
                System.out.println(valid.message());
            }
        }
    }
}