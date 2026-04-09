package circle;

public class Circle {
	/*** The circle's radius */
	private double radius;
	
	// Constructors
	public Circle(double radius) {
		this.radius = radius;
	}
	
	public double getRadius() {
		return radius;
	}

	public void setRadius(double radius) {
		this.radius = radius;
	}
	
	public double perimeter() {
		return 2 * Math.PI * this.radius;
	}
	
	public double area() {
        return Math.PI * Math.pow(this.radius, 2);
    }
	
	public boolean isGreater(Circle anotherCircle) {
		if (this.radius > anotherCircle.getRadius()) {
			return true;
		}
		return false;
	}
	
	public Circle theGreatest (Circle anotherCircle) {
		if (this.radius > anotherCircle.getRadius()) {
			return this;
		}
		return anotherCircle;
	}

	@Override
	public String toString() {
		return "Circle [radius=" + this.radius + ", perimeter()="
				+ this.perimeter() + ", area()=" + this.area() + "]";
	}
}
