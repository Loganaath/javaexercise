package com.Number5pdf.FifthProblem;

public class Test {
	public static void main(String[] args) {
		PrescriptionMedication pm = new PrescriptionMedication("Amoxicillin", 250, 45);
		OverTheCounterMedication otc = new OverTheCounterMedication("Tylenol", 300, 20);
		pm.sell(-1);
		otc.displayInfo();
	}
	
}
