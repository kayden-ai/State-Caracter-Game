import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Welcome to the Game! Enter your name:");
        String playerName = sc.nextLine();
        Player hero = new Player(playerName);

        while (hero.playing) {
            System.out.println("\n--- " + hero.name + " (" + hero.currentLevel.getName() + ") ---");
            System.out.println("HP: " + hero.hp + " | XP: " + hero.xp);
            System.out.println("Choose action: 1 (Train), 2 (Meditate), 3 (Fight)");
            
            String choice = sc.nextLine();

            if (choice.equals("1")) {
                hero.currentLevel.train(hero);
            } else if (choice.equals("2")) {
                hero.currentLevel.meditate(hero);
            } else if (choice.equals("3")) {
                hero.currentLevel.fight(hero);
            } else {
                System.out.println("Invalid choice, try again.");
            }
        }
        System.out.println("Game Finished.");
        sc.close();
    }
}