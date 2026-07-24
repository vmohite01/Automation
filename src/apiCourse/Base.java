package apiCourse;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import files.layload;

public class Base {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		//Given
		//When
		//Then
		RestAssured.baseURI= "https://rahulshettyacademy.com";
		String response =given().queryParam("key", "qaclick123").header("Content-Type","application/json")
		.body(layload.addPlace()).when().post("/maps/api/place/add/json")
		.then().assertThat().statusCode(200).body("scope", equalTo("APP"))
		.header("server", "Apache/2.4.52 (Ubuntu)").extract().response().asString();
		
		System.out.println(response);
		
		JsonPath js=new JsonPath(response);
		String placeId=js.get("place_id");
		System.out.println(placeId);
		
		String updateMsg=given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
		.body("{\r\n"
				+ "\"place_id\":\""+placeId+"\",\r\n"
				+ "\"address\":\"70 winter walk, USA\",\r\n"
				+ "\"key\":\"qaclick123\"\r\n"
				+ "}").when().post("/maps/api/place/update/json")
		.then().log().all().assertThat().statusCode(200).extract().response().asString();
		
		//System.out.println(updateMsg);
		String Get =given().log().all().queryParam("place_id", placeId).queryParam("key", "qaclick123")
		.when().get().then().log().all().extract().response().asString();
		
		JsonPath js1=new JsonPath(Get);
		
		String NewAdd=js1.get("address");
		System.out.println(NewAdd);
		
	}

}
