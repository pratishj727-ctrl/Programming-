package interfaceworkshop;
/**
 * Write a description of class main here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class main
{
    public static void main(String[] args)
    {
        //array of shape obj
        Shape[] shapes = new Shape[2];
        shapes[0] = new Rectangle(8,4);
        shapes[1] = new Circle(5);
        for (Shape shape : shapes){
            shape.displayShapeInfo();
            
            if(shape instanceof Drawable){
                ((Drawable) shape).draw();            
            }
            System.out.println("-------------");
        }
    }
}