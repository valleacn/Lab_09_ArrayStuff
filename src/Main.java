import java.util.Random;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        Random rnd = new Random();

        // Task 1: declare the array
        int[] dataPoints = new int[100];

        // Task 2: fill with random values 1-100
        for (int i = 0; i < dataPoints.length; i++)
        {
            dataPoints[i] = rnd.nextInt(100) + 1;
        }

        // Task 3: display values separated by " | "
        System.out.println("The dataPoints array contains:");
        for (int i = 0; i < dataPoints.length; i++)
        {
            System.out.print(dataPoints[i]);
            if (i < dataPoints.length - 1)
            {
                System.out.print(" | ");
            }
        }
        System.out.println();

        // Task 4: sum and average
        int sum = 0;
        for (int i = 0; i < dataPoints.length; i++)
        {
            sum += dataPoints[i];
        }
        double average = (double) sum / dataPoints.length;
        System.out.println("\nThe sum of the random array dataPoints is: " + sum);
        System.out.println("The average of the random array dataPoints is: " + average);

        // Task 5: get a value from the user
        int userValue = SafeInput.getRangedInt(in, "\nEnter a value to search for", 1, 100);

        // Task 6: count occurrences
        int count = 0;
        for (int i = 0; i < dataPoints.length; i++)
        {
            if (dataPoints[i] == userValue)
            {
                count++;
            }
        }
        System.out.println("The value " + userValue + " was found " + count + " time(s) in the array.");

        // Task 7: first position (short circuit)
        userValue = SafeInput.getRangedInt(in, "\nEnter another value to search for", 1, 100);
        boolean found = false;
        int position = -1;
        for (int i = 0; i < dataPoints.length; i++)
        {
            if (dataPoints[i] == userValue)
            {
                found = true;
                position = i;
                break;
            }
        }
        if (found)
        {
            System.out.println("The value " + userValue + " was found at array index " + position);
        }
        else
        {
            System.out.println("The value " + userValue + " was not found in the array.");
        }

        // Task 8: min and max
        int min = dataPoints[0];
        int max = dataPoints[0];
        for (int i = 1; i < dataPoints.length; i++)
        {
            if (dataPoints[i] < min)
            {
                min = dataPoints[i];
            }
            if (dataPoints[i] > max)
            {
                max = dataPoints[i];
            }
        }
        System.out.println("\nThe minimum value in dataPoints is: " + min);
        System.out.println("The maximum value in dataPoints is: " + max);

        // Task 9: call getAverage
        System.out.println("\nAverage of dataPoints is: " + getAverage(dataPoints));
    }

    public static double getAverage(int values[])
    {
        int total = 0;
        for (int i = 0; i < values.length; i++)
        {
            total += values[i];
        }
        return (double) total / values.length;
    }
}