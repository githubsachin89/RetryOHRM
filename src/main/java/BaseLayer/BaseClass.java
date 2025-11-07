package BaseLayer;

import org.openqa.selenium.WebDriver;

import utilsLayer.DriverManager;
import utilsLayer.WebDriverUtils;
import utilsLayer.WebElementUtils;

public class BaseClass {
	protected WebDriver driver;
	protected WebElementUtils element;
	protected WebDriverUtils webdriver;
	public BaseClass() 
	{
		driver=DriverManager.getInstance().getDriver();
		element=new WebElementUtils();
		webdriver=new WebDriverUtils();
		
	}

}
