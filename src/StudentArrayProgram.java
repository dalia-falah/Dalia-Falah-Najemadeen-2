// Name: Dalia Falah Najemadeen
// IDs: 01-24-00673
// Major: CS

import java.util.Scanner ;

public class StudentArrayProgram {

    // global stuff
    static Scanner inPut   = new Scanner(System.in) ;
    static String [] students ;
    static int count = 0 ;

    public static void main(String[] args) {

        System.out.print("Enter total array size : ");
        int totalSize = inPut.nextInt( ) ;
        inPut.nextLine( ) ;

        students = new String[ totalSize ] ;

        int userMenuChoice ;

        do {
            // menu
            System.out.println("\n--- Studnet Array Menu ---");
            System.out.println("1) Add new student");
            System.out.println("2) Show all students");
            System.out.println("3) Search for student");
            System.out.println("4) Update student name");
            System.out.println("5) Show total number of students");
            System.out.println("6) Exit program");
            System.out.print("Enter your choice : ");

            userMenuChoice = inPut.nextInt() ;
            inPut.nextLine( ) ;

            if ( userMenuChoice == 1 ) {
                InsertNewStudent() ;
            }
            else if( userMenuChoice == 2 ){
                ShowStudentTable() ;
            }
            else if (userMenuChoice == 3){
                SearchForStudent();
            }
            else if ( userMenuChoice == 4 ){
                UpdateStudentInfo();
            }
            else if ( userMenuChoice == 5 ){
                ShowCount();
            }
            else if (userMenuChoice == 6){
                System.out.println("Exiting... bye bye :)");
                break ;
            } else {
                System.out.println("Invalid choise, pls try agin :(");
            }

        } while ( userMenuChoice != 6 ) ;
    }

    public static void InsertNewStudent() {

        if ( count == students.length ) {
            System.out.println("Array is full. Cant insert anymore :(");
            return ;
        }

        System.out.print("Enter studnt name : ");
        String Name = inPut.nextLine();

        System.out.print("Insert at beginning or position? (b / p): ");
        String optStr = inPut.nextLine();
        char option = 'x';
        if (optStr.length() > 0) {
            option = optStr.toLowerCase().charAt(0);
        }

        if ( option == 'b' ) {

            // shift every thing to right
            for ( int i = count ; i > 0 ; i-- ) {
                students[i] = students[ i - 1 ] ;
            }
            students[0] = Name ;

        } else if ( option == 'p' ) {

            System.out.print("Enter position (0 to " + count + ") : ");
            int POS = inPut.nextInt() ;
            inPut.nextLine();

            if ( POS < 0 || POS > count ){
                System.out.println("Invalide position!!");
                return ;
            }

            for ( int i = count ; i > POS ; i-- ) {
                students[i] = students[i - 1] ;
            }

            students[POS] = Name ;

        } else {
            System.out.println("Invalid option, only b or p are ok.") ;
            return ;
        }

        count++ ;
        System.out.println("Student addded succesfully :)");
    }

    public static void ShowCount( ) {

        int TOTAL_STUDENTS = count ;

        System.out.println("Total students now : " + TOTAL_STUDENTS);

        if ( TOTAL_STUDENTS > 0 ) {
            System.out.println("Names inside list :");
            for ( int i = 0 ; i < TOTAL_STUDENTS ; i++ ) {
                System.out.println(" - " + students[i]);
            }
        }
    }

    public static void SearchForStudent() {

        if ( count == 0 ) {
            System.out.println("List is empty, pls add somthing first.");
            return ;
        }

        System.out.print("Enter name to serch : ");
        String searchName = inPut.nextLine();

        System.out.print("Use linear or binary search? (l / b): ");
        String s = inPut.nextLine();
        char type = (s.length() > 0) ? s.toLowerCase().charAt(0) : 'l';

        if ( type == 'l' ) {
            SearchAsLinear( searchName );
        } else if ( type == 'b' ) {
            SearchAsBinary( searchName );
        } else {
            System.out.println("Wrong search type, i will not search :/ ");
        }
    }

    public static void SearchAsLinear(String name){

        boolean FOUND = false;

        for (int i = 0 ; i < count; i++ ) {

            // case insensitive, so if we enter capital or small letters it doesnt change result in condition
            if ( students[i].equalsIgnoreCase(name) ) {
                System.out.println("Found at position (index) : " + i );
                FOUND = true;
                break;
            }
        }

        if (!FOUND){
            System.out.println("Not found in list.");
        }
    }

    public static void ShowStudentTable() {

        if ( count == 0 ){
            System.out.println("No sntudents in list yet.");
            return ;
        }

        System.out.println("\nList of Students (1-based):");
        for (int i = 0 ; i < count ; i++ ) {
            System.out.println( (i + 1) + ") " + students[i] );
        }
    }

    public static void SearchAsBinary( String name ) {

        // This is bubble sort i searched for it on online sources
        // because for binmary search it should be sorted but i had no idea about
        // sorting algorithms :( therefore i used online tools to make a solution
        for ( int i = 0 ; i < count - 1 ; i++ ) {
            for ( int j = 0 ; j < count - 1 - i ; j++ ) {

                if ( students[j] != null && students[j + 1] != null ) {

                    if ( students[j].compareToIgnoreCase( students[j + 1] ) > 0 ) {

                        String temp = students[j] ;
                        students[j] = students[j + 1] ;
                        students[j + 1] = temp ;
                    }
                }
            }
        }

        int left = 0 ;
        int right = count - 1 ;
        boolean found = false ;

        while ( left <= right ) {

            int mid = ( left + right ) / 2 ;

            if ( students[mid] == null ) {
                break ;
            }

            int result = students[mid].compareToIgnoreCase( name );

            if ( result == 0 ) {
                System.out.println("Founded at index : " + mid );
                found = true ;
                break ;
            }
            else if ( result < 0 ) {
                left = mid + 1 ;
            }
            else {
                right = mid - 1 ;
            }
        }

        if ( !found ) {
            System.out.println("Not found with binary search eather.");
        }
    }

    public static void UpdateStudentInfo() {

        if ( count == 0 ) {
            System.out.println("No sntudents in list to update :<");
            return ;
        }

        System.out.print("Enter student name to updat : ");
        String oldName = inPut.nextLine();
        boolean changed = false ;

        for ( int i = 0 ; i < count ; i++ ) {

            if ( students[i].equalsIgnoreCase( oldName ) ) {

                System.out.print("Enter NEW name : ");
                String newName = inPut.nextLine();

                students[i] = newName ;

                System.out.println("Student name updatd sucessfully!!");
                changed = true ;
                break ;
            }
        }

        if ( !changed ) {
            System.out.println("Student not found, nothing changed.");
        }
    }

}



/*
Reflection:

1. Challenges I faced:
 Moving students around in the array when adding at a specific position was tricky.
 Making the program work even if users type capital letters like 'B' or 'P' took some thinking.
 Checking array limits so the program doesn’t crash was a little challenging.

2. Which search is better:
 Linear search is easier and works best here because the student list may not be sorted.
 Binary search is faster but only works if the array is sorted, so it’s not always practical in this program.
*/