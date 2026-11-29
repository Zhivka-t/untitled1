public class Score {
    public static void main(String[] args) {
        int score = 100;

        if (score < 0 || score > 100) {
            System.out.println("Invalid score");
        } else if (score >= 90) {
            System.out.println("A");
        } else if (score >= 80) {
            System.out.println("B");
        } else if (score >= 70) {
            System.out.println("C");
        } else if (score >= 60) {
            System.out.println("D");
        } else {
            System.out.println("F");
        }
    }
}


    //Convert a score 0-100 to a grade (90+ A, 80+ B, 70+ C, 60+ D, else F) with else-if. Print Invalid score outside the range.


