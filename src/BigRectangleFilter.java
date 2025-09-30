import java.awt.Rectangle;
public class BigRectangleFilter implements Filter {
    public boolean accept(Object x) {
        if (x instanceof Rectangle) {
            Rectangle rectangle = (Rectangle) x;
            int rectanglePerimeter = 2 * (rectangle.width + rectangle.height);
            return rectanglePerimeter > 10;
        }
        return false;
    }
}
