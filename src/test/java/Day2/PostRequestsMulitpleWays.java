package Day2;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

import java.io.FileNotFoundException;
import java.io.File;
import java.io.FileReader;
import org.json.JSONTokener;
import org.json.JSONObject;

public class PostRequestsMulitpleWays {
	
	
	//TEST-0: Check API
	//@Test(priority=1)
	public void getRecordsFromCreatedApi()
	{
		given()
			.contentType("application/json")
//			.header("x-api-key","reqres-free-v1")
		
		.when()
			.get("http://localhost:3000/students")
		
		.then()
			.statusCode(200)
			.log().all();
	}
	
	//TEST-1: Send request in the form of hashmaps
	//@Test (priority=2)
	public void HashMapForSendingRequests()
	{
//		{
//		      "id": 1,
//		      "firstName": "Aarav",
//		      "lastName": "Sharma",
//		      "email": "aarav.sharma@example.com",
//		      "age": 21,
//		      "courses": ["Computer Science", "Data Structures", "Algorithms"],
//		      "marks": 87,
//		      "isActive": true
//		    }
		HashMap data = new HashMap();
		data.put("firstName", "Ashish");
		data.put("lastName","Yadav");
		data.put("email","test.test@test.com");
		data.put("age",24);
		
		String courses[] = {"Python","Java"};
		data.put("courses", courses);
		data.put("marks",98);
		data.put("isActive",true);
		
		System.out.println("After preparing the hashmap json send via the post request");
		given()
			//.header("x-api-key","reqres-free-v1")
			.contentType("application/json")
			.body(data)
		
		.when()
			.post("http://localhost:3000/students/")
		.then()
			.statusCode(201)
			.body("firstName", equalTo("Ashish"))
			.body("lastName",equalTo("Yadav"))
			.body("email",equalTo("test.test@test.com"))
			.body("age",equalTo(24))
			.body("courses[0]",equalTo("Python"))
			.body("courses[1]",equalTo("Java"))
			.header("content-type","application/json")
			.log().all();
		
	}
	
	//@Test (priority=3)
	public void deleteUser()
	{
		given()
			//.header("x-api-key","reqres-free-v1")
		.when()
			.delete("http://localhost:3000/students/7dee")
		
		.then()
		.statusCode(200);
		
	}
	
	// TEST-2 POST REQUEST body using org.json library - JsonObject CLass
	//@Test(priority=4)
	public void testPostUsingJsonLibrary()
	{
		JSONObject js_data = new JSONObject();
		js_data.put("firstName","James");
		js_data.put("lastName", "Lindsay-Prentice");
		js_data.put("email","james-prent@test.com");
		js_data.put("age",40);
		
		String courses[] = {"Design","DMT"};
		js_data.put("courses",courses);
		js_data.put("marks",78);
		js_data.put("isActive",false);
		
		given()
			.contentType("application/json")
			.body(js_data.toString())
		.when()
			.post("http://localhost:3000/students")
		
		.then()
			.statusCode(201)
			.body("firstName", equalTo("James"))
			.body("lastName",equalTo("Lindsay-Prentice"))
			.body("email",equalTo("james-prent@test.com"))
			.body("age",equalTo(40))
			.body("courses[0]",equalTo("Design"))
			.body("courses[1]",equalTo("DMT"))
			.body("marks",equalTo(78))
			.body("isActive",equalTo(false))
			.header("content-type","application/json")
			.log().body();
	}
	
	
	//@Test(priority=5)//, dependsOnMethods="testPostUsingJsonLibrary")
	public void deleteJSONObjectData()
	{
		given()
		.when()
			.delete("http://localhost:3000/students/fc8d")
		.then()
			.statusCode(200);
	}
	
	
	//TEST-3 POST request body using POJO(PLain old java objects)
	//@Test(priority=6)
	public void testPostUsingPOJO()
	{
		
		PojoClass pojo_data = new PojoClass();
		pojo_data.setFirstName("Dinesh");
		pojo_data.setLastName("Aneja");
		pojo_data.setActive(true);
		pojo_data.setEmail("test&dev.example.com");
		pojo_data.setAge(39);
		
		String courses[] = {"Development","Senior Architecture"};
		pojo_data.setCourses(courses);
		pojo_data.setMarks(10);
		
		given()
			.contentType("application/json")
			.body(pojo_data)
		.when()
			.post("http://localhost:3000/students")
		
		.then()
			.statusCode(201)
			.contentType("application/json")
			.body("firstName",equalTo("Dinesh"))
			.body("lastName", equalTo("Aneja"))
			.body("marks", equalTo(10))
			.log().all();
		
	}
	
	//@Test(priority=7) //dependsOnMethods="testPostUsingPOJO")
	public void deletePOJOData() ///3e6e
	{
		given()
		
		.when()
			.delete("http://localhost:3000/students/3e6e")
		
		.then()
			.statusCode(200)
			.log().all();
	}
	
	//TEST-4 POst request -body using external json file
	//@Test(priority=8)
	public void testPostUsingExternalJson() throws FileNotFoundException
	{
		File file = new File(".//src/test//resources//students_partial.json");
		FileReader fr = new FileReader(file);
		
		JSONTokener jt = new JSONTokener(fr);
		
		JSONObject jsExternalData = new JSONObject(jt);
		System.out.println(jsExternalData.toString());
		
		given()
			.contentType("application/json")
			.body(jsExternalData.toString())
		.when()
			.post("http://localhost:3000/students")
		.then()
			.statusCode(201)
			.body("lastName",equalTo("Butler"))
			.log().body();
	}
	
	@Test(priority=9)//,dependsOnMethods="testPostUsingExternalJson")
	public void deleteExternalJsonData()
	{
		given()
		
		.when()
			.delete("http://localhost:3000/students/9f88")
		.then()
			.statusCode(200)
			.log().all();
	}
	
}
