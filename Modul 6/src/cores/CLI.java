package cores;
import cores.input.validator.NumValidator;
import cores.input.validator.NonEmptyValidator;
import cores.menu.MenuComposite;
import cores.menu.MenuLeaf;
import java.util.Scanner;

public class CLI {
    private NavController nav;
    private LayoutManager layout;
    private InfInputHandler inputHandler;
    private boolean running;

    public CLI() {
        this.inputHandler = new InputHandler();
        this.layout = new LayoutManager();

        MenuComposite root = new MenuComposite("Menu Utama", "");
        root.add(new MenuLeaf("Halaman Utama", "Home"));
        root.add(new MenuLeaf("Profile", "Profile"));
        root.add(new MenuLeaf("Tentang Kami", "About"));
        root.add(new MenuLeaf("Keluar", "Exit"));

        this.nav = new NavController(root, inputHandler, layout);
        this.running = true;
    }

    public void run(){
        Scanner scan = new Scanner(System.in);
        while(running){
            layout.clearScreen();
            layout.showHeader();
            System.out.println("Menu Utama");
            nav.showMenuFlat();

            System.out.print("\nMasukkan Pilihan: ");
            int choice = inputHandler.getMenuChoice(scan, new NumValidator());
            layout.showFooter();
            System.out.println();

            layout.clearScreen();
            String selectedKey = nav.getKeyByIndex(choice);
            if (selectedKey.equals("Exit")) {
                layout.clearScreen();
                nav.processChoice(choice, scan); // tampilkan ExitPage
                running = false;
                return;
            }
            nav.processChoice(choice, scan);

            System.out.print("\nTekan Enter untuk melanjutkan...");
            scan.nextLine();
        }
        scan.close();
    }
}