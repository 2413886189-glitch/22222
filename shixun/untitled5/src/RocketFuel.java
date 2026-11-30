public class RocketFuel {
    public static void main(String[] args) {
        Rocket rocket = new Rocket();
        rocket.fuel = 4;
        rocket.refuel (3);
        if (rocket.canLaunch()){
            rocket.fuel = rocket.fuel -5;
            System.out.println("Launch! Fuel=" + rocket.fuel);
        }
    }
}
class Rocket{
    int fuel;
    void refuel(int amount){
        fuel = fuel + amount;
    }
    boolean canLaunch(){
        return fuel >=5;
    }
}