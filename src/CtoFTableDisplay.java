public class CtoFTableDisplay
{
    public static void main(String[] args)
    {
        // Print the table header
        System.out.println("-------------------------");
        System.out.printf("| %-10s | %-10s |\n", "Celsius", "Fahrenheit");
        System.out.println("-------------------------");

        // Loop from -100 to 100 in 1-degree increments [cite: 183]
        for (int c = -100; c <= 100; c++)
        {
            double f = CtoF(c); // Call the conversion method
            // Use printf to align the columns (e.g., 5 spaces for int, 6 spaces and 2 decimal places for double) [cite: 183]
            System.out.printf("| %-10d | %-10.2f |\n", c, f);
        }

        System.out.println("-------------------------");
    }

    // Static method for conversion, placed outside of and after main [cite: 179, 181]
    /**
     * @param Celsius The temperature in Celsius
     * @return The equivalent temperature in Fahrenheit
     */
    public static double CtoF(double Celsius)
    {
        // Fahrenheit = (Celsius * 9/5) + 32 [cite: 178]
        return (Celsius * 9.0/5.0) + 32.0;
    }
}