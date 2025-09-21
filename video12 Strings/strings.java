import java.util.Scanner;

class strings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name : ");
        String name = sc.nextLine();

        System.out.println("Enter your surname : ");
        String surname = sc.nextLine();

        String fullname = name + " " + surname;
        System.out.println("Your full name is " + fullname);

        // length of string
        System.out.println("The length of the string is " + fullname.length());

        // iterating through a string (charAt)
        for (int i = 0; i < fullname.length(); i++) {
            System.out.println(fullname.charAt(i));
        }

        // Comparing the Unicode value not the length.
        if (name.compareTo(surname) == 0) {
            System.out.println("Name and surname are same");
        } else if (name.compareTo(surname) > 0) {
            System.out.println("Name is bigger than surname.");
        } else {
            System.out.println("Surname is bigger than name.");
        }
    }
}