import java.util.*;

public class ArraysMethods {
     void main(){
        // Primitive array
        int[] aryOne = {10,20,3,45,78};
        int len = aryOne.length;
        aryOne[4] = 11;
        System.out.println("aryOne length is: "+len);
        System.out.println("aryOne is: "+aryOne[0]);

        for (int i: aryOne){
            System.out.println(i);
        }

        // Non-primitive array (String objects)
        System.out.println("--------------------------------------------------aryTwo----------------------------------");
        String[] aryTwo = {"Parth", "Kumar", "Patel"};
        int lenTwo = aryTwo.length;
        System.out.println("aryTwo length is: "+lenTwo);
        System.out.println("aryTwo is: "+aryTwo[0]);

        for (String i : aryTwo) {
            System.out.println(i);
        }


        System.out.println("--------------------------------------------------aryThree----------------------------------");
        String[] aryThree = new String[5];
        aryThree[0] = "H0";
        aryThree[1] = "H1";
        aryThree[2] = "H2";
        aryThree[3] = "H3";
        aryThree[4] = "H4";

        for (String i: aryThree){
            System.out.println(i);
        }

        System.out.println("--------------------------------------------------aryFour-----------------------------");
//         int aryFour[] = new int[5];
         int[] aryFour = new int[5];
        aryFour[0] = 0;
        aryFour[1] = 1;
        aryFour[2] = 2;
        aryFour[3] = 3;
        aryFour[4] = 4;

        for (int i: aryFour){
            System.out.println(i);
        }


        System.out.println("--------------------------------------------------aryFive-----------------------------");
//         String aryFive[] = new String[7];
         String[] aryFive = new String[7];
        aryFive[0] = "0";
        aryFive[1] = "1";
        aryFive[2] = "2";
        aryFive[3] = "3";
        aryFive[4] = "4";

        for (String i: aryFive){
            System.out.println(i);
        }


        System.out.println("--------------------------------------------------arySix----------------------------------");
        String[] arySix;
        arySix = new String[7];
        arySix[0] = "00";
        arySix[1] = "100";
        arySix[2] = "200";
        arySix[3] = "03";
        arySix[4] = "04";

        for (String i: arySix){
            System.out.println(i);
        }



        System.out.println("--------------------------------------------------arySeven----------------------------------");

        ArrayOfObject s1 = new ArrayOfObject(1, "Parth");
        ArrayOfObject s2 = new ArrayOfObject(2, "Kumar");
        System.out.println(s1);
        System.out.println(s2);


//        ----------------------------       Array of Object         ----------------------------------------
        ArrayOfObject[] arySeven = new ArrayOfObject[3];  //7
        arySeven[0] = new ArrayOfObject(1,"parth");
        arySeven[1] = new ArrayOfObject(2,"kumar");
        arySeven[2] = new ArrayOfObject(4,"patel");

        for (int i = 0; i < arySeven.length; i++)
            System.out.println("Element at " + i + " : { "
                    + arySeven[i].rollNum + " "
                    + arySeven[i].name+" }");

        //        ----------------------------      Multi-Dimensional Array     ----------------------------------------
        // Declaring a 2D array, Initializing row and column sizes
//        int[][] aryEight = new int[1][3];  // 1 row 3 column
    //    int[][] aryEight = new int[2][3];  // 2 row 3 column
    //    int[][] aryEight = new int[3][3];  // 3 row 3 column
//        aryEight[0][0] = 1;
//        aryEight[0][1] = 2;
//        aryEight[0][2] = 3;
//
//        System.out.println("arr[0][0] = " + aryEight[0][0]);
//        System.out.println("arr[0][1] = " + aryEight[0][1]);
//        System.out.println("arr[0][2] = " + aryEight[0][2]);


//    int[][] myNumbers = { {1, 4, 2} }; // 1 row 3 column
//    int[][] myNumbers = { {1, 4, 2}, {3, 6, 8} }; // 2 row 3 column
//    int[][] myNumbers = { {1, 4, 2}, {3, 6, 8}, {5,7,9} }; // 3 row 3 column
//    System.out.println(myNumbers[1][2]);


         // Declaring a 3D array, Initializing row and column sizes
//    int[][][] myNumbers = { { {1, 4}, {3, 4, 5} } }; //1 block, 2 rows, variable columns (2 and 3)
//    int[][][] myNumbers = { { {1, 4}, {3, 4, 5} }, { {6, 7, 8}, {8, 5, 9} } }; // 2 blocks, 2 rows each, variable columns



//--------------------------------------------    2D - array  user input   ------------------------------------------

         Scanner sc = new Scanner(System.in);

//         System.out.print("Please Enter a num of rows (greater than zero): ");
//         int rows = sc.nextInt();
//         System.out.print("Please Enter a num of columns (greater than zero): ");
//         int columns = sc.nextInt();
//
//         int[][] aryNine = new int[rows][columns];
//
//         for (int i = 0; i < rows; i++) {
//             for (int j = 0; j < columns; j++) {
//                 aryNine[i][j] = sc.nextInt();
//             }
//         }
//
//         System.out.println("Elements of array are: ");
//         for (int i = 0; i < rows; i++) {
//             for (int j = 0; j < columns; j++) {
//                 System.out.print(aryNine[i][j]+ " ");
//             }
//
//             System.out.println();
//         }



//--------------------------------------------    3D - array  user input   ------------------------------------------

//         System.out.print("Please Enter a num of blocks (greater than zero): ");
//         int blocks = sc.nextInt();
//         System.out.print("Please Enter a num of rows (greater than zero): ");
//         int rows = sc.nextInt();
//         System.out.print("Please Enter a num of columns (greater than zero): ");
//         int columns = sc.nextInt();
//
//         int[][][] aryTen = new int[blocks][rows][columns];
//
//         for (int i = 0; i < blocks; i++) {
//             for (int j = 0; j < rows; j++) {
//                 for (int k = 0; k < columns; k++) {
//                     System.out.print("Please Enter Element: ");
//                     aryTen[i][j][k] = sc.nextInt();
//                 }
//             }
//         }
//
//         System.out.println("Elements of array are: ");
//         for (int i = 0; i < blocks; i++) {
//             System.out.println("block: "+i);
//             for (int j = 0; j < rows; j++) {
//                 for (int k = 0; k < columns; k++) {
//                     System.out.print(aryTen[i][j][k] + " ");
//                 }
//                 System.out.println();
//             }
//             System.out.println();
//         }



    //  -------------------------------------- Array class  -------------------------------------------------

         // Please check the all array method

         int aryEleven[] = {10,20,3,33,35};
         System.out.println("Array List is: "+ Arrays.asList(aryEleven));

         Arrays.sort(aryEleven);
         int key = 5;
         System.out.println( key + " found at index = " + Arrays.binarySearch(aryEleven, key));

         int aryTwelve[] = {10,20,3,33,35};
         int aryThirteen[] = {10,20,3,33,35};
         System.out.println("Integer Arrays on comparison: " + Arrays.compare(aryTwelve, aryThirteen));
         System.out.println("Integer Arrays on equals: " + Arrays.equals(aryTwelve, aryThirteen));


         /* popular array method
         * asList
         * binarySearch
         * equals
         * sort
         * copyOf
         * fill
         * toString
         * */

         /*👉 Arrays are often replaced with:
            ArrayList
            Streams
            Collections API
         * */



         /* What is difference between noraml ary declaration and declare with final ??
         | Concept         | Normal Array | Final Array |
         | --------------- | ------------ | ----------- |
         | Change elements | ✅ Yes        | ✅ Yes      |
         | Reassign array  | ✅ Yes        | ❌ No       |
         */

         sc.close();
     }
}

class ArrayOfObject {
    int rollNum;
    String name;

    ArrayOfObject(int rollNum, String name){
        this.rollNum = rollNum;
        this.name = name;
    }
}
