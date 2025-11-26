package cores.factory;
import cores.Page;
import pages.*;

public class PageFactory {
    public static Page create(String key){
        switch(key){
            case "Home": return new HomePage();
            case "Profile": return new ProfilePage();
            case "About": return new AboutPage();
            case "Exit": return new ExitPage();
            default: return new HomePage();
        }
    }
}