package com.tcs.client;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.tcs.config.AppConfig;
import com.tcs.service.FuelCostCalculator;

public class Client {
	public static void main(String args[])
	{
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		
		
		FuelCostCalculator fuelCostCalculator = (FuelCostCalculator)context.getBean("fc");
		System.out.println(fuelCostCalculator.calculateFuelCost(200));
	}

}
