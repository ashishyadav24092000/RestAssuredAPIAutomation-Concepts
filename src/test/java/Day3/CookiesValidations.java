package Day3;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.*;

import io.restassured.response.Response;
import java.util.Map;

public class CookiesValidations {
	
	//Test-1: Get one cookie and fail the test against bad validations
	//@Test(priority=1)
	public void oneCookieValidation()
	{
		given()
			
		.when()
			.get("https://www.google.com/")
		.then()
			.statusCode(200)
			.cookie("AEC","AaJma5tXwl_jTWtyRBROIv3yMZA-Rz8YOi666mwW2ZVYY5-o2HBODS8xtw");
		
	}
	
	//Test-2: Get all the cookies and print without the log
	@Test(priority=2)
	public void GetCookies()
	{
		Response res = given()
				.when()
					.get("https://www.google.com/");
		
		//fetching any one cookie from the response recieved
		String cookieNid = res.getCookie("NID");
		System.out.println("The cookie NId value is : " + cookieNid);
		
		Map<String,String> allCookies = res.getCookies();
		for(String cookie : allCookies.keySet())
		{
			System.out.println("The key for cookie is : " + cookie +" value is : " + res.getCookie(cookie));
		}
	

	}
	
	//Test-3: Get all the cookies and show in the console window - with log()

}
