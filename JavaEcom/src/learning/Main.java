package learning;

public class Main {
    public static void main(String[] args) {
        Menu menu = new MainMenu();
        ApplicationContext.getInstance().setMainMenu(menu);
        menu.start();
    }
}

