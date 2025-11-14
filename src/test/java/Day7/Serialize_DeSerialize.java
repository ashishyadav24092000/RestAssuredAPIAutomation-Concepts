package Day7;
import org.testng.annotations.*;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;  


public class Serialize_DeSerialize {
	
	@Test(priority=0)
	public void convertPojo2Json() throws JsonProcessingException 
	{
		System.out.println("Serialization Test : JAVA POJO OBJECT ----> JSON OBJECT");
		//inserting values into pojo object
		StudentPOJO studpojo = new StudentPOJO();
		
		studpojo.setName("Ashish Kr. Yadav");
		studpojo.setLocation("India");
		studpojo.setPhone("1234456789");
		String courses[] = {"C++","C"};
		studpojo.setcourses(courses);
		
		// Now: converting java object ----> json object i.e serialization using ObjectMapper class
		ObjectMapper objmapper = new ObjectMapper();
		
		String studJsondata = objmapper.writerWithDefaultPrettyPrinter().writeValueAsString(studpojo);
		
		System.out.println("Serialized data from pojo to json is : " + studJsondata);
		
	}
	
	@Test(priority=1, dependsOnMethods = {"convertPojo2Json"})
	public void convertJsonToPojo() throws JsonMappingException, JsonProcessingException
	{
		System.out.println("DeSerialization Test : JSON OBJECT  ----> JAVA POJO OBJECT");
		String jsondata = "{\r\n"
				+ "  \"name\" : \"Ashish Kr. Yadav\",\r\n"
				+ "  \"location\" : \"India\",\r\n"
				+ "  \"phone\" : \"1234456789\",\r\n"
				+ "  \"courses\" : [ \"C++\", \"C\" ]\r\n"
				+ "}";
		
		ObjectMapper objmapper = new ObjectMapper();
		
		StudentPOJO studpojo =   objmapper.readValue(jsondata, StudentPOJO.class);
		
		System.out.println(studpojo.getName());
		System.out.println(studpojo.getcourses()[0] +studpojo.getcourses()[1]);
		
	}

}
