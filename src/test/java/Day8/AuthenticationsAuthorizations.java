package Day8;

import org.testng.annotations.*;

import static io.restassured.RestAssured.*;     // for given when then get put post delete 
import static org.hamcrest.Matchers.*;         // for equalTo() method in the body conparison

public class AuthenticationsAuthorizations {
	
	@Test(priority=1)
	public void testBasicAuthentication()
	{
		given()
			.auth().basic("postman","password")  // username and password is provided here
		.when()
			.get("https://postman-echo.com/basic-auth")
		.then()
			.statusCode(200)
			.log().all();
	}
	
	@Test(priority=2)
	public void testDigestAuthentication()
	{
		given()
			.auth().digest("postman","password")  // rest assured method and syntax same for basic digest and preemptive but internal algo is different
		.when()
			.get("https://postman-echo.com/basic-auth") 
		.then()
			.statusCode(200)
			.log().all();;
		
	}
	
	@Test(priority=3)
	public void testPreemptiveAuthentication()
	{
		given()
			.auth().preemptive().basic("postman","password")
		.when()
			.get("https://postman-echo.com/basic-auth")
		.then()
			.statusCode(200)
			.log().all();
	}
	
	@Test(priority=4)
	public void testBearerTokenAuthentication()
	{
		String myGithubToken = "token-test-auth";
		
		given()
			.headers("Authorization", "Bearer "+ myGithubToken)
		.when()
			.get("https://api.github.com/user/repos")
		.then()	
			.statusCode(200)
			.log().all();
	}
	
	
	@Test(priority=5)
	public void testOAuth1Authentication()
	{
		// here we will be using only the syntax as we do not have any OAuth1 api example
		/*given()
			.auth().oauth("consumerKey", "consumerSecret", "accessToken", "tokenSecret")
		.when()
			.get("url")
		.then()
			.statusCode(200)
			.log().all();
		*/
		
	}
	
	@Test(priority=6)
	public void testOAuth2Authentication()
	{
		given()
			.auth().oauth2("token-test-auth")
		.when()
			.get("https://api.github.com/user/repos")
		.then()
			.statusCode(200)
			.log().all();
	}
	
	@Test(priority=7)
	public void testApiKeyAuthentication()
	{
		/*given()
			.queryParam("appid","token-test-auth")
			
		.when()
			.get("https://api.openweathermap.org/data/2.5/forecast/daily?q=Delhi&units=metric&cnt=7")
		
		.then()
			.statusCode(200)
			.log().all();
			*/
		given()
		.pathParam("myPath","data/2.5/weather")
		.queryParam("q","Delhi")
//		.queryParam("units","metric")
//		.queryParam("cnt", "7")
		.queryParam("appid","token-test-auth")
		.when()
			.get("https://api.openweathermap.org/{myPath}")
		.then()
			.statusCode(200)
			.log().all();
	}

}
