public class SpaceChoice {
    public static void main(String[] args) {
        String raw = "1";
        String choice = raw.trim();
        int stars = 0;
        if ( "1".equals(choice)){
            stars =stars + 2;
        }
        System.out.println("Choice=[" + choice +"]");
        System.out.println("Stars=" + stars);
    }
}
