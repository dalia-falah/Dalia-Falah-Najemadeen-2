 import java.util.Scanner;
public class DivisbleBy5 {
    public static void main(String [] args ){
        Scanner input=new Scanner(System.in) ;
        int sum =0;
        for (int i=0; i<=4; i++) {
            System.out.println("enter a number");
            int num = input.nextInt();
            sum = num + sum;
        }
        System.out.println("Sum: " + sum);

    }
}
