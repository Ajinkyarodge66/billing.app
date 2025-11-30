package billing.app;

public class Billing {
    private Product[] products;
    // private Customer[] customers;

    public void generateBill(Product ...items){
        products = items;
    }
    public void showBill(Customer cust){
        System.out.println("Customer Info:");
        System.out.println(cust.getId() + "\t" + cust.getName() + "\t" + cust.getEmail() + "\t" + cust.getContact() + "\t" + cust.getAddress());
        System.out.println("\nProduct Details:");
        System.out.println("ID\tName\ttQty\tRate\tCompany\tTotal");

        double grandTotal = 0;
        for (Product p : products){
            double total = p.getQty() * p.getRate();
            grandTotal += total;
            System.out.println(p.getId() + "\t" + p.getName() + "\t" + p.getQty() + "\t" + p.getRate() + "\t" + p.getCompany() + "\t" + total);
        }

        System.out.println("\nGrand Total: ₹" + grandTotal);
    }
}

