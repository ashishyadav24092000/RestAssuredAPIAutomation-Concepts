package Day9;
import org.testng.annotations.*;

import com.github.javafaker.Faker;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.json.*;
import org.testng.*;

public class DeleteUser {

	@Test
	public void deleteUser(ITestContext context)
	{
		String myGoRestToken = context.getSuite().getAttribute("myGoRestToken").toString();
		int id = (Integer)context.getSuite().getAttribute("user_id");  //Integer.parseInt("23");
		
		given()
			.headers("Authorization","Bearer "+ myGoRestToken)
			.pathParam("id", id)
		.when()
			.delete("https://gorest.co.in/public/v2/users/{id}")
		.then()
			.statusCode(204)
			.log().all();		
	}
}
