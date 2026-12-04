import java.util.HashSet;

class Main {
    public static void main(String args[]) {

        HashSet<String> emails = new HashSet<>();

        emails.add("arun@gmail.com");
        emails.add("kumar@gmail.com");
        emails.add("ravi@gmail.com");
        emails.add("sanjay@gmail.com");
        emails.add("ram@gmail.com");

        emails.add("arun@gmail.com");

        System.out.println("Registered Emails:");

        for(String email : emails) {
            System.out.println(email);
        }

        System.out.println("Total Emails: " + emails.size());
    }
}