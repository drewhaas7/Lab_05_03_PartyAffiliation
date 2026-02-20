import java.util.Scanner;
public class Main {

    public static void main(String[] args)
    {
        // Declarations
        Scanner in = new Scanner(System.in);

        // Prompt user for data entry
        System.out.println("Please enter your party affiliation. R, D, I, or O (for other).");

        // Accept an input from the user
        String partyAffil = in.nextLine();

        if (partyAffil.equals("R")) {
            System.out.println("You get a Republican Elephant!");
    }
        else if (partyAffil.equals("D")) {
            System.out.println("You get a Democratic Donkey!");
        }
        else if (partyAffil.equals("I")) {
            System.out.println("You get a Independent Man!");
        }
        else {
            System.out.println("You get Other!");
        }

    }
}