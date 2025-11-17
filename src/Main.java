public class Main {
    public static void main(String[] args) {
        SlangWordList.initWith("resources/input.txt");
        SlangSearchHistory.initWith();
        DefinitionsSearchHistory.initWith();


        MainMenu mainMenu = new MainMenu();
        mainMenu.run();
    }
}