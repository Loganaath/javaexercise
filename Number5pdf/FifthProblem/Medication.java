package com.Number5pdf.FifthProblem;

public abstract class Medication {
	public String name;
	public double price;
	public int stockQuantity;
	
	public Medication(String name, double price, int stockQuantity) {
		// TODO Auto-generated constructor stub
		this.name = name;
		this.price = price;
		this.stockQuantity = stockQuantity;
	}
	
	public abstract void displayInfo();
}
