package com.Number5pdf.FifthProblem;

public class OverTheCounterMedication extends Medication implements Sellable{
	public OverTheCounterMedication(String name, double price, int stockQuantity) {
		super(name, price, stockQuantity);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void displayInfo() {
		// TODO Auto-generated method stub
		
		System.out.printf("OTC\nName of the Stock: %s\nPrice of the Stock: %.2f\nQuantity: %d", name, price, stockQuantity);
	}

	@Override
	public void sell(int stock) {
		// TODO Auto-generated method stub
		if (stock > 0) {
			this.stockQuantity -= stock;
		}
		else {
			System.out.println("Invalid input");
		}
	}
	
}
