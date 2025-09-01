public class Electronics extends Product 
{
    private String brand;
    public Electronics(int id,String name,double price,int quantity,String brand)
    {
        super(id,name,price,quantity);
        this.brand = brand;
    }
    public void setBrand(String brand)
    {
        this.brand = brand;
    }
    public String getBrand()
    {
        return brand;
    }
    @Override
    public String DisplayInfo()
    {
        return(super.DisplayInfo()+"\nProduct brand = "+this.brand);
    }
}
