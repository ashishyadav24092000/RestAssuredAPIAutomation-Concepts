package Day1;

//importing static packages for these
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;



import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import java.util.*;


public class HttpsRequests {
	
	int id;
	

	//TEST1- GET number of users
	@Test(priority=1)
	
	void getUsers() {
	    given()  
	    .when()
	        .get("https://reqres.in/api/users?page=2")
	    .then()
	        .statusCode(200)
	        .body("page", equalTo(2))
	        .log().body()
	        .log().all();
	}

	//Test-2 - Create a user/ Post request
	@Test (priority =2)
	void createUser()
	{
		 HashMap<String, String> hm = new HashMap<>();
	     hm.put("name", "ASH");
	     hm.put("job", "AUTOMATION TEST ENGINEER");

	     
	     id = given()
	            .contentType("application/json")
	            .body(hm)
	            .header("x-api-key", "reqres-free-v1") 
         .when()
	            .post("https://reqres.in/api/users").jsonPath().getInt("id");
	     
	     System.out.println("fetched id is : "+id);
	}
	
	//Test-3 - Update a user detail
	@Test (priority=3,dependsOnMethods="createUser")
	void updateUser()
	{
		HashMap<String,String> uhm = new HashMap<>();
		uhm.put("name","ASHU");
		uhm.put("job","Senior automation engineer");
		
		given()
			.contentType("application/json")
	        .body(uhm)
	        .header("x-api-key", "reqres-free-v1") 
		
		.when()
			.put("https://reqres.in/api/users/"+id)
		
		.then()
			.statusCode(200)
			.log().body()
			.log().all();
		
	}
	
	//Test-4 - Delete a user 
	@Test (priority=4)
	void deleteUser()
	{
		given()
			.header("x-api-key","reqres-free-v1")
		
		.when()
			.delete("https://reqres.in/api/users/"+id)
		.then()
			.statusCode(204)
			.log().body()
			.log().all();
	}
	

}
