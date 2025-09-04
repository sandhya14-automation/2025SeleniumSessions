package seleniumAssignments;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import seleniumsessions.BrowserUtil;
import seleniumsessions.ElementUtil;

public class OpenCartRegistrationPage {	
	
	public static void main(String[] args) {
						
				BrowserUtil br = new BrowserUtil();
				WebDriver driver = br.initUtil("chrome");
				
				br.launchUrl("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
				String title = br.getPageTitle();
				System.out.println("Page Title: " + title);
				
				By firstName = By.id("input-firstname");
				By lastName = By.id("input-lastname");
				By email = By.id("input-email");
				By telephone = By.id("input-telephone");
				By password = By.id("input-password");
				By passwordConfirm = By.id("input-confirm");
				
				
				ElementUtil eleUtil = new ElementUtil(driver);
				eleUtil.doSendKeys(firstName, "Sandhya");
				eleUtil.doSendKeys(lastName, "Rani");
				eleUtil.doSendKeys(email, "naveen@open.com");
				eleUtil.doSendKeys(telephone, "123456789");
				eleUtil.doSendKeys(password, "naveen@123");
				eleUtil.doSendKeys(passwordConfirm, "test123");
							
				br.quitBrowser();

	}

}
