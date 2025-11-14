package Day7;

import org.testng.annotations.*;

import static io.restassured.RestAssured.*; // for given when then get put patch post delete
import static org.hamcrest.Matchers.*;     // for equaltTo() method in body comparison

import io.restassured.matcher.RestAssuredMatchers;
import io.restassured.module.jsv.JsonSchemaValidator;

import static io.restassured.matcher.RestAssuredMatchers.*;  // for RestAssuredMatchers.matchesXsdInClassPath()


public class JsonXmlSchemaValidation {
	
	@Test(priority=1)
	public void testJsonSchemaValidation()  //json data we get in most of new applications now it is the trend
	{
		given()
		
		.when()
			.get("http://localhost:3000/store")
		.then()
			.statusCode(200)
			.assertThat().
			body(JsonSchemaValidator.matchesJsonSchemaInClasspath("stores_json_schema.json"))  // io.restassured.module.jsv
			.log().all();
	}
	
	@Test(priority=2)
	public void testXmlSchemaValidation()   // xml data  we get in legacy or enterprise system or SOAP APIs  
	{
		given()
		
		.when()
			.get("https://ntrs.nasa.gov/sitemap.xml")
		.then()
			.statusCode(200)
			.assertThat().body(RestAssuredMatchers.matchesXsdInClasspath("Nasa_Site_Map_Xml2Xsd.xsd"))
			.log().all();
	}
}