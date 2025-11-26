package cores.menu;

public class MenuLeaf extends MenuComponent {
    private String title;
    private String key;

    public MenuLeaf(String title, String key) {
        this.title = title;
        this.key = key;
    }

    @Override
    public void display(String prefix){
        System.out.print(prefix + title);
    }

    @Override
    public String getKey(){
        return key;
    }

    @Override
    public String getTitle(){
        return title;
    }
}