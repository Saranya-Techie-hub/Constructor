package Constructor;

class Product
{
    private String productID;
    private String productName;
    private float price;
    private int quantity;
    
    public Product(String productID)
    {
        this.productID = productID;
    }
    public Product(String productID, String productName)
    {
        this. productID = productID;
        this.productName = productName;
    }
    public Product(String productID, String productName, float price, int quantity)
    {
        this.productID = productID;
        this.productName = productName;
        setPrice(price);
        setQuantity(quantity);
    }
    public String getProductID()
    {
        return productID;
    }
    public String getProductName()
    {
        return productName;
    }
    public float getPrice()
    {
        return price;
    }
    public int getQuantity()
    {
        return quantity;
    }
    public void setPrice(float price)
    {
        this.price = price;
    }
    public void setQuantity(int quantity)
    {
        this.quantity = quantity;
    }
    public String productDetails()
    {
        return "ID: "+ productID+"\n"+"Product Name: "+productName+"\n"+"Price: "+ price+"\n"
                +"Quantity: "+ quantity;
    }
}
class Customer
{
    private String customerID;
    private String customerName;
    private String address;
    private String phoneNumber;
    
    public Customer(String customerID)
    {
        this.customerID = customerID;
    }
    public Customer(String customerID, String customerName)
    {
        this.customerID = customerID;
        this.customerName = customerName;
    }    
    public Customer(String customerID, String customerName, String address, String phoneNumber)
    {
        this.customerID = customerID;
        this.customerName = customerName;
        setAddress(address);
        setPhoneNumber(phoneNumber);        
    }
    public String getCustomerID()
    {
        return customerID;
    }
    public String getCustomerName()
    {
        return customerName;
    }
    public String getAddress()
    {
        return address;
    }
    public String getPhoneNumber()
    {
        return phoneNumber;
    }
    public void setAddress(String address)
    {
        this.address = address;
    }
    public void setPhoneNumber(String phoneNumber)
    {
        this.phoneNumber = phoneNumber;
    }
    public String customerDetails()
    {
        return "Customer ID: "+customerID+"\n"+"Name: "+customerName+"\n"+"Address: "+
                address+"\n"+"PhoneNumber: "+phoneNumber+"\n";
    }
}

public class StoreManagement {

    public static void main(String[] args) {
        Product p1 = new Product("P001", "Dell", 73000, 2);
        Product p2 = new Product("P408", "Acer", 59300, 7);
        Customer c1 = new Customer("C72309","Ram", "Chennai", "9876530234" );
        Customer c2 = new Customer("C81204","Jhonney", "Mumbai", "6345890101");
        System.out.println(c1.customerDetails());
        System.out.println(p1.productDetails());
        System.out.println("=========================================================");
        System.out.println(c2.customerDetails());
        System.out.println(p2.productDetails());
    }
    
}