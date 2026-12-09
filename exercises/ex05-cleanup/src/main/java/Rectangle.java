/**
 * Represents a rectangle defined by a width and a height.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Constructs a Rectangle with initial width {@code w} and height {@code h}.
   *
   * @param w the width to initialize the Rectangle with
   * @param h the height to initialize the Rectangle with
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Returns the area of this Rectangle.
   *
   * @return the area, calculated as width times height
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales both dimensions of this Rectangle by the given factor.
   *
   * @param factor the factor to scale the Rectangle's width and height by
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Returns whether this Rectangle has a larger area than another Rectangle.
   *
   * @param other the Rectangle to compare against
   * @return {@code true} if this Rectangle's area is strictly greater than
   *         {@code other}'s area, {@code false} otherwise
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}