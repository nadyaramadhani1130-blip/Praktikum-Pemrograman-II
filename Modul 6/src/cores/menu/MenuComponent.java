package cores.menu;

public abstract class MenuComponent {
    public abstract void display(String prefix);

    public abstract String getKey();

    public abstract String getTitle();

    public void add(MenuComponent component) {

    }

    public void remove(MenuComponent component) {

    }

    public MenuComponent getChild(int index) {
        return null;
    }
}