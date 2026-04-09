package person;

public class Person {
	/** The Person's name */
	private String name;
	/** The Person's age */
	private int age;
	/** The Person's height */
	private double height;
	/** The Person's sex. It can be 'M' (man) or 'W' (woman) */
	private char sex;
	/** Sets whether the Person is married or not */
	private boolean married;
	
	// Constructors
	
	/**
	 * Constructor by default.
	 */
	
	public Person() {
		this.married = true;
	}
	
	/**
	 * Constructor.
	 * 
	 * @param name the Person's name.
	 */
	
	public Person(String name) {
		this.name = name;
	}
	
	/**
	 * 
	 * @param name the Person's name.
	 * @param age the Person's age.
	 * @param height the Person's height.
	 * @param sex the Person's sex. It can be 'M' (man) or 'W' (woman).
	 * @param married true if the Person is married, false otherwise.
	 */
	
	public Person(String name, int age, double height, char sex, boolean married) {
		this.name = name;
		this.setAge(age);
		this.height = height;
		this.sex = sex;
		this.married = married;
	}
	
	// Getters and setters
	
	/**
	 * Gets the Person's name.
	 * 
	 * @return the Person's name.
	 */
	
	public String getName() {
		return this.name;
	}
	
	/**
	 * Sets the Person's name.
	 * 
	 * @param name the Person's name.
	 */
	
	public void setName(String name) {
		this.name = name;
	}
	
	/**
	 * 
	 * @return the Person's age.
	 */
	
	public int getAge() {
		return this.age;
	}
	
	/**
	 * Sets the Person's age.
	 * 
	 * @param age the Person's age.
	 */
	
	public void setAge(int age) {
		if (age >= 0)
			this.age = age;
	}
	
	public double getHeight() {
		return this.height;
	}
	
	public void setHeight(double height) {
		this.height = height;
	}
	
	public char getSex() {
		return this.sex;
	}
	
	public void setSex(char sex) {
		this.sex = sex;
	}
	
	public boolean getMarried() {
		return this.married;
	}
	
	public void setMarried(boolean married) {
		this.married = married;
	}
	
	// More methods
	
	/**
	 * Increments Person's age by 1.
	 */
	
	public void birthday() {
		this.age++;
	}
	
	/**
	 * 
	 */
	
	public String toString() {
		String s = "El meu nom és " + this.name + " i tinc " + this.age;
		return s;
	}
}

