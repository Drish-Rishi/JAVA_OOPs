public class scopevariable {

    static String name = "Rishav"; // global scope

    public static void main(String[] args){

        // Scope of a variable

        int x = 4;  // local scope
        int y = 5;

        System.out.println(x +","+y);
        System.out.println(name);

        fun1();

        if(x == 4){
            int j = 7;
            System.out.println(j);
        }

        int j = 7;
    }

    static void fun1(){
        int x = 4; // local scope
        int y = 5;
    
        System.out.println(x+","+y);
        System.out.println(name);
    }
    
}
