package Day9;
import org.testng.annotations.*;

import com.github.javafaker.Faker;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.json.*;

import org.testng.*;

public class UpdateUser {
	
	@Test
	public void UpdateUser(ITestContext context)
	{
		String myGoRestToken = context.getSuite().getAttribute("myGoRestToken").toString();
		int id = (Integer)context.getSuite().getAttribute("user_id");  //Integer.parseInt("23");";
		
		Faker faker = new Faker();
		
		JSONObject jsonobj = new JSONObject();
		
		jsonobj.put("name",faker.name().fullName());
		jsonobj.put("email", faker.internet().safeEmailAddress());
		jsonobj.put("gender", "Female");
		jsonobj.put("status","active" );	
		
		given()
			.headers("Authorization","Bearer "+ myGoRestToken)
			.contentType("application/json")
			.body(jsonobj.toString())
			.pathParam("id", id)
		.when()	
			.put("https://gorest.co.in/public/v2/users/{id}")
		.then()
			.statusCode(200)
			.log().all();
			
	}
}
