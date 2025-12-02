package com.tcs.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.tcs.service.FuelCostCalculator;

@Configuration
public class AppConfig {
	
	@Bean("fc")
	public FuelCostCalculator createCostBean()
	{
		
		return new FuelCostCalculator(50.0,105.50 );
		
	}

}
