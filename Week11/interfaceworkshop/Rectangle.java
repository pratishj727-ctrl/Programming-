package interfaceworkshop;


/**
 * Write a description of class Rectangle here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Rectangle extends Shape implements Drawable
{
    double length;
    double breadth;
    Rectangle(double length, double breadth)
    {
        this.length = length;
        this.breadth = breadth;
    }
    double calculateArea()
    {
        return length*breadth;
    }
    double calculatePerimeter()
    {
        return (2*length) + (2*breadth);
    }
    public void draw()
    {
     System.out.println("Drawing Rectangle.");
    }
}