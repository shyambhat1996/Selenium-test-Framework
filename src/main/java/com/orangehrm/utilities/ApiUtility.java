package com.orangehrm.utilities;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ApiUtility {
	
	//method to send the send request
	public static Response sendGetRequest(String endpoint) {
		return RestAssured.get(endpoint);
	}

	//method to send the post Request
	public static Response sendPostRequest(String endpoint,String payLoad) {
		return  RestAssured.given().header("Content-Type","application/json")
							.body(payLoad)
							.post();
	}
	
	//method to validate the response status
	public static boolean validateStatusCode(Response response,int statusCode) {
		return response.getStatusCode() == statusCode;
	}
	
	//method to extract value from json response
	public static String getJsonValue(Response response, String value) {
		return response.jsonPath().get(value);
	}
	
	
	
	
	
}
