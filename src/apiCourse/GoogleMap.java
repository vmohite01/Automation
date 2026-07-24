package apiCourse;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import pojo.AddMap;
import pojo.Location;

import static io.restassured.RestAssured.*;

import java.util.ArrayList;

public class GoogleMap {
	
	@Test
	public void addplace()
	{
		
		AddMap am =new AddMap();
	    am.setAccuracy(50);
	    am.setName("Vishwajit Mohite");
	    am.setAddress("KOlhapur-MH-IN");
	    am.setPhone_number("(+91) 983 893 3937");
	    am.setWebsite("http://google.com");
	    am.setLanguage("Marathi-MH-IN");
	    ArrayList<String> a =new ArrayList<String>();
	    a.add("shoe park");
	    a.add("shop");
	    
	    am.setTypes(a);
	    Location l =new Location();
	    l.setLat(-38.383494);
	    l.setLng(33.427362);
	    
	    am.setLocation(l);
	    
	   RequestSpecification req= new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").addHeader("key", "qaclick123").setContentType(ContentType.JSON).build();
	   ResponseSpecification ressep =new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
	   
		//RestAssured.baseURI= "https://rahulshettyacademy.com";
		RequestSpecification res=	given().spec(req)
		.body(am);
		
		Response response =res.when().post("/maps/api/place/add/json")
		.then().spec(ressep).extract().response();
		
		String Resp = response.asString();
		
	
	System.out.println(Resp);
		
		
	}

}
