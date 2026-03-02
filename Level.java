public interface Level {
    void train(Player p);
    void meditate(Player p);
    void fight(Player p);
    String getName();
}