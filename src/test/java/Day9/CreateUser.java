package Day9;

import org.testng.annotations.*;
import org.testng.*;

import com.github.javafaker.Faker;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.json.*;

public class CreateUser {	
	
	
	@Test
	public void CreateUser(ITestContext context)
	{
		context.getSuite().setAttribute("myGoRestToken", "084b0d412a158a52b71d053839510c229b6bd3432fb46083982e5dce03a21b88");
		
		Faker faker = new Faker();
		int id;
		
		
		JSONObject userdata = new JSONObject();
		userdata.put("name",faker.name().fullName());
		userdata.put("email", faker.internet().safeEmailAddress());
		userdata.put("gender", "Male");
		userdata.put("status","inactive" );
		
		id = given()
			.headers("Authorization","Bearer " + context.getSuite().getAttribute("myGoRestToken").toString())
			.contentType("application/json")
			.body(userdata.toString())
		.when()
			.post("https://gorest.co.in/public/v2/users")
			.jsonPath().getInt("id");
		
		context.getSuite().setAttribute("user_id", id);
		
		
	}
}
