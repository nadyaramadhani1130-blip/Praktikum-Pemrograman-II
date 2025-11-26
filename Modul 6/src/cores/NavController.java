package cores;
import cores.factory.PageFactory;
import cores.menu.MenuComponent;
import cores.menu.MenuComposite;
import cores.menu.MenuLeaf;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class NavController {
    private MenuComponent menu;
    private InfInputHandler inputHandler;
    private LayoutManager layout;

    public NavController(MenuComponent menu, InfInputHandler inputHandler, LayoutManager layout) {
        this.menu = menu;
        this.inputHandler = inputHandler;
        this.layout = layout;
    }

    public String getKeyByIndex(int index) {
        List<String> keys = getFlatKeys(menu);
        if (index >= 1 && index <= keys.size()) {
            return keys.get(index - 1);
        }
        return "";
    }

    private List<String> getFlatKeys(MenuComponent root) {
        List<String> list = new ArrayList<>();
        if (root instanceof MenuComposite composite) {
            for (MenuComponent c : composite.getChild()) {
                list.add(c.getKey());
            }
        }
        return list;
    }

    public void showMenuFlat(){
        List<MenuComponent> leaves = collectLeaves(menu);
        for (int i = 0; i < leaves.size(); i++) {
            System.out.println((i + 1) + ". " + leaves.get(i).getTitle());
        }
    }

    public List<String> collectLeafkeys(){
        List<String> keys = new ArrayList<>();
        List<MenuComponent> leaves = collectLeaves(menu);
        for (MenuComponent m : leaves) keys.add(m.getKey());
        return keys;
    }

    private List<MenuComponent> collectLeaves(MenuComponent node) {
        List<MenuComponent> out = new ArrayList<>();
        collect(node, out);
        return out;
    }

    private void collect(MenuComponent node, List<MenuComponent> out) {
        String k = node.getKey();
        if (k != null && !k.isEmpty()) {
            out.add(node);
        } else {
            try {
                MenuComposite comp = (MenuComposite) node;
                for (MenuComponent c : comp.getChild()) {
                    collect(c, out);
                }
            } catch (ClassCastException e){

            }
        }
    }

    public void processChoice(int choiceIndex, Scanner scan) {
        List<String> keys = collectLeafkeys();
        if (choiceIndex < 1 || choiceIndex > keys.size()) {
            System.out.println("Pilihan Tidak Valid!");
            return;
        }
        String key = keys.get(choiceIndex - 1);
        Page page = PageFactory.create(key);
        layout.clearScreen();
        layout.showHeader();
        page.display(scan);
        layout.showFooter();
    }
}