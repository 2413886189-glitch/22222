public class day3 {
    static void awardBonus(Scorekeeper keeper) {
        keeper.points += 3;
    }
    static void changeCopy(int points) {
        points = 99;
    }
    public static void main(String[] args) {
        Scorekeeper pip = new Scorekeeper("Pip", 5);
        Scorekeeper nova = new Scorekeeper("Nova", 7);
        pip.addPoints(2);
        awardBonus(pip);
        int number = 6;
        changeCopy(number);
        System.out.println(pip.name + "=" + pip.points);
        System.out.println(nova.name + "=" + nova.points);
        System.out.println("number=" + number);
    }
}
class Scorekeeper {
    String name;
    int points;
    Scorekeeper(String name, int points) {
        this.name = name;
        this.points = points;
    }
    void addPoints(int amount) {
        this.points += amount;
    }
}