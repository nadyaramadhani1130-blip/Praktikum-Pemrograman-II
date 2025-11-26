package cores;
import java.util.Scanner;

public abstract class Page {
    private String title;

    public Page(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public abstract void display(Scanner scan);
}
