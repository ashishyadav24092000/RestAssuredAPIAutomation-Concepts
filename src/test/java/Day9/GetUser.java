package Day9;
import org.testng.annotations.*;

import com.github.javafaker.Faker;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.json.*;

import org.testng.ITestContext;

public class GetUser {
	@Test
	public void GetUser(ITestContext context)
	{
		String myGoRestToken = context.getSuite().getAttribute("myGoRestToken").toString();
		int id = (Integer) context.getSuite().getAttribute("user_id");  //Integer.parseInt("23");
		System.out.println(id);
		
		given()
			.headers("Authorization", "Bearer " + myGoRestToken)
			.pathParam("my_id", id)
		.when()
			.get("https://gorest.co.in/public/v2/users/{my_id}")
		.then()
			.statusCode(200)
			.log().all();
	}
}
