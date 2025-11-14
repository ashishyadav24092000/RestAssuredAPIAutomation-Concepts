package Day3;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.*;

// Demo for path parameterization, query parameterization and logging in rest assured
public class PathQueryParam {
	
	
	//https://reqres.in/api/users/2       --  // path parameter example
	//https://reqres.in/api/users?delay=3 -- // path and query parameter example
	
	//Test1 -  path parameterization
	//@Test(priority=1)
	public void PathParam()
	{
		
		given()
			.header("x-api-key","reqres-free-v1")
			.pathParam("pathParam1","users")
			.pathParam("pathParam2", 2)
		.when()
			.get("https://reqres.in/api/{pathParam1}/{pathParam2}")
		
		.then()
			.statusCode(200)
			.log().body();
	}
	
	//Test-2 : Query Parameterization
	@Test(priority=2)
	public void queryParam()
	{
		given()
			.header("x-api-key","reqres-free-v1")
			.pathParam("pathParam1","users")
			.queryParam("delay", 3)
		.when()
			.get("https://reqres.in/api/{pathParam1}")
		.then()
			.statusCode(200)
			.log().body()
			.log().headers()
			.log().cookies();
	}
	
}












