package apiCourse;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.internal.annotations.DataProviderAnnotation;

import files.LabPayload;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

public class DynamicJson {
	
	@Test(dataProvider = "bookdata")
	public void addBook(String isbn,String aisle)
	{
		RestAssured.baseURI="https://rahulshettyacademy.com";
		String resp =given().log().all().header("Content-Type","application/json")
		.body(LabPayload.addBookpayload(isbn,aisle))
		//body(   return new String(Files.readAllBytes(Paths.get(path)));("C:\\Users\\rahul\\Documents\\Addbookdetails.json")).
		.when().post("/Library/Addbook.php")
		.then().log().all().statusCode(200)
		.extract().response().asString();
		
		
		System.out.println("Response:" +resp );
		JsonPath js = new JsonPath(resp);
		String id=js.get("ID");
		System.out.println(id);
		
		String deletResp =given().header("Content-Type","application/json")
		.body(LabPayload.deletePayLoad(id))
		.when().delete("/Library/DeleteBook.php")
		.then().log().all().statusCode(200)
		.extract().response().asString();
		
		JsonPath js1 = new JsonPath(deletResp);
		System.out.println("Delete Message: "+js1.getString("msg"));
	
				
	}
	
	@DataProvider(name="bookdata")
	public Object[][] getData()
	{
		return new Object[][] {{"vbm","005"},{"rvm","006"},{"svm","007"}};
	}

}
