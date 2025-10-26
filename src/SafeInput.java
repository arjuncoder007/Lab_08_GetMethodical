import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SafeInput
{
    // Part A: getNonZeroLenString

    /**
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return a String response that is not zero length
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString = ""; // Set this to zero length. Loop runs until it isn't [cite: 68]
        do
        {
            System.out.print("\n" + prompt + ": "); // show prompt add space [cite: 71]
            retString = pipe.nextLine();
        } while (retString.length() == 0); // Loop until length is not zero [cite: 73]

        return retString;
    }

    // Part B: getInt
    /**
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return an integer input from the user (unconstrained)
     */
    public static int getInt(Scanner pipe, String prompt)
    {
        int retInt = 0;
        String trash = "";
        boolean done = false;

        do
        {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextInt()) // Check if the next token is an integer [cite: 79]
            {
                retInt = pipe.nextInt();
                pipe.nextLine(); // Clear the buffer/pipe (the newline fix) [cite: 79]
                done = true;
            }
            else
            {
                trash = pipe.nextLine(); // Read and discard the trash [cite: 79]
                System.out.println("Invalid input! You must enter an integer, not: " + trash);
            }
        } while (!done);

        return retInt;
    }

    // Part C: getDouble
    /**
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return a double input from the user (unconstrained)
     */
    public static double getDouble(Scanner pipe, String prompt)
    {
        double retDouble = 0;
        String trash = "";
        boolean done = false;

        do
        {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextDouble()) // Check if the next token is a double [cite: 86]
            {
                retDouble = pipe.nextDouble();
                pipe.nextLine(); // Clear the buffer/pipe (the newline fix) [cite: 86]
                done = true;
            }
            else
            {
                trash = pipe.nextLine(); // Read and discard the trash [cite: 86]
                System.out.println("Invalid input! You must enter a double, not: " + trash);
            }
        } while (!done);

        return retDouble;
    }

    // Part D: getRangedInt
    /**
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @param low the low value for the input range (inclusive)
     * @param high the high value for the input range (inclusive)
     * @return an integer within the specified range
     */
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
    {
        int retInt = 0;
        String trash = "";
        boolean done = false;

        do
        {
            // Append the range to the prompt [cite: 97]
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextInt())
            {
                retInt = pipe.nextInt();
                pipe.nextLine(); // Clear the buffer/pipe (the newline fix) [cite: 93]

                if (retInt >= low && retInt <= high) // Check for inclusive range [cite: 92]
                {
                    done = true;
                }
                else
                {
                    System.out.println("You must enter a value within the range " + low + " - " + high);
                }
            }
            else
            {
                trash = pipe.nextLine(); // Read and discard the trash [cite: 93]
                System.out.println("Invalid input! You must enter an integer, not: " + trash);
            }
        } while (!done);

        return retInt;
    }

    // Part E: getRangedDouble
    /**
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @param low the low value for the input range (inclusive)
     * @param high the high value for the input range (inclusive)
     * @return a double within the specified range
     */
    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high)
    {
        double retDouble = 0;
        String trash = "";
        boolean done = false;

        do
        {
            // Append the range to the prompt [cite: 106]
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextDouble())
            {
                retDouble = pipe.nextDouble();
                pipe.nextLine(); // Clear the buffer/pipe

                if (retDouble >= low && retDouble <= high) // Check for inclusive range
                {
                    done = true;
                }
                else
                {
                    System.out.println("You must enter a value within the range " + low + " - " + high);
                }
            }
            else
            {
                trash = pipe.nextLine(); // Read and discard the trash
                System.out.println("Invalid input! You must enter a double, not: " + trash);
            }
        } while (!done);

        return retDouble;
    }

    // Part F: getYNConfirm
    /**
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return true for 'Y' or 'y', false for 'N' or 'n' [cite: 111, 113]
     */
    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {
        String input = "";
        boolean done = false;
        boolean retVal = false;

        do
        {
            System.out.print("\n" + prompt + " [Y/N]: ");
            input = pipe.nextLine();

            // Accept y, Y, n, or N [cite: 112]
            if (input.equalsIgnoreCase("Y"))
            {
                retVal = true;
                done = true;
            }
            else if (input.equalsIgnoreCase("N"))
            {
                retVal = false;
                done = true;
            }
            else
            {
                System.out.println("Invalid input! Please enter Y or N.");
            }
        } while (!done);

        return retVal;
    }

    // Part G: getRegExString
    /**
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @param regEx the regular expression pattern to match [cite: 123]
     * @return a String that matches the specified RegEx pattern
     */
    public static String getRegExString(Scanner pipe, String prompt, String regEx)
    {
        String input = "";
        boolean done = false;
        Pattern pattern = Pattern.compile(regEx); // Compile the RegEx pattern once

        do
        {
            System.out.print("\n" + prompt + " (" + regEx + "): ");
            input = pipe.nextLine();

            // Check if the input matches the pattern
            if (input.matches(regEx)) // This works just as well as Pattern.matcher()...
            {
                done = true;
            }
            else
            {
                System.out.println("Invalid input! Input must match the pattern: " + regEx);
            }
        } while (!done);

        return input;
    }

    // Part H: Program 06: prettyHeader
    /**
     * @param msg The message to center in the header.
     * Generates a 60-character wide header with the message centered[cite: 170, 172].
     */
    public static void prettyHeader(String msg)
    {
        final int WIDTH = 60;
        final int STAR_COUNT = 3; // Stars on either side [cite: 167]

        // Calculate padding spaces for centering
        int msgLen = msg.length();
        int availableSpace = WIDTH - (STAR_COUNT * 2); // 60 - 6 = 54
        int totalPadding = availableSpace - msgLen;

        // Determine spaces before and after the message
        // Integer division naturally handles the 'floor' for padding1 [cite: 173]
        int padding1 = totalPadding / 2;
        int padding2 = totalPadding - padding1;

        // Line 1: 60 stars [cite: 162]
        for (int i = 0; i < WIDTH; i++)
        {
            System.out.print("*");
        }
        System.out.println(); // Newline

        // Line 2: Stars, padding, message, padding, stars [cite: 163]
        System.out.print("***");
        for (int i = 0; i < padding1; i++)
        {
            System.out.print(" ");
        }
        System.out.print(msg);
        for (int i = 0; i < padding2; i++)
        {
            System.out.print(" ");
        }
        System.out.println("***"); // Newline

        // Line 3: 60 stars [cite: 164]
        for (int i = 0; i < WIDTH; i++)
        {
            System.out.print("*");
        }
        System.out.println(); // Newline
    }
}