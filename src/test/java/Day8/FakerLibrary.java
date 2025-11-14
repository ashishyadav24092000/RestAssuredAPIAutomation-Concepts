package Day8;

import org.testng.annotations.*;

import com.github.javafaker.Faker;


public class FakerLibrary {
	
	@Test(priority=1)
	public void testGenerateDummyData()
	{
		Faker faker = new Faker();
		
		String fullname = faker.name().fullName();
		String lastname = faker.name().lastName();
		String firstname = faker.name().firstName();
		
		String username = faker.name().username();
		String passworrd = faker.internet().password();
		
		String phonenumber = faker.phoneNumber().cellPhone();
		String email = faker.internet().safeEmailAddress();
		
		System.out.println("Name is : " + fullname + "lastname is : " + lastname+ "firstname is : " + firstname
				+ "\n" +username + "\n" + passworrd
				+ "\n" +phonenumber + "\n" +email);
	}
	
}
