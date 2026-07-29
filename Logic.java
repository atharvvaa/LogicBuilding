public class Logic {

    public static int fact(int n){
        if(n==0 || n==1)
            return 1;
        return n*fact(n-1);
    }

    public static int fib(int n){
        if(n==0 || n==1 || n==2)
            return n;
        return fib(n-1) + fib(n-2);
    }

    public static void fibPatter(int x){
        int count = 1;
        for(int i=1; i<=x; i++){
            for(int j=1; j<=i; j++){
                System.out.print(fib(count++)+" ");
            }
            System.out.println();
        }
    }

    public static void bin(int n){
        if(n==0)
            return;
        System.out.print(n%2); //this will give op in reverse[written by me ]
        bin(n/2);
        //System.out.print(n%2);//while this gives binary representation
    }

    public static void trianglePattern(int n){
        for(int i=1; i<=n; i++){
            for(int j=n-i+1; j>=1; j--){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void diamondPattern(int n){
        //first half
        for(int i=1; i<=n; i++){

            //spaces
            for (int s = 1; s <= n - i; s++) {
                System.out.print("  ");
            }

            //descending
            for(int j=i; j>=1; j--){
                System.out.print(j+" ");
            }

            //ascending
            for(int k=2; k<=i; k++){
                System.out.print(k+" ");
            }

            System.out.println();
        }

        //2nd half
        for (int i = n - 1; i >= 1; i--) {

        // Spaces
        for (int s = 1; s <= n - i; s++) {
            System.out.print("  ");
        }

        // descending numbers
        for (int j = i; j >= 1; j--) {
            System.out.print(j+" ");
        }

        // ascending numbers
        for (int j = 2; j <= i; j++) {
            System.out.print(j+" ");
        }

        System.out.println();
    }
    }
    public static void main(String[] args) {
        int n=3;
        //System.out.println("Factorial of " +n +" is : "+fact(n));

        //fibPatter(n);

        //bin(4);

        //trianglePattern(3);

        diamondPattern(3);
    }
}
