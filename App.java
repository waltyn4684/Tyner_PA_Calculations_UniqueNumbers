/*******************************************************************
* Name: Wallace Tyner
* Date: 20MAR2026
* Assignment SDC230 Performance Assessment – Calculations & Unique Numbers
*
* This program collects 10 integers, stores them in an array,
* identifies unique values using an ArrayList, and calculates
* count, sum, and average for both collections.
*******************************************************************/
import java.util.ArrayList;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        System.out.println("Wallace Tyner - Week 3 PA Calculations & Unique Numbers");
        System.out.println();

        Scanner input = new Scanner(System.in);

        int[] numbers = new int[10];
        ArrayList<Integer> uniqueNumbers = new ArrayList<>();

        // Get 10 integers
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Please enter an integer value: ");
            numbers[i] = input.nextInt();

            // Add only unique values
            if (!uniqueNumbers.contains(numbers[i])) {
                uniqueNumbers.add(numbers[i]);
            }
        }

        // ARRAY calculations
        int sumArray = sum(numbers);
        int avgArray = sumArray / numbers.length;

        System.out.println();
        System.out.println("The count of integers entered is: " + numbers.length);
        System.out.println("The sum of integers entered is: " + sumArray);
        System.out.println("The average of integers entered is: " + avgArray);

        // ARRAYLIST calculations
        int sumList = sum(uniqueNumbers);
        int avgList = sumList / uniqueNumbers.size();

        System.out.println();
        System.out.println("The count of unique integers entered is: " + uniqueNumbers.size());
        System.out.println("The sum of unique integers entered is: " + sumList);
        System.out.println("The average of unique integers entered is: " + avgList);
    }

    // Sum for array
    public static int sum(int[] arr) {
        int total = 0;
        for (int num : arr) {
            total += num;
        }
        return total;
    }

    // Sum for ArrayList
    public static int sum(ArrayList<Integer> list) {
        int total = 0;
        for (int num : list) {
            total += num;
        }
        return total;
    }
}