package com.Number5pdf.FifthProblem;

public class PrescriptionMedication extends Medication implements Sellable{
	
	public PrescriptionMedication(String name, double price, int stockQuantity) {
		super(name, price, stockQuantity);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void displayInfo() {
		System.out.printf("PM\nName of the Stock: %s\nPrice of the Stock: %.2f\nQuantity: %d", name, price, stockQuantity);
	}

	@Override
	public void sell(int stock) {
		// TODO Auto-generated method stub
		if (stock > 0) {
			this.stockQuantity -= stock;
			displayInfo();
		}
		else {
			System.out.println("Invalid input");
		}
	}
}
