package billing.app;
import java.util.Scanner;

class BillingApp {
    public static void main(String[] args) {

        // Scanner sc = new Scanner(System.in);
        //System.out.print("\nEnter Customer No: ");
        //int size = sc.nextInt();
        //sc.nextLine(); // consume newline

        // Customer[] customers= new Customer[size];

        Scanner sc = new Scanner(System.in);

        System.out.print("\nEnter number of customers: ");
        int size = sc.nextInt();
        sc.nextLine();


        Customer[] customers = new Customer[size];
        for (int j = 0; j < size; j++) {
            System.out.println("\n=== Enter details for Customer " + (j + 1) + " ===");
            Customer c = new Customer();

      /*   c.setId(101);
        c.setName("Ajinkya");
        c.setEmail("ajinkya@example.com");
        c.setContact("9876543210");
        c.setAddress("Beed, Maharashtra");

        Product p1 = new Product();
        p1.setId(1);
        p1.setName("Pen");
        p1.setQty(10);
        p1.setRate(5.5);
        p1.setCompany("Cello");

        Product p2 = new Product();
        p2.setId(2);
        p2.setName("Notebook");
        p2.setQty(5);
        p2.setRate(40);
        p2.setCompany("Classmate");

        Billing bill = new Billing();
        bill.generateBill(p1, p2);
        bill.showBill(c);
*/
            System.out.println("Enter Customer ID, Name, Email, Contact, Address:");
            c.setId(sc.nextInt());
            sc.nextLine(); // consume leftover newline
            c.setName(sc.nextLine());
            c.setEmail(sc.nextLine());
            c.setContact(sc.nextLine());
            c.setAddress(sc.nextLine());

            // Input Product Details
            System.out.print("Enter number of products: ");
            int n = sc.nextInt();
            Product[] products = new Product[n];

            for (int i = 0; i < n; i++) {
                products[i] = new Product();
                System.out.println("Enter Product ID, Name, Quantity, Rate, Company:");
                products[i].setId(sc.nextInt());
                sc.nextLine(); // consume newline
                products[i].setName(sc.nextLine());
                products[i].setQty(sc.nextInt());
                products[i].setRate(sc.nextDouble());
                sc.nextLine(); // consume newline
                products[i].setCompany(sc.nextLine());
            }
            // Generate and Show Bill
            Billing bill = new Billing();
            bill.generateBill(products); // varargs accepts array too
            bill.showBill(c);


        }
    }
}


