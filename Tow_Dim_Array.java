public class Tow_Dim_Array {
    public static void main(String[] args){

        // Array's of Array

        int[][] marks = new int[3][3]; //rows,cols
        marks[0][0] = 11;
        marks[0][1] = 12;
        marks[0][2] = 13;

        marks[1][0] = 21;
        marks[1][1] = 22;
        marks[1][2] = 23;

        marks[2][0] = 31;
        marks[2][1] = 32;
        marks[2][2] = 33;

        for(int row = 0; row < marks.length; row++){
            for(int col = 0; col < marks[row].length; col++){
                System.out.print(marks[row][col]+ " ");
            }
            System.out.println();
        }       
        
       // Multi dimensional array --> each with diff lenght
        int[][] marks1 = new int [3][]; //rows = 3

        marks1[0] = new int[1];
        marks1[1] = new int[2];
        marks1[2] = new int[3];

        marks1[0][0] = 12;

        marks1[1][0] = 24;
        marks1[1][1] = 36;

        marks1[2][0] = 48;
        marks1[2][1] = 60;
        marks1[2][2] = 72;

        for(int row = 0; row < 3; row++){
            for(int col = 0; col < marks1[row].length; col++){
                System.out.print(marks1[row][col]+" ");
            }
            System.out.println();
        }
        

        /*
            [12]
            [24][36]
            [48][60][72]
         */

            // 1-D Array

            int[] rollNums ={101,102,103};
            for(int i = 0; i < rollNums.length; i++){
                System.out.println(rollNums[i]);
                
            }

            // 2-D Matrics(Array)
            
            int [][] name = {
                {12, 14, 15},
                {22, 24, 25},
                {24, 56, 67}
            };
            for(int row = 0; row < name.length; row++){
                for(int col = 0; col < name[row].length; col++){
                    System.out.print(name[row][col] + " ");
                }
                    System.out.println();
                
            }
         
    }
    
}
