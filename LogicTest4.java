import java.util.Arrays;

public class LogicTest4 {

    public static int[] getUniqueArray(int[] arr){

        int n = arr.length;
        int[] temp = new int[n];
        int uniquecount=0;
        for(int i=0; i<n; i++){
            boolean isDuplicate = false;
            for(int j=0; j<uniquecount; j++){
                if(arr[i] == temp[j]){
                    isDuplicate = true;
                    break;
                }
            }
            if(!isDuplicate){
                temp[uniquecount++] = arr[i];
            }
        }

        return Arrays.copyOf(temp, uniquecount);
    }

    public static void rearrange(int[] arr){
        int n=arr.length;
        int[] temp = new int[n];
        int small =0, large = n-1;
        boolean flag = true;

        for(int i=0; i<n; i++){
            if(flag){
                temp[i] = arr[large--];
            }
            else{
                temp[i] = arr[small++];
            }
            flag = !flag;
        }
        for(int i=0; i<n; i++){
            arr[i] = temp[i];
        }

    }

    public static void main(String[] args)
    {

        int[] arr1 = {3, 5, 3, 7, 9, 7, 3, 1}; 
        int[] uniqueArr = getUniqueArray(arr1);

        System.out.println("Unique Elements in an array are : "+Arrays.toString(uniqueArr));

        int[] arr = { 1, 2, 3, 4, 5, 6 };

        System.out.println("Original Array");
        System.out.print(Arrays.toString(arr));

        rearrange(arr);

        System.out.println("\nModified Array");
        System.out.print(Arrays.toString(arr));
    }
}



