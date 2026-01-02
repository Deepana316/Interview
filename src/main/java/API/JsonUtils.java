
	package API;

	import com.fasterxml.jackson.databind.ObjectMapper;
	import java.io.InputStream;
	import java.util.Map;

	public class JsonUtils {

		 public static Map<String, String> readEmployeeData() {
		        try {
		            ObjectMapper mapper = new ObjectMapper();

		            InputStream is = JsonUtils.class
		                    .getClassLoader()
		                    .getResourceAsStream("test-data/employee.json");

		            if (is == null) {
		                throw new RuntimeException("employee.json not found in resources");
		            }

		            return mapper.readValue(is, Map.class);

		        } catch (Exception e) {
		            throw new RuntimeException("Failed to read employee.json", e);
		        }
		    }
	}


