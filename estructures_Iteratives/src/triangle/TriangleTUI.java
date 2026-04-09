package triangle;

public class TriangleTUI {

	public static void main(String[] args) {
		Triangle t1 = new Triangle();
		Triangle t2 = new Triangle(2, 3, 4);
		System.out.println(t1);
		System.out.println(t2.toString());
	}
}
