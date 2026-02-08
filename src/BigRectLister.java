import java.awt.Rectangle;
import java.util.ArrayList;

public class BigRectLister
{
    public static void main(String[] args)
    {
        ArrayList<Rectangle> rectangles = new ArrayList<>();

        rectangles.add(new Rectangle(1, 1));
        rectangles.add(new Rectangle(2, 2));
        rectangles.add(new Rectangle(3, 3));
        rectangles.add(new Rectangle(4, 4));
        rectangles.add(new Rectangle(5, 1));
        rectangles.add(new Rectangle(6, 2));
        rectangles.add(new Rectangle(7, 3));
        rectangles.add(new Rectangle(2, 6));
        rectangles.add(new Rectangle(10, 1));
        rectangles.add(new Rectangle(8, 4));

        Filter filter = new BigRectangleFilter();

        for (Rectangle r : rectangles)
        {
            if (filter.accept(r))
            {
                double perimeter = 2 * (r.getWidth() + r.getHeight());
                System.out.println("Rectangle: " + r +
                        " Perimeter: " + perimeter);
            }
        }
    }
}