package pages;
import cores.Page;
import java.util.Scanner;

public class HomePage extends Page {
    public HomePage() {
        super("Halaman Utama");
    }

    @Override
    public void display(Scanner scan) {
        System.out.println("Selamat datang di halaman utama NR-CLI!");
        System.out.print("Masukkan Nama Anda: ");
        String name = scan.nextLine();
        System.out.println("\nHalo, " + name + "!");
        System.out.println("Senang bertemu dengan " + name + " hari ini.");
    }
}