import java.util.Scanner;

public class DevTest {
    public static void main(String[] args) {


        class SafeInput {
            // Part A: getNonZeroLenString

            /**
             * @param pipe a Scanner opened to read from System.in
             * @param prompt prompt for the user
             * @return a String response that is not zero length
             */
            public static String getNonZeroLenString(Scanner pipe, String prompt) {
                String retString = ""; // Set this to zero length. Loop runs until it isn't [cite: 68]
                do {
                    System.out.print("\n" + prompt + ": "); // show prompt add space [cite: 71]
                    retString = pipe.nextLine();
                } while (retString.length() == 0); // Loop until length is not zero [cite: 73]

                return retString;
            }

        }
    }
}
