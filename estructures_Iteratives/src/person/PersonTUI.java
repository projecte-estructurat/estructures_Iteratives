package person;

public class PersonTUI {
	
	/**
	 * Main method.
	 * 
	 * @param args Not used
	 */

	public static void main(String[] args) {
		Person p1 = new Person("Eli", 27, 1.60, 'W', false);
		Person p2 = new Person("Alex", 20, 1.74, 'M', false);
		Person p3 = new Person("Pere");
		Person p4 = new Person();
		System.out.println("Alçada = " + p1.getHeight());
		p1.setHeight(1.80);
		p1.birthday();
		System.out.println(p1.toString());
		p2.birthday();
		Person girl = p1;
		Person boy = p2;
		System.out.println(boy.toString());
		System.out.println(girl.toString());
		System.out.println(p4);
		System.out.println(p3);
	}

}
