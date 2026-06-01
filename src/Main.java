import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserService user = new UserService();
        UsageService usage = new UsageService();
        BillingService bill = new BillingService();
        ComplaintService comp = new ComplaintService();
        LeakageService leak = new LeakageService();
        while (true) {
            System.out.println("\n==== Smart Water System ====");
            System.out.println("1. Add User");
            System.out.println("2. Add Usage");
            System.out.println("3. Generate Bill");
            System.out.println("4. Add Complaint");
            System.out.println("5. View Leakage");
            System.out.println("6. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    user.addUser();
                    break;

                case 2:
                    usage.addUsage();
                    break;

                case 3:
                    bill.generateBill();
                    break;

                case 4:
                    comp.addComplaint();
                    break;

                case 5:
                    leak.viewLeaks();
                    break;

                case 6:
                    System.exit(0);
            }
        }
    }
}