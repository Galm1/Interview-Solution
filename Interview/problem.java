//package Interview;
 

public class problem {

    public static int whatIndex() {

        // Should be index 3 for 't'.
        String myString = "didthiswork";
        char[] charArray = myString.toCharArray();

        for (int i = 0; i < myString.length(); i++) {

            boolean uniqueChar = true;

            for (int j = 0; j < myString.length(); j++) {

                // The issue before was that the previous "return i" would break from the method
                // too early without comparing to every character.
                // So, it wouldnt check if the charcter was unique or not. It would just leave
                // the method at the first duplicate found.
                // Now it should check every index in the j loop.
                if (charArray[i] == charArray[j] && i != j) {

                    // We find a character that is not unique and move on to check the next.
                    uniqueChar = false;
                    break;
                }

            }
            // If the j loop never finds a dulpicate then uniqueChar remains true and the
            // if-statement returns whatever is in i and we've found our answer.
            if (uniqueChar) {
                return i;
            }

        }

        return -1;

    }

    public static void main(String[] args) {

        int x = problem.whatIndex();

        System.out.println(x);

    }
}