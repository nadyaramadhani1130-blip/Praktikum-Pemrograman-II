package cores;

public class LayoutManager {
    public void showHeader() {
        System.out.println("========================== ~ NR-CLI ~ =========================");
    }

    public void showFooter() {
        System.out.println("====================== ~ (C) 2025 NRCLI ~ =====================\n");
    }

    public void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}