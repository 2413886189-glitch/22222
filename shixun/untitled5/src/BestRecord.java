public class BestRecord {
    public static void main(String[] args) {
        int[] scores = {2,3,4,5};
        int best = 0;
        for (int i= 0; i<scores.length   ; i++){
            if (scores[i] > best) {
                    best =scores[i];
        }

        }
        System.out.println("Best=" + best);
    }
}
