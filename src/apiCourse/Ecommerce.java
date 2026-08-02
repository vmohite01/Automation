package apiCourse;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import pojo.OrderDetails;
import pojo.TokenForEcom;
import pojo.TokenResponse;

public class Ecommerce {
	
	@Test
	public void eCommerceFlow()
	{
	TokenForEcom t =new TokenForEcom();
	t.setUserEmail("vishwajitbmohite@gmail.com");
	t.setUserPassword("Mohite@173");
	TokenResponse tr = new TokenResponse(); 
	
		
	RequestSpecification	Req = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").setContentType(ContentType.JSON).build();
	
	RequestSpecification  reqLogin = given().spec(Req).body(t);
	
	tr  =reqLogin.when().post("/api/ecom/auth/login")
		.then().assertThat().statusCode(200)
		.extract().response().as(TokenResponse.class);
	
	System.out.println(tr.getToken());
	String token =tr.getToken();
	System.out.println(tr.getUserId());
	String userId =tr.getUserId();
		
	
		
   RequestSpecification	addProduct = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").addHeader("Authorization",token).build();
	
		String resAddProduct = given().spec(addProduct).formParam("productName", "Clothhes").formParam("productAddedBy", userId)
		.formParam("productCategory", "fashion").formParam("productSubCategory", "Shirt")
		.formParam("productPrice", "11500").formParam("productDescription", "Addias Originals")
		.formParam("productFor", "Kids")
		.multiPart("productImage",new File("C:\\Users\\vishw\\OneDrive\\Desktop\\ReeyanshVari.jpeg"))
		.when().post("/api/ecom/product/add-product")
		.then().extract().response().asString();
		
			JsonPath js =new JsonPath(resAddProduct);
		String  productId = js.get("productId");
		String message =js.get("message");
		
		System.out.println("Message: "+ message);
		
		//create order
		
		OrderDetails od =new OrderDetails();
		
		od.setCountry("India");
		od.setProductOrderedId(productId);
		
		List<OrderDetails> orderDetailsList = new ArrayList<OrderDetails>();
		orderDetailsList.add(od);
		
	RequestSpecification	createOrderReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
			.setContentType(ContentType.JSON).addHeader("Authorization",token).build();
	
	String  placeOrderResp =  given().log().all().spec(createOrderReq).body(orderDetailsList)
	.when().post("/api/ecom/order/create-order")
	.then().extract().response().asString();
	System.out.println(placeOrderResp);
	
	//delete order
	RequestSpecification	deleteOrderReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
			.addHeader("Authorization",token).build();
	
	
	given().log().all().spec(deleteOrderReq)
	.when().delete("/api/ecom/product/delete-product/"+productId+"")
	.then().log().all().extract().response().asString();
	
	
		
		
		
		
	
	}

}
