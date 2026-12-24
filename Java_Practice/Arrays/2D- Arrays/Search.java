//Search in sorted matrix

public class Search {

    public static boolean staircasesearch(int matrix[][], int key){

        //! =================== CASE 1 (0,m-1)===========================
        // int row=0, col=matrix[0].length-1;
        // while(row <matrix.length && col >= 0){
        //     if(matrix[row][col] == key){
        //         System.out.println("Key is found at ( "+row+" , "+col+")");
        //         return true;
        //     }else if(key < matrix[row][col]){
        //         col--;
        //     }else {
        //         row++;
        //     }
        // }

        //! =================== CASE 2 (n-1, 0)===========================
        int row=matrix.length-1, col=0;
         while(col <matrix.length && row >= 0){
            if(matrix[row][col] == key){
                System.out.println("Key is found at ( "+row+" , "+col+")");
                return true;
            }else if(key < matrix[row][col]){
                row--;
            }else {
                col++;
            }
        }


        System.out.println("Key is Not Found");
        return false;
    }
    public static void main(String[] args) {
        int matrix[][] = {{10,20,30,40},
                          {15,25,35,45},
                          {27,29,37,48},
                          {32,33,39,50}};

        int key=33;
        staircasesearch(matrix, key);
    }
}
