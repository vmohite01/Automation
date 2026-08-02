package files;

public class LabPayload {
	
	public static  String addBookpayload(String isbn, String aisle)
	{
		
		return "{\r\n"
				+ "\"name\":\"Learn Appium Automation with Java\",\r\n"
				+ "\"isbn\":\""+isbn+"\",\r\n"
				+ "\"aisle\":\""+aisle+"\",\r\n"
				+ "\"author\":\"John foer\"\r\n"
				+ "}";
	}
	
	public static String deletePayLoad(String id)
	{
		return "{\r\n"
				+ "    \"ID\": \""+id+"\"\r\n"
				+ "}";
		
	}
	public static String deletePayLoad1(String id)
	{
		return "{\r\n"
				+ "    \"ID\": \""+id+"\"\r\n"
				+ "}";
		
	}

	

}
