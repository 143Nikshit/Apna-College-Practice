class Subarrays{

    public static void printSubarrays(int num[]){
        int totalSubarrays = 0;
        for(int i=0; i<num.length; i++){
            int start = i;
            for(int j=i; j<num.length; j++){
                int end =j;
                for(int k=start; k<=end; k++){
                    System.out.print(num[k] + " ");
                }
                totalSubarrays++;
                System.out.println();
            }
            System.out.println();
        }
        System.out.println("Total subarrays: " + totalSubarrays);
    }
    public static void main(String args[]){
        int num[] = {2,4,6,8,10};
        printSubarrays(num);
    }
}