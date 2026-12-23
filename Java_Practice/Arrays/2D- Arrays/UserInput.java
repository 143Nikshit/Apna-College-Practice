import java.util.Scanner;

public class UserInput {

    public static boolean search(int matrix[][], int key){
        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[0].length; j++){
                if(matrix[i][j] == key){
                    System.out.println("Key found at cell of ("+i+","+j+")" );
                    return true;
                }
            }
        }
        System.out.print("Key is not Found  ");
        return false;
    }
    public static void main(String[] args) {
        Scanner r = new Scanner(System.in);
        System.out.println("Enter row size : ");
        int n = r.nextInt();
        System.out.println("Enter column size : ");
        int m = r.nextInt();
        
        
        System.out.println("Enter Matrix Data : ");
        int matrix[][] = new int[n][m];
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                matrix[i][j]= r.nextInt();
            }
        }
        // Printing Matrix
        System.out.println("Matrix is : ");
        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[0].length; j++){
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println("");
        }

        System.out.print("Enter key to Find : ");
        int key = r.nextInt();

        search(matrix, key);

    }
}
