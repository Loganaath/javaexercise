package com.Number5pdf.ThirdProblem;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;


class Xray extends MedicalDevice {

	@Override
	public LocalDateTime scheduleMaintenance() {
		LocalDate date = LocalDate.of(2026, 01, 12);
		LocalTime time = LocalTime.of(14, 0);
		// TODO Auto-generated method stub
		return LocalDateTime.of(date, time);
	}
	
}

class Mri extends MedicalDevice {
	@Override
	public LocalDateTime scheduleMaintenance() {
		LocalDate date = LocalDate.of(2026, 02, 23);
		LocalTime time = LocalTime.of(23, 15);
		return LocalDateTime.of(date, time);
	}
}

class Defibrillator extends MedicalDevice {
	@Override
	public LocalDateTime scheduleMaintenance() {
		// TODO Auto-generated method stub
		LocalDate date = LocalDate.of(2026, 3, 28);
		LocalTime time = LocalTime.of(18, 44);
		return LocalDateTime.of(date, time);
	}
}

public class Devices extends Mri{
	public static void main(String[] args) {
		Xray x = new Xray();
		Mri m = new Mri();
		Defibrillator d = new Defibrillator();
		
		System.out.println(x.scheduleMaintenance());
		System.out.println(m.scheduleMaintenance());
		System.out.println(d.scheduleMaintenance());
	}
}
