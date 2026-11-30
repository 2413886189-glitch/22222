import java.awt.*;
import java.util.Scanner;

public class CreatureFestival {
    public static void main(String[] args) {
        Creature momo = new Creature("Momo",7,40);
        Creature luna = new Creature("Luna",8,42);


        System.out.println("Welcome to the Creature Festival!");
        momo.showStatus();
        luna.showStatus();


        Scanner input = new Scanner(System.in);
           for (int round = 1;round <= 3; round++){
               System.out.println("Round" + round);

        System.out.println("Momo: 1=player,2=rest");
        String choice = input.nextLine().trim();
        momo.takeTurn(choice);
        momo.showStatus();
               System.out.println("Luna: 1=play, 2=rest.Pick a choice:");
               String lunaChoice = input.nextLine().trim();
               luna.takeTurn(lunaChoice);
               luna.showStatus();
}
    }
}
    class Creature<usage> {


    Creature(String name, int energy, int happiness){
        this.name = name;
        this.energy = energy;
        this.happiness = happiness;
    }


    String name;
    int energy;
    int happiness;
    boolean competed = false;

    void snack(){
        energy = Math.min(10, energy + 1);
        happiness = Math.min(100, happiness + 5);
    }

    int compete(){
        if (energy < 3 || happiness < 65) return 0;
        int stars = happiness >= 85 ? 2 : 1;
        energy -= 3;
        happiness -= 20;
        competed = true;
        return stars;
    }


    void play() {
        if (camPlay()){
            System.out.println(name + " plays!");
            energy = energy - 2;
            happiness = Math.min(100,happiness + 15);
        }else{
            System.out.println(name + "is too tired");
        }
    }

    boolean camPlay(){
        boolean creatureCanPlay = energy >= 2;
        return creatureCanPlay;
    }

    void rest(){
        System.out.println(name + "rests.");
        energy = energy + 3;
        happiness = happiness - 5;
    }
    void showStatus(){
        System.out.println(name + "has" + energy + "Energy and" + happiness + "Happiness.");
    }
    void takeTurn(String choice){
        if ("1" == choice){
            play();
        }
        else if ("2".equals(choice)){
            rest();
        } else {
            System.out.println("Invalid selection.");
        }
    }
}

