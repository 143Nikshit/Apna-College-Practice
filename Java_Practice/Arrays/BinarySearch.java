import java.util.Scanner;

public class BinarySearch {

    public static int search(int num[], int key){
        int start=0, end=num.length-1;

        while(start<=end){
            int mid = (start+end)/2;
            if(num[mid]==key){
                return mid;
            }
            if(num[mid]<key){ // key is in right half
                start = mid+1;
            }else { // key is in left half
                end = mid-1;
            }
        }
        return -1;
    }
    public static void main(String[] args){

        // int num[] = {1,2,3,4,5,6,7,8,9};
        // int key=7;
        // int index = search(num, key);
        // System.out.println("Index of " + key + " is: " + index);

        Scanner r = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = r.nextInt();

        int num[] = new int[n];
        System.out.print("Enter " + n + " elements: ");
        for(int i=0; i<n; i++){
            num[i]= r.nextInt();
        }

        System.out.print("Enter the key to search: ");
        int key = r.nextInt();
        
        int index = search(num, key);
        
        if(index == -1){
            System.out.println("Key not found");
        }else {
            System.out.println("Index of " + key + " is: " + index);
        }
    }    
}
