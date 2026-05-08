public class functions {

 
    public static void main(String[] args) {

      //  functions in java
      greet(); //Hello

      sayHello("Madhav"); // Hello Madhav

      System.out.println(getnumber()); // 10

      System.out.println(multi(getnumber(), getnumber())); // 100

      System.out.println(2 * getnumber()); // 20

      System.out.println(multi(2,4)); // 8

     int x = getnumber(); // Lost, it's return but we don't use the return value.
        System.out.println(x); // 10

        return; // Optional because fucntion type void hai.
    }
    // NO IP,NO OP

    static void greet(){
        System.out.println("Hello");
        return; // optional
    }

    // IP BUT NO OUTPUT

    static void sayHello(String name){ // Number of parameters can be anything 
        System.out.println("Hello "+name);
        return; // optional
    }
    
    // NO IP BUT OP

    static int getnumber() {
        return 10;
    }

    // IP , OP

    static int multi(int x, int y){
        int result = x * y;
        return result;
    }

    }

