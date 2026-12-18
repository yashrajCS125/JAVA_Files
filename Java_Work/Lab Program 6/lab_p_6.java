import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Name: Chinmay Ramachandra Hegde");
        System.out.println("USN: 1BM25CS102");

        System.out.print("Enter student email: ");
        String email = sc.nextLine();

        
        System.out.println("Length: " + email.length());

        String trimmed = email.trim();
        int pos = trimmed.indexOf('@');

        if (pos <= 0 || pos == trimmed.length() - 1) {
            System.out.println("Invalid email address");
            sc.close();
            return;
        }

     
        String username = trimmed.substring(0, pos);
        System.out.println("Username: " + username);

        
        String domain = trimmed.substring(pos + 1);
        System.out.println("Domain: " + domain);

        if (domain.equalsIgnoreCase("bmsce.ac.in"))
            System.out.println("Valid institution email");
        else
            System.out.println("Invalid institution email");

        
        String lower = trimmed.toLowerCase();
        System.out.println("Lowercase: " + lower);

       
        System.out.print("Enter prefix: ");
        String prefix = sc.nextLine();

        if (lower.startsWith(prefix.toLowerCase()))
            System.out.println("Email starts with given prefix");
        else
            System.out.println("Email does not start with given prefix");

        
        System.out.println("Ends with bmsce.ac.in: " +
                           lower.endsWith("bmsce.ac.in"));

        
        String updated = lower.replace("bmsce.ac.in",
                                       "cse.bmsce.ac.in");
        System.out.println("Updated email: " + updated);

        
        System.out.print("Enter sequence to search: ");
        String sequence = sc.nextLine();

        System.out.println("Contains given sequence: " +
                           lower.contains(sequence.toLowerCase()));

        
        System.out.println("Trimmed email: " + trimmed);

        
        System.out.print("Enter second email: ");
        String email2 = sc.nextLine();

        if (trimmed.equalsIgnoreCase(email2.trim()))
            System.out.println("Both email addresses are identical");
        else
            System.out.println("Email addresses are different");

        sc.close();
    }
}