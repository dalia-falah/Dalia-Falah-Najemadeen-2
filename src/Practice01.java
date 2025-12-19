import java.util.Scanner;
public class Practice01 {
    public static void main(String [] args){
        Scanner sc= new Scanner(System.in);
        int sum=0;
        int m = sc.nextInt();
        for(;;){
        int n=m%10;
        sum=sum+n;
        m=m/10;
        if (m==0){
            break;
        }
        }
        System.out.println(sum);








    }

}
