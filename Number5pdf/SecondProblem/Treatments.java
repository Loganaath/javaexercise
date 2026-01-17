package com.Number5pdf.SecondProblem;

class Surgery implements Billable {
	
	private double price = 3000;

	@Override
	public double calculateBill() {
		// TODO Auto-generated method stub
		return price;
	}
	
}

class Consultation implements Billable {
	
	private double price = 2300.45;

	@Override
	public double calculateBill() {
		// TODO Auto-generated method stub
		return price;
	}
	
}

class Therapy implements Billable {
	
	private double price = 3600;

	@Override
	public double calculateBill() {
		// TODO Auto-generated method stub
		return price;
	}
	
}

public class Treatments {
	public static void main(String[] args) {
		Surgery s = new Surgery();
		Consultation c = new Consultation();
		Therapy t = new Therapy();
		
		System.out.println(s.calculateBill());
		System.out.println(c.calculateBill());
		System.out.println(t.calculateBill());
	}
}
