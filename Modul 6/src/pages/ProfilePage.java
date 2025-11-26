package pages;
import cores.Page;
import java.util.Scanner;

public class ProfilePage extends Page {
    public ProfilePage() {
        super("Profile");
    }

    @Override
    public void display(Scanner scanner) {
        System.out.println("Yuk, lengkapi profilemu sekarang!");
        System.out.print("Nama: ");
        String name = scanner.nextLine();
        System.out.print("Program Studi: ");
        String ps = scanner.nextLine();
        System.out.println("\nProfile kamu keren banget " + name + "!");
        System.out.println("Semoga kuliahmu di Program Studi " + ps + " lancar sampai akhir.");
        System.out.println("Semangat terus " + name + "!");
    }
}