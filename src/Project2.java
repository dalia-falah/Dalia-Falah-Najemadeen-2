
import java.util.Scanner;
public class Project2 {
        public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
       int sum = 0;
      for (int i=0; i<4; i++) {
          System.out.println(i + ", Enter a Number");
          int num = sc.nextInt();

          if (num<0) {
              continue;
          }


          sum = num + sum;
      }

      System.out.println("YOur result: "+sum);



    }


}
