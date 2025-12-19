import java.util.Scanner;
public class practise{
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        Login();
        System.out.println("Booting..");
        System.out.println("Login Successful! Welcome to the Course Management System.");
        StudentData();
    }

    public static void Login(){
        String[] usernames = {"admin", "prof123"};
        String[] passwords = {"admin123", "pass456"};
        int AC = 3;

        for (;;) {
            System.out.println("Enter username: ");
            String UAT = sc.nextLine();
            System.out.println("Enter password: ");
            String PAT = sc.nextLine();

            if (PAT.equals(passwords[0]) && UAT.equals(usernames[0]) || (UAT.equals(usernames[1]) && (PAT.equals(passwords[1])))) {
                break;
            }  else {
                AC--;
                System.out.println("Invalid Credentials, Attempts left: " + AC);
            }

            if (AC == 0) {
                System.exit(0);
            }

        }


    }
    public static void StudentData() {
        System.out.println("How many lectures do you want to enter? ");
        int y = sc.nextInt();
        int[] LecCount = new int[y];

        for (int i = 0; i <= LecCount.length; i++) {
            System.out.println("Enter the name for Lecture " + i);
            sc.nextLine();
            String LecName = sc.nextLine();


            System.out.println("How many students in " + LecName + "?");
            int StudentCount = sc.nextInt();
            String[] StudentTally = new String[StudentCount];
            int[] StudentAverage = new int[StudentCount];
            int SumAv = 0;

            int MAG = 0;
            int MIG = 100;
            String TRS ="";
            String LRS ="";


            for (int j = 0; j <= StudentCount; j++) {

                System.out.println("Please Enter Student " + j);
                sc.nextLine();
                StudentTally[j] = sc.nextLine();
                System.out.println("Enter grade for " + StudentTally[j]);
                StudentAverage[j] = sc.nextInt();
                SumAv += StudentAverage[j];

                if (StudentAverage[j] > MAG) {
                    MAG = StudentAverage[j];
                    TRS = StudentTally[j];
                }

                if (StudentAverage[j] < MIG) {
                    MIG = StudentAverage[j];
                    LRS = StudentTally[j];
                }

            }
            System.out.println("Lecture: " + LecName);
            System.out.println("Top Student: " + TRS + " with " + MAG);
            System.out.println("Lowest Student: " + LRS + " with " + MIG);
            System.out.println("Average Grade: " + (SumAv / StudentCount));


        }




    }


}
