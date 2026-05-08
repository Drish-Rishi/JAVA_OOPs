public class Actualrecursion {
    
    public static void main(String[] args) {
        // Recursion have the Base case.

        
       int x = Fib(5);
       System.out.println(x);

       

    }

    static void printnum(int n) {
        if (n == 0) { // Base case for stoping the recursion.
            return;
        }
        printnum(n - 1); // Recursive call.
        System.out.println(n); // finally printing the n.
    }

    static int Fib(int n){
        if(n == 0 || n == 1){   // Base case.
            return 1;        
        }

        int x = Fib(n - 1); // two recursive call 
        int y = Fib(n - 2);

        return x + y;
    }

    

}

    

