package pages;
import cores.Page;
import java.util.Scanner;

public class ExitPage extends Page {
    public ExitPage() {
        super("Keluar");
    }

    @Override
    public void display(Scanner scan) {
        System.out.println("Terima kasih telah menggunakan NR-CLI!");
        System.out.print("Semoga harimu menyenangkan ;D\n");
    }
}