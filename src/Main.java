public class Main {
    public static void main(String[] args) {
        //Initialize
//        SlangWordList swl = new SlangWordList();
        SlangWordList.initWith("resources/slang.txt");
        MainMenu mainMenu = new MainMenu();
        mainMenu.run();
    }
}