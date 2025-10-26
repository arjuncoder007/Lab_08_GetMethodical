import java.util.Scanner;

public class Reggie
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        // 1. SSN pattern: ^\d{3}-\d{2}-\d{4}$ [cite: 152]
        String ssnPattern = "^\\d{3}-\\d{2}-\\d{4}$";
        String ssn = SafeInput.getRegExString(in, "Enter your Social Security Number (SSN)", ssnPattern);

        // 2. UC Student M number pattern: ^(M|m)\d{5}$ [cite: 153]
        String mNumPattern = "^(M|m)\\d{5}$";
        String mNum = SafeInput.getRegExString(in, "Enter your UC Student M Number", mNumPattern);

        // 3. Menu choice pattern: ^[OoSsVvQq]$ [cite: 154]
        String menuPattern = "^[OoSsVvQq]$";
        String menuChoice = SafeInput.getRegExString(in, "Enter a menu choice (O/S/V/Q)", menuPattern);

        System.out.println("\n--- Input Summary ---");
        System.out.println("SSN: " + ssn);
        System.out.println("M Number: " + mNum);
        System.out.println("Menu Choice: " + menuChoice);
    }
}