import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner user = new Scanner(System.in);
        System.out.println(" welcome to my shop, what would you like today ?:");
        System.out.println("fried chicken | fries | pizza ");
        String User = user.nextLine();
        int Anger = 0;


        while(!User.equals("pizza") || !User.equals("fried chicken")|| !User.equals("fries")){

            if (User.equals("fried chicken")) {
                System.out.println(" coming right up");
            } else if (User.equals("fries")) {System.out.println(" good choice");


            }else if (User.equals("pizza")){
                System.out.println(" one pie coming up");

            } else { System.out.println(" that is not on the menu");
                System.out.println("fried chicken | fries | pizza ");
                User = user.nextLine();
                Anger++;
            }
            if (Anger > 2) {
                System.out.println("Get out of my shop!");
                break;
            }
        }


    }
}