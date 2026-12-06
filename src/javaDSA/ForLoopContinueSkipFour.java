package javaDSA;

public class ForLoopContinueSkipFour {

    public static void main(String[] args) {
        // Loop from 1 up to 5, incrementing i by 1 at the end of each cycle
        for(int i = 1; i<=5; i++){
            // Check if 'i' is equal to 4
            if(i == 4){
                // Skip the rest of this iteration (do not print 4), jump to i++ and continue the loop
                continue;
            }
            // Prints for every iteration except when i == 4 (output: 1, 2, 3, 5)
            System.out.println(i + " ");
        }

    }
}
