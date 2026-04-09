package triangle;

public class Triangle {
	/** First side of the triangle */
	private double side1;
	/** Second side of the triangle */
	private double side2;
	/** Third side of the triangle */
	private double side3;
	
	// Constructors
	
	public Triangle() {
		this.side1 = 3;
		this.side2 = 4;
		this.side3 = 5;
	}
	
	public Triangle(double side1, double side2, double side3) {
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }
	
	// Getters and setters
	
	public double getSide1() {
		return this.side1;
	}
	
	public void setSide1(double side1) {
		this.side1 = side1;
	}
	
	public double getSide2() {
		return this.side2;
	}
	
	public void setSide2(double side2) {
		this.side2 = side2;
	}
	
	public double getSide3() {
		return this.side3;
	}
	
	public void setSide3(double side3) {
		this.side3 = side3;
	}
	
	// Methods
	
	public double perimeter() {
        return side1 + side2 + side3;
    }
	
	public double area() {
        double sp = this.perimeter() / 2; // Semiperimeter
        return Math.sqrt(sp * (sp - this.side1) * (sp - this.side2) * (sp - this.side3));
    }
	
	public String toString() {
		String s = "La superficie del triangle es: " + this.perimeter() + " i el Area del triangle és: " + this.area() 
					+ ", side1 = " + this.side1 + ", side2 = " + this.side2 + " i side3 = " + this.side3;
		return s;
	}
}
