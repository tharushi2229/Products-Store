public class TestStore 
{
    public static void main(String args[])
    {
        OnlineStore os1 = new OnlineStore(5);
        Product p1 = new Electronics(001, "Smart TV", 25000.00, 3, "Singer"); // Fixed: "Smatr TV" to "Smart TV"
        Product p2 = new Clothing(002, "T-Shirt", 1500.00, 12, "Medium");
        Product p3 = new Book(003, "Harry Potter", 750.00, 20, "J.K Rowling");
        Product p4 = new Book(004, "Hobbit", 650.00, 15, "J.R.R. Tolkien"); // Fixed: Corrected author name

        os1.addProduct(p1);
        os1.addProduct(p2);
        os1.addProduct(p3);
        os1.addProduct(p4);
        
        os1.displayInventory();
        System.out.println(os1.calculateTotalValue()); // Fixed: Changed print to println
        System.out.println();
        os1.searchProductByName("Hobbit");
        os1.updateQuantity(003, 25);
        os1.displayInventory();
        System.out.println(os1.calculateTotalValue()); // Fixed: Changed print to println
    }
}