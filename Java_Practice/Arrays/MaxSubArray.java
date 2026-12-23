public class MaxSubArray {

    //Max-Sub arrays - Brute Force
    public static void subarrays(int num[]){
        int currentSum = 0;
        int maxSum = Integer.MIN_VALUE;
        for(int i=0; i<num.length; i++){
            int start = i;
            for(int j=i; j<num.length; j++){
                int end = j;
                currentSum = 0;
                for(int k=start; k<=end; k++){
                    currentSum += num[k];
                }
                System.out.println(currentSum);
                if(currentSum > maxSum){
                    maxSum = currentSum;
                }
            }
        }
        System.out.println("MaxSum in Sub Arrays: "+maxSum);
    }

    //Max-Sub arrays - Prefix Sum
    public static void subarraysPrefixSum(int num[]){
        int currentSum = 0;
        int maxSum = Integer.MIN_VALUE;
        int prefix[] = new int[num.length];
        prefix[0] = num[0];
        for(int i=1; i<num.length; i++){
            prefix[i] = prefix[i-1] + num[i];
        }
        for(int i=0; i<num.length; i++){
            int start = i;
            for(int j=i; j<num.length; j++){
                int end = j;
                currentSum = start == 0 ? prefix[end] : prefix[end] - prefix[start-1];
                if(currentSum > maxSum){
                    maxSum = currentSum;
                }
            }
        }
        System.out.println("MaxSum in Sub Arrays (Prefix Sum): "+maxSum);
    }

        //Max-Sub arrays - Kadane's algorithm
        public static void kadanes(int num[]){
            int maxsum = Integer.MIN_VALUE;
            int currsum = 0;
            for(int i=0; i<num.length; i++){
                currsum = currsum + num[i];
                if(currsum < 0){
                    currsum = 0;
                }
                maxsum = Math.max(currsum, maxsum);
            }
            System.out.println("Max Sum in an Arrays : "+maxsum);
        }

    public static void main(String[] args) {
        // int num[] = {2,4,6,8,10};
        // subarrays(num);
        // subarraysPrefixSum(num);
        int num[] = {-2,-3,4,-1,-2,1,5,-3};
        kadanes(num);
    }
}
