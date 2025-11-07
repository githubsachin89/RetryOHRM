package pageLayer;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import BaseLayer.BaseClass;

public class OrangeLogin extends BaseClass{
	@FindBy(xpath="//input[@name='username']")
	private WebElement uname;
	
	@FindBy(xpath="//input[@name='password']")
	private WebElement pass;
		
	@FindBy(xpath="//button[text()=' Login ']")
	private WebElement loginButton;
	
	public OrangeLogin()
	{
		PageFactory.initElements(driver, this);
	}
		
	public void user_enter_valid_as_uname_and_as_pass(String username, String password) {
	    element.sendKeys(uname, username);
	    element.sendKeys(pass, password);
	}
	
	public void user_click_on_login_button() {
	    element.click(loginButton);
	}
	
	public void user_validate_homepage() {
		System.out.println(webdriver.getTitle());
		System.out.println(webdriver.getCurrentUrl());
	}

}
