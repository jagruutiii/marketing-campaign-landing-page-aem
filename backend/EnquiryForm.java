public class EnquiryForm {
    public static void main(String[] args) {
        String name = "Jagruti Shinde";
        String email = "jagruti@gmail.com";

        if (name.isEmpty()) {
            System.out.println("Name is required!");
            return;
        }

        if (!email.contains("@")) {
            System.out.println("Invalid Email!");
            return;
        }

        System.out.println("Form Submitted Successfully!");
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
    }
}
