package seleniumAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import seleniumsessions.BrowserUtil;
import seleniumsessions.ElementUtil;
import seleniumsessions.VerificationUtil;

public class OpenCartLoginPageTest {

	public static void main(String[] args) {
		
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.initUtil("chrome");
		
		br.launchUrl("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		String title = br.getPageTitle();
		System.out.println("Page Title: " + title);
		VerificationUtil.verifyEquals(title, "Account Login");
		
		String appUrl = br.getPageUrl();
		VerificationUtil.verifyContains(appUrl, "route=account/login");
		
		
		
		By email = By.id("input-email");
		By password = By.id("input-password");
		
		ElementUtil eleUtil = new ElementUtil(driver);
		eleUtil.doSendKeys(email, "naveen@open.com");
		eleUtil.doSendKeys(password, "naveen@123");
		
		br.quitBrowser();

	}

}
