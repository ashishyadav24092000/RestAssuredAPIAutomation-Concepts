package Day6;

import org.testng.annotations.*;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;   // for given() when() then() methods
import static io.restassured.matcher.RestAssuredMatchers.*;  // not being used as of noe
import static org.hamcrest.Matchers.*;

import io.restassured.response.*;
import org.testng.*;

import io.restassured.path.xml.*;
import java.util.List;

public class parseXml {
	
	//APPROACH-1 : Standard approach to do common xml validations
	@Test(priority=1)
	public void testXmlParsingStandard()
	{
		System.out.println("\n TEST-1 : testXmlParsingStandard \n");
		
		given()
			.contentType(ContentType.XML)  // from io.restassured.http.ContentType class
		.when()
			.get("https://www.w3schools.com/xml/books.xml")
		.then()
			.statusCode(200)
			.header("Vary", "Accept-Encoding")
			.body("bookstore.book[0].title",equalTo("Everyday Italian"))
			.body("bookstore.book[2].author[2]",equalTo("Kurt Cagle"))
			.log().all();
	}
	
	
	//APPROACH-2 : Using the xmlPath method from Response class
	@Test(priority=2)
	public void testXmlParsingResponsexmlPathMethod()
	{
		System.out.println("\n TEST-2 : testXmlParsingResponsexmlPathMethod \n");
		
		Response response = given()
			.contentType(ContentType.XML)
		.when()
			.get("https://www.w3schools.com/xml/books.xml");
		
		String book1 = response.xmlPath().get("bookstore.book[0].title");
		String author1 = response.xmlPath().get("bookstore.book[0].author");
		int yearPublished = response.xmlPath().getInt("bookstore.book[0].year");
		Double price = response.xmlPath().getDouble("bookstore.book[0].price");
		System.out.println(book1 + "" +author1 + "" + yearPublished + ""+ price + "");
		
		// testng assertions to validate
		Assert.assertEquals(book1,"Everyday Italian");
		Assert.assertEquals(author1,"Giada De Laurentiis");
		Assert.assertEquals(yearPublished,2005);
		Assert.assertEquals(price, 30.00);
		
	}
	
	
	// APPROACH-3 : Using XmlPath() class Object
	@Test(priority=3,dependsOnMethods= {"testXmlParsingResponsexmlPathMethod","testXmlParsingStandard"})
	public void testXmlParsingUsingXMLObject()
	{
		System.out.println("TEST-3 : Using XmlPath() class Object to parse xml data");
		Response response = given().contentType(ContentType.XML)
							.when().get("https://www.w3schools.com/xml/books.xml");
		
		XmlPath xmlPathObject = new XmlPath(response.asString());  //import io.restassured.path.xml.XmlPath.*;
		
		//find the second book in the xml data
		String secondBook = xmlPathObject.get("bookstore.book[1].title").toString();
		System.out.println("find the second book in the xml data: "+ secondBook);
		
		//Find all the books available in the xml data using Xmp
		List<String> allBooks = xmlPathObject.getList("bookstore.book.title"); 
		System.out.println("All the availabel books : " + allBooks.toString());
		
		//Find all the authors name 
		List<String> allAuthors = xmlPathObject.getList("bookstore.book.author");
		System.out.println("All the authors : " + allAuthors.toString());
		
		// Validate author "ABC" is present in the list
		boolean flag = false;
		for (String author : allAuthors)
		{
			if (author.equals("Kurt Cagle"))
			{
				flag=true;
				break;
			}
		}	
		// author found assertion
		Assert.assertEquals(flag, true);
		
		// book found assertion
		Assert.assertEquals(secondBook,"Harry Potter");
		
		// all author count assertion
		Assert.assertEquals(allAuthors.size(),8);
		
	}
	
}
