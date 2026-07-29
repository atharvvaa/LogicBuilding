import java.util.Arrays;

public class LogicTest2 {


    //printed the unique data did not use other array as it was not mentioned
    public static void printUnique(int[] arr){
        Arrays.sort(arr);
        int n = arr.length;
        int previous = Integer.MAX_VALUE;

        for(int i=0; i<n; i++){
            if(arr[i] != previous){
                System.out.print(arr[i]+" ");
                previous = arr[i];
            }
        }
    }

    //Max subarray sum of size k
    public static int subarraySum(int[] a, int k){
        int n = a.length;
        int max_sum = Integer.MIN_VALUE;
        int curr_sum = 0;
        if(n<k){
            System.out.println(k+" sized subarray does not exist in " +n +"sized array!!!! ");
            return -1;
        }

        for(int i=0; i<k; i++)
            curr_sum +=a[i];

        max_sum = curr_sum;

        for(int i=k; i<n; i++){
            curr_sum +=a[i] - a[i-k];
            max_sum = Math.max(max_sum, curr_sum);
        }
        return max_sum;
    }

    //to check target subarray sum
    public static int[] targetSum(int[] a, int target){
        int n = a.length;
        int left=0, right=0;
        int curr_sum = 0;

        while (right < n) {
            curr_sum +=a[right];
            while (curr_sum>target && left <= right) {
                curr_sum -=a[left++];
            }

            if(curr_sum == target)
                return new int[] {left+1, right+1};
            right++;
        }
        return new int[]{-1};
    }
    
    public static void main(String[] args) {
        int[] a ={1,1,2,2,2,5};
        System.out.println("Unique elements in the array are :");
        printUnique(a);
        int k=3;
        System.out.println();
        System.out.println("Max Sum of subarray of size " +k +" is "+subarraySum(a, k));
        System.out.println("Range is "+Arrays.toString(targetSum(a, k)));
    }
}
