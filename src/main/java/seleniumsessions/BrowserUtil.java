package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserUtil {
	
	WebDriver driver; //default value of non-primitive driver is null as it is WebDriver interface variable. 
	//Whenever we use WebDriver we should not use static methods.
	
	public WebDriver initUtil(String browserName) {
		System.out.println("Browser name: " + browserName);
		switch (browserName.trim().toLowerCase()) {
		case "chrome": {
			driver = new ChromeDriver(); //now driver's session id is created with this line, here child class object is referred by Parent's reference variable.
			//This is called Top Casting.
			System.out.println("Launch Chrome browser");
			break;
		}
		case "firefox": {
			driver = new FirefoxDriver();
			System.out.println("Launch Firefox browser");
			break;
		}
		case "edge": {
			driver = new EdgeDriver();
			System.out.println("Launch Edge browser");
			break;
		}
		default:
			//throw new IllegalArgumentException("Unexpected value: " + browser);
			System.out.println("Please pass the right browser: " + browserName);
			throw new BrowserException("===invalid browser===");
		}
		
		return driver;
	}
	
	//creating own generic method on top of selenium get method
	public void launchUrl(String url) { 
		System.out.println("Launch URL: "+ url);
		
		if(url==null) {
			throw new BrowserException("===invalid url; url cannot be null===");
		}
		
		if(url.indexOf("http") !=0) { //if http is not available in the String it will give you -1, or http is written in wrong index also this works.
			throw new BrowserException("===invalid app url; http(s) is missing===");
		}
		
		driver.get(url);
	}
	
	public String getPageTitle() {
		return driver.getTitle();
	}
	
	public String getPageUrl() {
		return driver.getCurrentUrl();
	}
	
	public void closeBrowser() {
		driver.close();
	}
	
	public void quitBrowser() {
		driver.quit();
	}
	
}
