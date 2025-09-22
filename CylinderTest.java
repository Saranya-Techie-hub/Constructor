package Constructor;

class Cylinder{
    private double height;
    private double radius;
    
    public Cylinder()
    {
        setHeight(0);
        setRadius(0);
    }
    public Cylinder(double r)
    {
        setRadius(r);
        setHeight(1);
    }
    public Cylinder(double h, double r)
    {
        setRadius(r);
        setHeight(h);
    }
    public double getHeight()
    {
        return height;
    }
    public double getRadius()
    {
        return radius;
    }
    public void setHeight(double h)
    {
        if(h > 0)
            height =h;
        else
            height = 0;
    }
    public void setRadius(double r)
    {
        if(r > 0)
            radius =r;
        else
            radius = 0;
    }
    public double lidArea()
    {
        return Math.PI*radius*radius;
    }
    public double totalSurfaceArea()
    {
        return 2*lidArea() +circumference()*height;
    }
    public double circumference()
    {
        return 2*Math.PI*radius;
    }
    public double volume()
    {
        return lidArea()*height;
    }
}

public class CylinderTest {

    public static void main(String[] args) {
        Cylinder c1 = new Cylinder();
        Cylinder c2 = new Cylinder(10);
        Cylinder c3 = new Cylinder(7, 14);
        System.out.println("Lid Area for the first Cylinder "+c1.lidArea());
        System.out.println("Circumference of the second Cylinder "+c2.circumference());
        System.out.println("Total Surface Area third Cylinder "+c3.totalSurfaceArea());
        System.out.println("Volume of the third Cylinder "+c3.volume());
    }
    
}