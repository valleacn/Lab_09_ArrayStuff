import java.util.Scanner;

/**
 * Library of static, bullet-proof console input methods.
 */
public class SafeInput
{
    /**
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return a String response that is not zero length
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString = ""; // Set this to zero length. Loop runs until it isn't
        do
        {
            System.out.print("\n" + prompt + ": "); // show prompt add space
            retString = pipe.nextLine();
        } while (retString.length() == 0);

        return retString;
    }

    /**
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return an int entered by the user
     */
    public static int getInt(Scanner pipe, String prompt)
    {
        int retInt = 0;
        boolean done = false;
        String trash = "";
        do
        {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextInt())
            {
                retInt = pipe.nextInt();
                pipe.nextLine(); // clear the newline
                done = true;
            }
            else
            {
                trash = pipe.nextLine();
                System.out.println("You must enter an integer, not: " + trash);
            }
        } while (!done);

        return retInt;
    }

    /**
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return a double entered by the user
     */
    public static double getDouble(Scanner pipe, String prompt)
    {
        double retDouble = 0;
        boolean done = false;
        String trash = "";
        do
        {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextDouble())
            {
                retDouble = pipe.nextDouble();
                pipe.nextLine(); // clear the newline
                done = true;
            }
            else
            {
                trash = pipe.nextLine();
                System.out.println("You must enter a number, not: " + trash);
            }
        } while (!done);

        return retDouble;
    }

    /**
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user (the [low - high] range is appended)
     * @param low low end of the inclusive range
     * @param high high end of the inclusive range
     * @return an int within [low, high]
     */
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
    {
        int retInt = 0;
        boolean done = false;
        String trash = "";
        do
        {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextInt())
            {
                retInt = pipe.nextInt();
                pipe.nextLine(); // clear the newline
                if (retInt >= low && retInt <= high)
                {
                    done = true;
                }
                else
                {
                    System.out.println("Out of range: " + retInt + ". Enter a value from " + low + " to " + high + ".");
                }
            }
            else
            {
                trash = pipe.nextLine();
                System.out.println("You must enter an integer, not: " + trash);
            }
        } while (!done);

        return retInt;
    }

    /**
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user (the [low - high] range is appended)
     * @param low low end of the inclusive range
     * @param high high end of the inclusive range
     * @return a double within [low, high]
     */
    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high)
    {
        double retDouble = 0;
        boolean done = false;
        String trash = "";
        do
        {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextDouble())
            {
                retDouble = pipe.nextDouble();
                pipe.nextLine(); // clear the newline
                if (retDouble >= low && retDouble <= high)
                {
                    done = true;
                }
                else
                {
                    System.out.println("Out of range: " + retDouble + ". Enter a value from " + low + " to " + high + ".");
                }
            }
            else
            {
                trash = pipe.nextLine();
                System.out.println("You must enter a number, not: " + trash);
            }
        } while (!done);

        return retDouble;
    }

    /**
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return true for yes (Y/y), false for no (N/n)
     */
    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {
        boolean retValue = false;
        boolean done = false;
        String response = "";
        do
        {
            System.out.print("\n" + prompt + " [Y/N]: ");
            response = pipe.nextLine();
            if (response.equalsIgnoreCase("Y"))
            {
                retValue = true;
                done = true;
            }
            else if (response.equalsIgnoreCase("N"))
            {
                retValue = false;
                done = true;
            }
            else
            {
                System.out.println("You must enter Y or N, not: " + response);
            }
        } while (!done);

        return retValue;
    }

    /**
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @param regEx the regular expression the input must match
     * @return a String that matches the regEx pattern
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
                System.out.println("Invalid input: " + response + " does not match the required pattern.");
            }
        } while (!done);

        return response;
    }

    /**
     * Displays a 60 character wide header with the message centered
     * on the middle line between three stars on each end.
     * @param msg the message to center
     */
    public static void prettyHeader(String msg)
    {
        final int WIDTH = 60;
        final int EDGE = 3;
        int space = WIDTH - 2 * EDGE - msg.length();
        int leftPad = space / 2;
        int rightPad = space - leftPad;

        for (int i = 0; i < WIDTH; i++)
        {
            System.out.print("*");
        }
        System.out.println();

        for (int i = 0; i < EDGE; i++)
        {
            System.out.print("*");
        }
        for (int i = 0; i < leftPad; i++)
        {
            System.out.print(" ");
        }
        System.out.print(msg);
        for (int i = 0; i < rightPad; i++)
        {
            System.out.print(" ");
        }
        for (int i = 0; i < EDGE; i++)
        {
            System.out.print("*");
        }
        System.out.println();

        for (int i = 0; i < WIDTH; i++)
        {
            System.out.print("*");
        }
        System.out.println();
    }
}
