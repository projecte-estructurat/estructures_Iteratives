package ferry;

import java.util.ArrayList;
import java.util.Objects;

public class Ferry {
	private String regNumber;
	private String name;
	private String harborName;
	private double pricePerAxle;
	private double pricePerTon;
	private double maxWeight;
	private ArrayList<Lorry>boardedLorries;
	
	public Ferry() {
		this.regNumber = "1212";
		this.name = "A";
		this.harborName = "ASA";
		this.pricePerAxle = 1212.12;
		this.pricePerTon = 90.2;
		this.maxWeight = 5000.2;
		this.boardedLorries = new ArrayList<Lorry>(); 
		
	}
	
	public Ferry(String regNumber) {
		this.regNumber = regNumber;
	}
	
	public Ferry(String regNumber, String name, String harborName, double pricePerAxle,double pricePerTon, double maxWeight) {
		this.regNumber = regNumber;
		this.name = name;
		this.harborName = harborName;
		this.pricePerAxle = pricePerAxle;
		this.pricePerTon = pricePerTon;
		this.maxWeight = maxWeight;
		this.boardedLorries = new ArrayList<Lorry>();
	}
	
	public double totalWeight() {
		double suma = 0;
		//double sum = 0;
		for (Lorry totallorries : this.boardedLorries) {
			suma = (suma + totallorries.getWeight());
		}
		return suma;	
		//for(int i = 0; i < this.boardedLorries.size();i++) {
			//sum = sum + this.boardedLorries.get(i).getWeight();
		//}
		//return sum;
	}
	
	public boolean isBoarded(Lorry lorry) {
		for (Lorry lorries : this.boardedLorries) {
			if (lorries.equals(lorry)){
				return true;
			} 
		}
		return false;
		
		//return this.boardedLorries.contains(lorry);
	}
	public boolean canBoard(Lorry lorry) {
		if (this.isBoarded(lorry)) {
			return false;
		}
		if (this.totalWeight() + lorry.getWeight() > this.maxWeight) {
			return false;
		}
		return true;
	}
	
	public boolean board(Lorry lorry) {
		if(this.canBoard(lorry)) {
			this.boardedLorries.add(lorry);	
			//return true;
		}
		return false;
	}
	
	public Lorry lorryInPosition(int n) {
		return this.boardedLorries.get(n);
	}
	
	public double tollPrice(Lorry lorry) {
		return (lorry.getnAxles() * this.pricePerAxle) + (lorry.getnAxles() * this.pricePerTon);
		
	}
	
	public double collectedTolls() {
		double counterTolls = 0;
		for (Lorry lorry : this.boardedLorries) {
			counterTolls = counterTolls + this.tollPrice(lorry);
		}
		return counterTolls;
	}
	


	public String getRegNumber() {
		return regNumber;
	}

	public void setRegNumber(String regNumber) {
		this.regNumber = regNumber;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getHarborName() {
		return harborName;
	}

	public void setHarborName(String harborName) {
		this.harborName = harborName;
	}

	public double getPricePerAxle() {
		return pricePerAxle;
	}

	public void setPricePerAxle(double pricePerAxle) {
		this.pricePerAxle = pricePerAxle;
	}

	public double getPricePerTon() {
		return pricePerTon;
	}

	public void setPricePerTon(double pricePerTon) {
		this.pricePerTon = pricePerTon;
	}

	public double getMaxWeight() {
		return maxWeight;
	}

	public void setMaxWeight(double maxWeight) {
		this.maxWeight = maxWeight;
	}

	public ArrayList<Lorry> getBoardedLorries() {
		return boardedLorries;
	}

	public void setBoardedLorries(ArrayList<Lorry> boardedLorries) {
		this.boardedLorries = boardedLorries;
	}

	@Override
	public int hashCode() {
		return Objects.hash(boardedLorries, harborName, maxWeight, name, pricePerAxle, pricePerTon, regNumber);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Ferry other = (Ferry) obj;
		if (this.regNumber == null) return false;
		if (this.regNumber.equals(other.getRegNumber())) {
			return true;
		} else {
			return false;
		}
	}
	
	
}
