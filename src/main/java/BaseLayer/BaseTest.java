package BaseLayer;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import utilsLayer.DriverManager;
import utilsLayer.PropertyReader;
import utilsLayer.WebDriverUtils;

public class BaseTest {

	public static void setup(String driverName) {
		DriverManager.getInstance().setDriver(driverName);
		WebDriverUtils webUtils=new WebDriverUtils();
		
		webUtils.get(PropertyReader.getProperty("URL"));
		webUtils.implicitlyWait(Duration.ofSeconds(30));
		webUtils.pageLoadTimeout(Duration.ofSeconds(30));
		webUtils.maximize();
		
	}
	
	public static void tearDown()
	{
		new WebDriverUtils().quit();
	}

}
