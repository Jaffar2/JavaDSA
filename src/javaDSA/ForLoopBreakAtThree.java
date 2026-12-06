package javaDSA;

public class ForLoopBreakAtThree {

    public static void main(String[] args) {
        // Loop from 1 up to 5, increasing i by 1 after each iteration
        for(int i = 1; i <=5; i++){
            // Check if 'i' has reached 3 before printing it
            if(i == 3){
              break;
            }
            // Only runs for values of i 'where' the break above did not trigger (here: 1 and 2)
            System.out.println(i + " ");
        }

    }
}
