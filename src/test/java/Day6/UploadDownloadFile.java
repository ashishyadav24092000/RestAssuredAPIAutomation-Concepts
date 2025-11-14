package Day6;

import org.testng.annotations.*;

import static io.restassured.RestAssured.*;   // for get put post delete patch  methods
import io.restassured.matcher.RestAssuredMatchers; // not used as of now
import static org.hamcrest.Matchers.*;

import java.io.File;

public class UploadDownloadFile {
	
	//TEST-1 : To upload single and multiple files in restassured 
	@Test(priority=1)
	public void uploadFile()
	{
		File myfile = new File("C://Users//ASUS//eclipse-workspace//RetAssuredTrain//src//test//resources//text1.txt");
		
		System.out.println("TEST-1 : To upload single and multiple files in restassured");
		
		given()
			.multiPart("file",myfile)
			.contentType("multipart/form-data")
		.when()
			.post("http://localhost:8080/uploadFile")
		.then()
			.statusCode(200)
			.body( "fileName",equalTo("text1.txt"))
			.body("fileType",equalTo("application/octet-stream"))
			.log().all();
	}
	
	//TEST-2 : To download a single files in restassured
	@Test(priority=2)
	public void uploadFiles()
	{
		
		File myfile2 = new File("C://Users//ASUS//eclipse-workspace//RetAssuredTrain//src//test//resources//Text2.txt");
		File myfile3 = new File("C://Users//ASUS//eclipse-workspace//RetAssuredTrain//src//test//resources//Text3.txt");
		
		System.out.println("TEST-2 : To upload multiple files in restassured ");
		System.out.println();
		
		given()
			.multiPart("file",myfile2)
			.multiPart("file",myfile3)
			.contentType("multipart/form-data")
		.when()
			.post("http://localhost:8080/uploadMultipleFiles")
		.then()
			.log().ifError()
			.statusCode(200)
			.body("[0].fileName", equalTo("Text2.txt"))
			.body("[1].fileName", equalTo("Text3.txt"))
			.log().all();
	}
		
	//TEST-3 : To upload multiple files in restassured
	//@Test(priority=3)
	public void downloadFile()
	{
		System.out.println("TEST-3 : To download a single files in restassured ");
		System.out.println();
		
		given()
		
		.when()
			.get("http://localhost:8080/downloadFile/Text2.txt")
			
		.then()
			.statusCode(200).
			log().all();
	}
}
