package com.Number5pdf.FourthProblem;

class GeneralRoom extends Room {
	private int patients = 0;
	private double price = 500;
	
	public GeneralRoom(int patients) {
		// TODO Auto-generated constructor stub
		this.patients = patients;
	}
	@Override
	public double calculateDailyCost() {
		// TODO Auto-generated method stub
		System.out.println("Today the Number of Patients in the General Room is: "+patients);
		return patients * price;
	}

}

class IcuRoom extends Room {
	private double price = 1000;
	private int patients = 0;
	
	public IcuRoom(int patients) {
		// TODO Auto-generated constructor stub
		this.patients  = patients;
	}
	@Override
	public double calculateDailyCost() {
		// TODO Auto-generated method stub
		System.out.println("Today the Number of Patients in the ICU Room is: "+patients);
		return price * patients;
	}
}

public class Halls {
	public static void main(String[] args) {
		GeneralRoom gr = new GeneralRoom(3);
		IcuRoom ir = new IcuRoom(4);
		
		System.out.println(gr.calculateDailyCost());
		System.out.println(ir.calculateDailyCost());
	}
}
