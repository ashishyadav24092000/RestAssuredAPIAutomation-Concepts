package Day5;

import org.testng.annotations.*;

import io.restassured.http.ContentType;

import static io.restassured.matcher.RestAssuredMatchers.*;   // Not uses as of now
import static io.restassured.RestAssured.*; 					// given when then
import static org.hamcrest.Matchers.*;                       // for equalTo() method

import io.restassured.response.*;
import org.testng.Assert;
import org.json.*;

public class ParseJsonData {
	
	//TEST-1: Using online jsonpath to find an element in the json
	
	@Test(priority=1)
	public void usingmanualJsonPath()
	{
		System.out.println("TEST-1 : TO MANUALLY FIND JSONPATH FROM WEBSITE AND SIMPLE VALIDATIONS IN THEN");
		given()
			.contentType(ContentType.JSON)
		
		.when()
			.get("http://localhost:3000/store")
		
		.then()
			.statusCode(200)
			.header("Content-Type","application/json")
			.body("book[2].title",equalTo("Moby Dick"));
	}
	
	//Test-2 : Using Response.jsonPath().get() method and response to do complex validations
	@Test(priority=2,dependsOnMethods="usingmanualJsonPath")
	public void usingJsonPathMethod()
	{
		System.out.println("TEST-2 : TO USE THE Response.jsonPath() METHOD()");
		
		Response res = 
		given()
			.contentType("application/json")
		.when()
			.get("http://localhost:3000/store");
		
		Assert.assertEquals(res.getStatusCode(),200);
		Assert.assertEquals(res.getHeader("Access-Control-Allow-Methods"), "GET, HEAD, PUT, PATCH, POST, DELETE");
		
		// using the jsonPath method to get a key/value from any json object in the array of jsonobject
		System.out.println("FOurth book in the list is : " + res.jsonPath().get("book[3].author").toString());
		System.out.println("All the available books are : " + res.jsonPath().getList("book.title").toString());
		
		String secondBookName = res.jsonPath().get("book[1].title").toString();
		Assert.assertEquals(secondBookName,"Sword of Honour");
	}
	
	//TEST-3(**PREFERRED APPROACH) : Using JsonObject and response class to do all sort of validations
	@Test(priority=3,dependsOnMethods="usingJsonPathMethod")
	public void usingJsonObjectClass()
	{
		System.out.println("TEST-3(**PREFERRED APPROACH) : Using JsonObject and response class to do all sort of validations");
		//import io.restassured.response.*;
		
		
		//VALIDATION-1 : A book is in the fetched list or not 
		Response response = 
		given()
			.contentType(ContentType.JSON)
		.when()
			.get("http://localhost:3000/store");
		
		JSONObject jso = new JSONObject(response.asString());
		
		//print all book titles available
		for(int index=0; index<jso.getJSONArray("book").length();index++)
		{
			System.out.println(jso.getJSONArray("book").getJSONObject(index).get("title").toString());
		}
		
		//Validate a specific book is available or not
		
		System.out.println("\n Validating a specific book is available or not \n");
		boolean availableStatus =  false;
		
		for (int index = 0; index<jso.getJSONArray("book").length();index++)
		{
			String bookTitle = jso.getJSONArray("book").getJSONObject(index).get("title").toString() ;
			if(bookTitle.equals("Sayings of the Century") )
			{
				availableStatus=true;
				break;
			}
			
			Assert.assertEquals(availableStatus, true);
		}
		
		// VALIDATION-2 :SUM OF ALL BOOK'S PRICE EQUALS EXPECTED_TOTAL_PRICE
		System.err.println("VALIDATION-2 :SUM OF ALL BOOK'S PRICE EQUALS EXPECTED_TOTAL_PRICE");
		double totalCalculatedPrice = 0;
		
		String price;
		for(int i = 0; i< jso.getJSONArray("book").length();i++)
		{
			price = jso.getJSONArray("book").getJSONObject(i).get("price").toString();
			totalCalculatedPrice += Double.parseDouble(price);
		}
		
		Assert.assertEquals(totalCalculatedPrice, 24.98);
	}
}

