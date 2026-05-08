public class recursion {
    public static void main(String[] args){

        greet();
        int x = divede(8, 2);
        int y = fun();
        fun1("Rishi");

        System.out.println(x + " , " + y);


    }
        static void greet(){

        for(int i = 0; i < 8; i++){
            System.out.println("Hello world");
        }   
        }

        static int divede(int x , int y){
            int result = x / y;
            return result;
        }

        static int fun(){
            return 10;
        }

        static void fun1(String name){
            System.out.println("Hello " + name);

        }
    
}
