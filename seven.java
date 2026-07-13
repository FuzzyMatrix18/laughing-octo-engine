import java.util.Scanner;

public class seven
{
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int r= scanner.nextInt();
        System.out.print("Enter the number of columns: ");
        int c = scanner.nextInt();
        int[][] matrix = new int[r][c];
        System.out.println("Enter the elements of the matrix:");
        for (int i = 0; i < r; i++) 
        {
            for (int j = 0; j < c; j++) 
            {
                System.out.print("Element at position (" + (i + 1) + "," + (j + 1) + "): ");
                matrix[i][j] = scanner.nextInt();
            }
        }
        System.out.print("Enter the element to search for: ");
        int search= scanner.nextInt();
        boolean found = searchElementInMatrix(matrix, search);
        if (found) 
        {
            System.out.println("Element " + search+ " found in the matrix.");
        } 
        else 
        {
            System.out.println("Element " + search + " not found in the matrix.");
        }
    }
    private static boolean searchElementInMatrix(int[][] matrix, int target) 
    {
        for (int i = 0; i < matrix.length; i++) 
        {
            for (int j = 0; j < matrix[i].length; j++) 
            {
                if (matrix[i][j] == target) 
                {
                    return true; 
                }
            }
        }
        return false; 
    }
}