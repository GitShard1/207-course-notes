/**
 * This is a Javadoc for the Rectangle class.
 * Its more making, scaling, and calculating the area of rectangles.
 */
public class Rectangle {
  private double width;
  private double height;

  /**.
   * * make a rectangle given a width and height
   * */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**.
   * * calculate rectangle area
   * */
  public double area() {
    return width * height;
  }

  /**.
   * Scales the width and height of this rectangle by a factor (double)
   *
   * @param factor any double
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**.
   * * compare area with another Rectangle
   * */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
