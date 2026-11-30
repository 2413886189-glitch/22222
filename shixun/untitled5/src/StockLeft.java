public class StockLeft {
    public static void main(String[] args) {
        int stock = 18;
        int shinpped = 5;
        int damaged =2 ;
        int removed = shinpped + damaged;
        int remaining =stock - removed ;
        System.out.println("Removed="+ removed);
        System.out.println("Remaining="+remaining);
    }
}

