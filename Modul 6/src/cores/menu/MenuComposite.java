package cores.menu;
import java.util.ArrayList;
import java.util.List;

public class MenuComposite extends MenuComponent {
    private String title;
    private List<MenuComponent> child =  new ArrayList<>();
    private String key;

    public MenuComposite(String title, String key){
        this.title = title;
        this.key = key;
    }

    @Override
    public void add(MenuComponent component){
        child.add(component);
    }

    @Override
    public void remove(MenuComponent component){
        child.remove(component);
    }

    @Override
    public MenuComponent getChild(int index){
        return child.get(index);
    }

    @Override
    public void display(String prefix){
        System.out.println(prefix + title);
        for (MenuComponent c : child){
            c.display(prefix + " ");
        }
    }

    @Override
    public String getKey(){
        return key;
    }

    @Override
    public String getTitle(){
        return title;
    }

    public List<MenuComponent> getChild() {
        return child;
    }
}