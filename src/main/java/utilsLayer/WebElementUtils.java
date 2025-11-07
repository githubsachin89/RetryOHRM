package utilsLayer;

import org.openqa.selenium.WebElement;

import IHelper.IWebElement;

public class WebElementUtils implements IWebElement {

	private WaitUtils wait = new WaitUtils();
	@Override
	public void click(WebElement wb) {
	 wait.elementToBeClickable(wb).click();
	}

	@Override
	public void sendKeys(WebElement wb, String value) {
		wait.visibilityOf(wb).sendKeys(value);
		
	}

	
}
