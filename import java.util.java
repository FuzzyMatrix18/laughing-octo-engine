import java.util.Scanner;

public class Employee
{
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of employees: ");
        int numEmployees = scanner.nextInt();
        System.out.print("Enter the number of days: ");
        int numDays = scanner.nextInt();

        int[][] weeklyHoursArray = new int[numEmployees][numDays];
        for (int i = 0; i < numEmployees; i++) {
            System.out.print("Enter work hours for Employee " + (i + 1) + ": ");
            for (int j = 0; j < numDays; j++) {
                weeklyHoursArray[i][j] = scanner.nextInt();
            }
        }

        displayEmployeeHours(weeklyHoursArray);
    }

    public static void displayEmployeeHours(int[][] workHours) 
    {
        int[] totalHours = new int[workHours.length];
        for (int i = 0; i < workHours.length; i++) {
            totalHours[i] = Arrays.stream(workHours[i]).sum();
        }
        Integer[] employeeIndices = new Integer[workHours.length];
        for (int i = 0; i < workHours.length; i++) {
            employeeIndices[i] = i;
        }
        System.out.println("Employee\tTotal Hours");
        System.out.println("------------------------");
        for (int index : employeeIndices) {
            System.out.println("Employee " + (index + 1) + "\t" + totalHours[index] + " hours");
        }
    }
}