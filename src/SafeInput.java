import java.util.Scanner;

public class SafeInput
{
    /**
     *
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return a String response that is not zero length
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString = "";  // Set this to zero length. Loop runs until it isn't
        do
        {
            System.out.print("\n" + prompt + ": "); // show prompt add space
            retString = pipe.nextLine();
        } while (retString.length() == 0);

        return retString;
    }

    /**
     * Gets any int value from the user
     *
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return any int value
     */
    public static int getInt(Scanner pipe, String prompt)
    {
        int retVal = 0;
        String trash = "";
        boolean done = false;

        do
        {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextInt())
            {
                retVal = pipe.nextInt();
                pipe.nextLine();  // clear the newline from the buffer
                done = true;
            }
            else
            {
                trash = pipe.nextLine();
                System.out.println("You must enter an integer, not: " + trash);
            }
        } while (!done);

        return retVal;
    }

    /**
     * Gets any double value from the user
     *
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return any double value
     */
    public static double getDouble(Scanner pipe, String prompt)
    {
        double retVal = 0;
        String trash = "";
        boolean done = false;

        do
        {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextDouble())
            {
                retVal = pipe.nextDouble();
                pipe.nextLine();  // clear the newline from the buffer
                done = true;
            }
            else
            {
                trash = pipe.nextLine();
                System.out.println("You must enter a number, not: " + trash);
            }
        } while (!done);

        return retVal;
    }

    /**
     * Gets an int value within an inclusive range
     *
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @param low low value for the inclusive range
     * @param high high value for the inclusive range
     * @return an int value between low and high inclusive
     */
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
    {
        int retVal = 0;
        String trash = "";
        boolean done = false;

        do
        {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextInt())
            {
                retVal = pipe.nextInt();
                pipe.nextLine();  // clear the newline from the buffer
                if (retVal >= low && retVal <= high)
                {
                    done = true;
                }
                else
                {
                    System.out.println("You must enter a value in the range [" + low + " - " + high + "]: " + retVal);
                }
            }
            else
            {
                trash = pipe.nextLine();
                System.out.println("You must enter an integer, not: " + trash);
            }
        } while (!done);

        return retVal;
    }

    /**
     * Gets a double value within an inclusive range
     *
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @param low low value for the inclusive range
     * @param high high value for the inclusive range
     * @return a double value between low and high inclusive
     */
    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high)
    {
        double retVal = 0;
        String trash = "";
        boolean done = false;

        do
        {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextDouble())
            {
                retVal = pipe.nextDouble();
                pipe.nextLine();  // clear the newline from the buffer
                if (retVal >= low && retVal <= high)
                {
                    done = true;
                }
                else
                {
                    System.out.println("You must enter a value in the range [" + low + " - " + high + "]: " + retVal);
                }
            }
            else
            {
                trash = pipe.nextLine();
                System.out.println("You must enter a number, not: " + trash);
            }
        } while (!done);

        return retVal;
    }

    /**
     * Gets a Y or N answer from the user
     *
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return true for Y/y, false for N/n
     */
    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {
        String response = "";
        boolean done = false;

        do
        {
            System.out.print("\n" + prompt + " [Y/N]: ");
            response = pipe.nextLine().trim();
            if (response.equalsIgnoreCase("Y") || response.equalsIgnoreCase("N"))
            {
                done = true;
            }
            else
            {
                System.out.println("You must answer [Y/N], not: " + response);
            }
        } while (!done);

        return response.equalsIgnoreCase("Y");
    }

    /**
     * Gets a String that matches a RegEx pattern
     *
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @param regEx the RegEx pattern the input must match
     * @return a String that matches the pattern
     */
    public static String getRegExString(Scanner pipe, String prompt, String regEx)
    {
        String response = "";
        boolean done = false;

        do
        {
            System.out.print("\n" + prompt + ": ");
            response = pipe.nextLine();
            if (response.matches(regEx))
            {
                done = true;
            }
            else
            {
                System.out.println("Invalid input: " + response);
            }
        } while (!done);

        return response;
    }

    /**
     * Prints a 60 character wide header with the message centered
     *
     * @param msg the message to center in the header
     */
    public static void prettyHeader(String msg)
    {
        final int WIDTH = 60;

        // top line of stars
        for (int i = 0; i < WIDTH; i++)
        {
            System.out.print("*");
        }
        System.out.println();

        // middle line: 3 stars, centered message, 3 stars
        int spaces = WIDTH - 6 - msg.length();
        int leftSpaces = spaces / 2;
        int rightSpaces = spaces - leftSpaces;

        for (int i = 0; i < 3; i++)
        {
            System.out.print("*");
        }
        for (int i = 0; i < leftSpaces; i++)
        {
            System.out.print(" ");
        }
        System.out.print(msg);
        for (int i = 0; i < rightSpaces; i++)
        {
            System.out.print(" ");
        }
        for (int i = 0; i < 3; i++)
        {
            System.out.print("*");
        }
        System.out.println();

        // bottom line of stars
        for (int i = 0; i < WIDTH; i++)
        {
            System.out.print("*");
        }
        System.out.println();
    }
}