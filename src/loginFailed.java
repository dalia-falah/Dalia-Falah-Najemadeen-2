import java.util.Scanner;
public class loginFailed {
    public static void main(String []args){
        Scanner input = new Scanner(System.in);


     //search by index
        //1- declare and initialize array of int
        int[] numbers= {25, 10,35,15};


        //2- declare a variable of type int
        System.out.println("please enter a valid index value between 0 to "+(numbers.length-1));
        int index = input.nextInt();

        searchByIndex(numbers, index);
    } // end of main


    public static void searchByIndex(int[]nums,int position){
        // in here, I need to validate the position value
        //range should be string from 0 up to and including length-1

        if(position >=0 && position <=(nums.length-1));
            // range is valid access the value at that position

    }

    }



