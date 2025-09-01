public class Product
{
    private int id;
    private String name;
    private double price;
    private int quantity;
        
    public Product(int id, String name, double price, int quantity) // Fixed: Changed Double to double
    {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
    
    public void setId(int id)
    {
        this.id = id;
    }
    
    public void setName(String name)
    {
        this.name = name;
    }
    
    public void setPrice(double price)
    {
        this.price = price;
    }
    
    public void setQuantity(int quantity)
    {
        this.quantity = quantity;
    }
    
    public int getId()
    {
        return this.id;
    }
    
    public String getName()
    {
        return this.name;
    }
    
    public double getPrice()
    {
        return this.price;
    }
    
    public int getQuantity()
    {
        return this.quantity;
    }
    
    public String DisplayInfo()
    {
        return("The Product details:- \nProduct Id = " + this.id +
        "\nProduct name = " + this.name +
        "\nProduct price = " + this.price +
        "\nProduct quantity = " + this.quantity);
    }
}