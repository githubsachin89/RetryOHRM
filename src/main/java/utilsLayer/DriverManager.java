package utilsLayer;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

public class DriverManager {
	public static ThreadLocal<WebDriver> td=new ThreadLocal<WebDriver>();

	private DriverManager()
	{
	}
	
	public static DriverManager getInstance()
	{
		return new DriverManager();
	}
	
	public void setDriver(String driverName) 
	{
		WebDriver driver=null;
		if(driverName.equalsIgnoreCase("Chrome"))
		{
			driver=new ChromeDriver();
		}
		else if(driverName.equalsIgnoreCase("Edge"))
		{
			System.setProperty("webdriver.edge.driver",System.getProperty("user.dir")+"\\AllWebDrivers\\msedgedriver.exe");
			driver=new EdgeDriver();
		}
		else if(driverName.equalsIgnoreCase("incognito"))
		{
			driver=new ChromeDriver(new ChromeOptions().addArguments("--incognito"));
		}
		else if(driverName.equalsIgnoreCase("headless"))
		{
			driver=new ChromeDriver(new ChromeOptions().addArguments("--headless"));
		}
		else if(driverName.equalsIgnoreCase("disable-notification"))
		{
			driver=new ChromeDriver(new ChromeOptions().addArguments("--disable-notification"));
		}
		else if(driverName.equalsIgnoreCase("SSL Certificate"))
		{
			ChromeOptions opt=new ChromeOptions();
			opt.setAcceptInsecureCerts(true);
			driver=new ChromeDriver(opt);
			
		}
		else
		{
			throw new IllegalArgumentException("DriverName is invalid");
		}
		td.set(driver);
	}
	
	public static WebDriver getDriver()
	{
		return td.get();
	}

	
}
