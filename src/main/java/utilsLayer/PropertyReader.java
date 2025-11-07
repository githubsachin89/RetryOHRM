package utilsLayer;

import java.io.FileInputStream;
import java.util.Properties;

public class PropertyReader {

	private static Properties prop = new Properties();

	static {

		try {

			prop.load(new FileInputStream(
					System.getProperty("user.dir") + "\\src\\main\\java\\Config\\config.properties"));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static String getProperty(String key) {
		return prop.getProperty(key);
	}

}
