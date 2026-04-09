package circle;

public class CircleTUI {

	public static void main(String[] args) {
		Circle c1 = new Circle(4);
        Circle c2 = new Circle(6);

        System.out.println(c1);

        System.out.println("Perímetre c1: " + c1.perimeter());
        System.out.println("Àrea c1: " + c1.area());

        System.out.println(c2);
        
        System.out.println("Perímetre c2: " + c2.perimeter());
        System.out.println("Àrea c2: " + c2.area());

        Circle biggest = c1.theGreatest(c2);
        System.out.println("El cercle més gran és: " + biggest);
	}

}
