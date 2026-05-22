public class Player implements Comparable<Player> {
    String name;
    int points;

    Player(String name, int points){
        this.name = name;
        this.points = points;
    }


    @Override
    public int compareTo(Player player) {
        return  player.points - this.points;
    }

    @Override
    public String toString() {
        return this.name + "                   "  + this.points;
    }
}
