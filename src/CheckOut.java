import java.util.Scanner;

public class CheckOut
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        double totalCost = 0.0;
        boolean moreItems = true;

        do
        {
            double itemPrice = SafeInput.getRangedDouble(in,
                    "Enter the price of the item", 0.50, 10.00); // .50 cents to $10.00 [cite: 146]
            totalCost += itemPrice;

            moreItems = SafeInput.getYNConfirm(in, "Do you have another item?");
        } while (moreItems);

        // Display the total cost formatted to 2 decimal places [cite: 147]
        System.out.printf("\nYour total cost is: $%.2f\n", totalCost);
    }
}