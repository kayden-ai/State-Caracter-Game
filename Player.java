public class Player {
    public String name;
    public int xp = 0;
    public int hp = 100;
    public Level currentLevel;
    public boolean playing = true;

    public Player(String name) {
        this.name = name;
        this.currentLevel = new Novice(); // Start as a beginner
    }
}

// --- NOVICE LEVEL ---
class Novice implements Level {
    public void train(Player p) {
        p.xp += 20;
        System.out.println("You practiced basic moves. +20 XP.");
        if (p.xp >= 50) {
            System.out.println("Congrats! You reached Intermediate level.");
            p.currentLevel = new Intermediate();
        }
    }
    public void meditate(Player p) { System.out.println("You don't know how to meditate yet."); }
    public void fight(Player p) { System.out.println("You are too weak to fight!"); }
    public String getName() { return "Novice"; }
}

// --- INTERMEDIATE LEVEL ---
class Intermediate implements Level {
    public void train(Player p) {
        p.xp += 30;
        System.out.println("Advanced training done. +30 XP.");
        if (p.xp >= 150) {
            System.out.println("Level Up! You are now an Expert.");
            p.currentLevel = new Expert();
        }
    }
    public void meditate(Player p) {
        p.hp = 100; // Fully heal
        System.out.println("You rested and recovered all your HP.");
    }
    public void fight(Player p) { System.out.println("You aren't ready for a real fight yet."); }
    public String getName() { return "Intermediate"; }
}

// --- EXPERT LEVEL ---
class Expert implements Level {
    public void train(Player p) {
        p.xp += 40;
        System.out.println("Master training... +40 XP.");
        checkWin(p);
    }
    public void meditate(Player p) {
        p.hp = 100;
        System.out.println("Zen state! Health full.");
    }
    public void fight(Player p) {
        p.hp -= 40;
        p.xp += 100;
        System.out.println("A tough fight! -40 HP, +100 XP.");
        if (p.hp <= 0) {
            System.out.println("You died in battle. Game Over.");
            p.playing = false;
        }
        checkWin(p);
    }
    void checkWin(Player p) {
        if (p.xp >= 400) {
            System.out.println("You reached Master level! You win the game!");
            p.playing = false;
        }
    }
    public String getName() { return "Expert"; }
}