package Day3;

import org.testng.annotations.*;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;


import io.restassured.response.*;
import io.restassured.http.Headers;
import io.restassured.http.Header;

public class headersValidation {
	
	//Test-1: Validate a header standard restassured approach and print all headers
	//@Test(priority=1)
	public void validateHeader()
	{
		given()
		.when()
			.get("https://www.google.com/")
		.then()
			.header("Content-Type","text/html; charset=ISO-8859-1")
			.and()
			.header("Content-Encoding","gzip")
			.and()
			.header("Server","gws")
			.and()
			.log().headers();
	}
	
	
	//Test-2: Get one header 
	@Test(priority=2)
	public void GetOneHeader()
	{
		Response res = 
		given()
		.when().get("https://www.google.com/");
		
		//getting and printing a single header
		System.out.println("One header is : "+ res.header("Transfer-Encoding"));
		
		//fetching all headers and printing it
		Headers headers = res.getHeaders();
		
		for (Header header : headers)
		{
			System.out.println("The header key is : " + header.getName()
			+ " and the header value is : " + header.getValue());
		}
	}
	
	//Test-3 Get all the headers using loop 
}
