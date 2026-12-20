import java.util.Scanner;

class LinearSearch{

    public static int search(int num1[], int key){

        for(int i=0; i<num1.length; i++){
            if(num1[i]==key){
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {

        Scanner r = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = r.nextInt();

        int num1[] = new int[n];

        //Taking Array Elements
        System.out.println("Enter " + n + " elements: ");
        for(int i=0; i<n; i++){
            num1[i] = r.nextInt();
        }

        //Printing Array Elements
        System.out.println("Array elements are: ");
        for(int i=0; i<n; i++){
            System.out.print(num1[i] + " ");
        }

        //Taking Key to Search
        System.out.print("\n Enter the key to search: ");
        int key = r.nextInt();

        int index = search(num1, key);
        if(index == -1){
            System.out.print("NOT FOUND");
        }else{
            System.out.print("Key is at index : "+index);
        }

    }
}