package apiCourse;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

import files.layload;
import io.restassured.path.json.JsonPath;

public class SumValidation {
	
	@Test
	public void sumValidation()
	{
		
		int totalAmount=0;
		JsonPath js1 =new JsonPath(layload.studyPlayload());
		
		int nuberOfCourses=js1.get("courses.size()");
		for (int i=0;  i< nuberOfCourses ;i++)
		{
			int priceOfCourse =js1.get("courses["+i+"].price");
			int copiesOfCourse =js1.get("courses["+i+"].copies");
			int amount= priceOfCourse*copiesOfCourse;
						
			System.out.println(amount);
			totalAmount=totalAmount+amount;
			
			
		}
		System.out.println(totalAmount);
		
	int purchase=js1.get("dashboard.purchaseAmount");
	System.out.println(purchase);
    assertEquals(totalAmount, purchase);
		
	}

}
