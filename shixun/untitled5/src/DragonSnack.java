import java.util.Scanner;

public class DragonSnack {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("Name your dragin:");
        String dragon=input.nextLine() ;
                int hunger = 8;
        if (hunger > 5){
            hunger =hunger - 3 ;
        }
        System.out.println(dragon+"ate a magic snack!");
        System.out.println("Hunger now: "+hunger);
    }
}
