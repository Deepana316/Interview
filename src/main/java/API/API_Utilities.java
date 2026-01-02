package API;

//import com.github.dockerjava.transport.DockerHttpClient.Response;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class API_Utilities {

	
	public static Response getEmployee() {
        return RestAssured
                .given()
                .baseUri("https://reqres.in/api/users/2")
                .get();
    }
	
	}

	
	

