package com.conversor.Utils;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public abstract class HttpConfig {
	
	public static JsonElement getPairConversionRate(String baseCurrency, String targetCurrency) {
		HttpClient client = HttpClient.newHttpClient();
		HttpRequest request = HttpRequest.newBuilder().uri(URI.create("https://v6.exchangerate-api.com/v6/49305e112202b27e7c9bd762/pair/"+ baseCurrency + "/" + targetCurrency)).build();
	
		try {
			HttpResponse<String> response = client.send(request,  HttpResponse.BodyHandlers.ofString());
			
			JsonElement element = JsonParser.parseString(response.body());
			JsonObject object = element.getAsJsonObject();
			
			JsonElement conversionRate = object.get("conversion_rate");
			
			return conversionRate;
		} catch (Exception err) {
			JsonElement element = JsonParser.parseString(err.getMessage());
			JsonObject object = element.getAsJsonObject();
			
			return object;
		}
	}

}
