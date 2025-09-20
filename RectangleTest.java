package Constructor;

class Rectangle
{
    private double length;
    private double breadth;
    
    public Rectangle()
    {
        length = 1;
        breadth = 1;
    }
    public Rectangle(double l, double b)
    {
        setLength(l);
        setBreadth(b);
    }
    public Rectangle(double s) //side
    {
        length = breadth = s;
    }
    public double getLength()  //To Reading the property
    {
        return length;
    }
    public double getBreadth()
    {
        return breadth;
    }
    public void setLength(double l)  //To writing the property
    {
        if(l > 0)
            length = l;
        else
            length = 0;
    }
    public void setBreadth(double b)
    {
        if (b > 0)
            breadth = b;
        else
            breadth = 0;
    }
    
    public double area()
    {
        return length * breadth;
    }
    public double perimeter()
    {
        return 2*(length+breadth);
    }
    public boolean isSquare()
    {
        return length == breadth;
    }
}

public class RectangleTest {

    public static void main(String[] args) {
        Rectangle r = new Rectangle (10, 5);
        System.out.println(r.area());
    }
    
}
