package ferry;

import java.util.Objects;

public class Lorry {
	private String regNumber;
	private double weight;
	private int nAxles;
	
	public Lorry() {
		this.regNumber = "1212";
		this.weight = 1000.2;
		this.nAxles = 3;
	}
	
	public Lorry(String regNumber) {
		this.regNumber = regNumber;
	}
	
	public Lorry(String regNumber,double weight,int nAxles) {
		this.regNumber = regNumber;
		this.weight  = weight;
		this.nAxles = nAxles;
		
	}
	
	
	
	public double getWeight() {
		return weight;
	}
	public void setWeight(double weight) {
		this.weight = weight;
	}
	public int getnAxles() {
		return nAxles;
	}
	public void setnAxles(int nAxles) {
		this.nAxles = nAxles;
	}
	public String getRegNumber() {
		return regNumber;
	}
	public void setRegNumber(String regNumber) {
		this.regNumber = regNumber;
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(nAxles, regNumber, weight);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Lorry other = (Lorry) obj;
		if (this.regNumber == null) return false;
		if (this.regNumber.equals(other.getRegNumber())) {
			return true;
		} else {
			return false;
		}
	}
}
