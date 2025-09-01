public class Clothing extends Product
{
    private String size;
    public Clothing(int id,String name,double price,int quantity,String size)
    {
        super(id,name,price,quantity);
        this.size = size;
    }
    public void setSize(String size)
    {
        this.size = size;
    }
    public String getSize()
    {
        return this.size;
    }
    @Override
    public String DisplayInfo()
    {
        return(super.DisplayInfo()+"\nClothing size = "+this.size);
    }
}
