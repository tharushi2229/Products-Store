public class OnlineStore 
{
    private Product[] inventory;
    private int itemcount;

    public OnlineStore(int capacity)
    {
        inventory = new Product[capacity];
        itemcount = 0;
    }
    
    public void addProduct(Product product)
    {
        if(itemcount < inventory.length)
        {
            inventory[itemcount] = product;
            itemcount++;
        }
        else
        {
            System.out.println("The inventory is full cannot add more product"); // Fixed: Changed print to println
        }    
    }
    
    public void updateQuantity(int productId, int newQuantity)
    {
        for(int i = 0; i < itemcount; i++)
        {
            if(inventory[i].getId() == productId)
            {
                inventory[i].setQuantity(newQuantity);
                return; // Added: Exit loop once product is found and updated
            }
        }
    }
    
    public void displayInventory()
    {
        for(int i = 0; i < itemcount; i++)
        {
            System.out.println(inventory[i].DisplayInfo() + "\n"); // Fixed: Changed print to println, removed extra braces
        }
    }

    public void searchProductByName(String ProductName)
    {
        for(int i = 0; i < itemcount; i++)
        {
            if(inventory[i].getName().equals(ProductName)) // Fixed: Changed == to .equals() for string comparison
            {
                System.out.println(inventory[i].DisplayInfo()); // Fixed: Changed print to println
                return; // Added: Exit loop once product is found
            }
        }
        System.out.println("Product not found."); // Added: Message when product is not found
    }
    
    public double calculateTotalValue()
    {
        System.out.print("Total Amount Is = ");
        double totalValue = 0.0;
        for(int i = 0; i < itemcount; i++)
        {
            totalValue += inventory[i].getPrice() * inventory[i].getQuantity();
        }
        return totalValue;
    }
}