package baseApi;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import reader.PropertyReader;

public class BaseApi {

	private static RequestSpecification requestSpec;
	
	public static void setRequestSpec() {
		 requestSpec= RestAssured
				           .given()
				           .baseUri(PropertyReader.getProperty("BASE_URI"))
				           .log()
				           .all();
	}
}
