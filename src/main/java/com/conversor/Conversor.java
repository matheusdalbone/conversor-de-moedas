package com.conversor;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;

import com.conversor.Utils.HttpConfig;
import com.google.gson.JsonElement;

public class Conversor {
	
	private Double value = 0.0;
	private String actualCurrency = "";
	private String desiredCurrency = "";
	
	public Conversor () {}
	
	public Double getValue() {
		return value;
	}
	
	public void setValue(Double value) {
		this.value = value;
	}
	
	public String getActualCurrency() {
		return actualCurrency;
	}

	public void setActualCurrency(String actualCurrency) {
		this.actualCurrency = actualCurrency.toUpperCase();
	}

	public String getDesiredCurrency() {
		return desiredCurrency;
	}

	public void setDesiredCurrency(String desiredCurrency) {
		this.desiredCurrency = desiredCurrency.toUpperCase();
	}
	
	public void Menu(){
		Scanner scanner = new Scanner(System.in);
		
		Boolean active = true;		
		String options = """
				ARS - Peso argentino
				BOB - Boliviano da Bolivia
				BRL - Real brasileiro
				CLP - Peso chileno
				COP - Peso colombiano
				USD - Dólar americano
				""";
		while(active) {		
			System.out.println(options);
			
			System.out.println("De (Ex: ars/ARS): ");
			setActualCurrency(scanner.nextLine());
			
			if(!validateCurrency(getActualCurrency())) {
				System.out.println("Moeda selecionada invalida\n");
				wait(2);
				continue;
			}
			
			System.out.println("Para (Ex: usd/USD): ");
			setDesiredCurrency(scanner.nextLine());
			
			if(!validateCurrency(getDesiredCurrency())) {
				System.out.println("Moeda selecionada invalida\n");
				wait(2);
				continue;
			}
			
			System.out.println("Digite o valor desejado para converter: ");
			setValue(scanner.nextDouble());
			scanner.nextLine();
			
			JsonElement conversionRateElement = HttpConfig.getPairConversionRate(getActualCurrency(), getDesiredCurrency());
			
			Double conversionRate = conversionRateElement.getAsDouble();
			
			Double convertedValue = getValue() * conversionRate;
			
			System.out.println(String.format("Valor convertido de %s: %.2f - para %s: %.2f\n", getActualCurrency(), getValue(), getDesiredCurrency(), convertedValue));
			
			wait(2);
		};
		
		scanner.close();
	}
	
	private boolean validateCurrency(String currency) {
		List<String> currencies = Arrays.asList("ARS", "BOB", "BRL", "CLP", "COP", "USD");
		
		for(String curr : currencies) {
			if(currency.equals(curr)) {
				
				return true;
			}
		}
		
		return false;
	}
	
	private static void wait(int seconds) {
		try{
	        Thread.sleep(seconds * 1000);
	    }
	    catch(InterruptedException ex){
	        Thread.currentThread().interrupt();
	    }
	}

}
