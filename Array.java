public class Array {
    public static void main(String[] args){

        // Q: store a roll number
        int a = 19;

        //Q: store a person's name
        String name = "Rahul";

        //Q: store 5 roll numbers
        int rno1 = 23;
        int rno2 = 23;
        int rno3 = 23;
        
        // syntax
        // datatype[] variable_name = new datatype[size];

        // store 5 roll numbers

        int[] rollnum = new int[5];
        // or directly
        int[] rollnum1 = {23,12,45,32,15};

       // Array is collection of data type

       int[] ros; // declaration of array.ros is getting in the stack
       ros = new int[5]; // initialisation: actually here object is being created in the memory(heap)
    }
    
}
