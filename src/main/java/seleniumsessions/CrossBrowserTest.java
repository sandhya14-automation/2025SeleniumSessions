package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class CrossBrowserTest {

	static WebDriver driver; //default value of driver is null, as interface is non-primitive.
	
	public static void main(String[] args) { //S --> S

		String browser = "chrome";
		
		switch (browser.toLowerCase().trim()) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
		case "safari":
			driver = new SafariDriver();
			break;
		default:
			System.out.println("plz pass the right browser name..." + browser);
			throw new BrowserException("====INVLAID BROWSER===="); //here if we write break it will go to line 36 and throws null pointer exception,
			//that's why we used our own custom exception here. Switch will terminate once it hits throw that's why throw and break won't be together.
		}
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		String title = driver.getTitle();
		System.out.println("Page title : "+ title);
		
		if(title.equals("Account Login")) {
			System.out.println("title is correct --- PASS");
		}
		else {
			System.out.println("title is incorrect --- FAIL");
		}
		
		
		String pageUrl = driver.getCurrentUrl();
		System.out.println("Page url : "+ pageUrl);
		
		if(pageUrl.contains("route=account/login")) {
			System.out.println("url is correct --- PASS");
		}
		else {
			System.out.println("url is incorrect --- FAIL");
		}
		
		driver.quit();

	}

}
