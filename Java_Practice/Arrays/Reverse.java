public class Reverse {

    public static void rev(int num[]){
        int first=0;int last=num.length-1;
        while(first<last){

            //swap
            int temp = num[first];
            num[first] = num[last];
            num[last] = temp;
            first++;    
            last--;
        }
    }
    public static void main(String[] args) {
        int num[] = {1,2,3,4,5,6};
        System.out.print("Original Array is: ");
        for(int i=0; i<num.length; i++){
            System.out.print(num[i] + " ");
        }
        rev(num);
        System.out.print("\nReversed Array is: ");
        //Printing Array Elements
        for(int i=0; i<num.length; i++){
            System.out.print(num[i] + " ");
        }
    }
}
