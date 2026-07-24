package apiCourse;

import files.layload;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class ComplecatedJson {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	JsonPath js= new JsonPath(layload.studyPlayload());
	//1. Print No of courses returned by API
	int nuberOfCourses=js.get("courses.size()");
	
	System.out.println(nuberOfCourses);

	//2.Print Purchase Amount
	
	int TotalAmount=js.getInt("dashboard.purchaseAmount");
	System.out.println(TotalAmount);

	//3. Print Title of the first course
	String coursesName=js.get("courses[0].title");
	System.out.println(coursesName);
	

	//4. Print All course titles and their respective Prices
	
	for(int i=0 ;i < nuberOfCourses; i++)
	{
		String titleOfCourse =js.get("courses["+i+"].title");
		System.out.println(titleOfCourse);
		if(titleOfCourse.equalsIgnoreCase("RPA"))
		{
			int noOfcopies =js.get("courses["+i+"].copies");
			System.out.println("RPA No of copies are: "+noOfcopies);
			break;
		}
	
		int priceOfCourse =js.get("courses["+i+"].price");
		System.out.println("Price of course: "+priceOfCourse);
	

	//5. Print no of copies sold by RPA Course
	
	
	

	//6. Verify if Sum of all Course prices matches with Purchase Amount
	
	
	
	}

}
}
