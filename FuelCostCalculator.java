package com.tcs.service;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class FuelCostCalculator {
	
	double mileage;
	double fuelPrice;
	double cost=0.0;
	public FuelCostCalculator(double mileage, double fuelPrice) {
		super();
		this.mileage = mileage;
		this.fuelPrice = fuelPrice;
	}
	
	
	public double calculateFuelCost(double distance)
	{
		cost=(distance*mileage)*fuelPrice;
		return distance;
		
	}
	

}
