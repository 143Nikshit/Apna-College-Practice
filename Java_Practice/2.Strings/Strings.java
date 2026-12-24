import java.util.Scanner;

class Strings{
    public static void main(String[] args) {
        char arr[] = {'a','b','c','d'};
        String str = "abcd";
        String str2 = new String("xyz@123");

        //Strings are IMMUTABLE

        Scanner sc = new Scanner(System.in);
        String name;
        name = sc.nextLine();
        System.out.println(name);

        String fullName = "Tony Stark";
        System.out.println(fullName.length());

        //Concatenation
        String firstName = "KING";
        String LastName = "Joshi";
        String FullName = firstName + " "+LastName;
        System.out.println(FullName);

    }
}