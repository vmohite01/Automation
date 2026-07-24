package apiCourse;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import pojo.API;
import pojo.GetResponse;
import pojo.WebAutomation;

import static io.restassured.RestAssured.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class OktaToken {
	
	@Test
	public void oktaTokenAPI()
	{
		String tokenResp=given().formParam("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
		.formParam("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
		.formParam("grant_type", "client_credentials")
		.formParam("scope", "trust")
		.when().post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token")
		.then().log().all().assertThat().statusCode(200)
		.extract().response().asString();
		
		JsonPath js=new JsonPath(tokenResp);
		String access_token1=js.get("access_token");
		
		System.out.println(access_token1);
		
		GetResponse gc = given().queryParam("access_token", access_token1)
		.when().get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").as(GetResponse.class);
		
		System.out.println(gc.getLinkedIn());
		System.out.println(gc.getInstructor());
		System.out.println(gc.getCourses().getApi().get(1).getCourseTitle());
		
		String [] webCourse= {"Selenium Webdriver Java","Cypress","Protractor"};
		
		List<API> apicOURSES =gc.getCourses().getApi();
		for(int i =0 ; i< apicOURSES.size();i++)
		{
		String coursename=	apicOURSES.get(i).getCourseTitle();
		System.out.println(coursename);
		
			if(apicOURSES.get(i).getCourseTitle().equalsIgnoreCase("SoapUI Webservices testing"))
			{
				System.out.println(apicOURSES.get(i).getPrice());
				
			}
			
			//get the course of web automation
			List<WebAutomation> webcourse=gc.getCourses().getWebAutomation();
			System.out.println(webcourse);
			for(int j=0; j<webcourse.size(); j++)
			{
				;
			System.out.println(webcourse.get(j).getCourseTitle());
			}
			
			ArrayList<String> a=new ArrayList<String>();
			
			for(int k=0 ; k <webcourse.size();k++ )
			{
				a.add(webcourse.get(k).getCourseTitle());
			}
		
			List<String> expected = Arrays.asList(webCourse);
			Assert.assertTrue(a.equals(expected));
			
		}
		
	}

}
