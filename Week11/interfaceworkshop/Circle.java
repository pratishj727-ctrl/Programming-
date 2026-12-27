package interfaceworkshop;


/**
 * Write a description of class Circle here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Circle extends Shape implements Drawable
{
    double radius;
    Circle(double radius)
    {
        this.radius = radius;
    }
    double calculateArea()
    {
        return 3.14*(radius*radius);
    }
    double calculatePerimeter()
    {
        return 2*3.14*radius;
    }
        public void draw()
    {
     System.out.println("Drawing Copy.");
    }
}