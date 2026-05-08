public class overloading {
    public static void main(String[] args){

        // Fuction overloading

        int x = sum(2,3);
        System.out.println(x);

        int y = sum(5,6);
        System.out.println(y);

        int z = sum(5,6,8); // 19
        System.out.println(z);

        greet("Rishi",21); // First greet is called
        greet(21,"Shreya"); // Second greet is call

        fun();
    }
    
    static int sum(int b,int c){
        return (b + c);
    }

    static int sum(int x, int y, int z){ // Different no.of parameters
        return (x + y + z);
    }

    static int sum(double a, double b){ // Different types of parameters
        return (int)(a + b);
    }

    static void greet(String name, int age){
        System.out.println("Hi " + name + ". Your age is " + age);
    }

    static void greet(int age , String name){ // ordering of parameters
        System.out.println("Hi "+ name + ". Your age is " + age);
    }

    static void fun(){
        System.out.println("Hello");
    }

    static int fun2(){
        System.out.println("Hello");
        return 5;
    }
}
