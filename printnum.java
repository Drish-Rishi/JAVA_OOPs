public class printnum {
    public static void main(String[] args){

        printnum1(10);
    

    }
    static void printnum1(int n){
        if(n == 0){     // Base case
            return;
        }
        System.out.println(n);
        printnum1(n-1);         // Recursive Calling
    }
}
