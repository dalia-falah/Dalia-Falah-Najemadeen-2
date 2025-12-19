import java.util.*;
public class Project {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int fa=1;
    for(int i=1; i<=5; i++){

      System.out.println(i+"enter a number" );
      int Po = sc.nextInt();
      if(Po<0) {
        continue;
      }
      fa=Po*fa;
      }
    System.out.println(fa);


  }

}
