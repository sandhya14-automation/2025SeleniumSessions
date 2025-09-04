package seleniumAssignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipkartProductsSearch {
	
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(4000);
		driver.manage().window().maximize();
		
		By searchLocator = By.xpath("//input[@class='Pke_EE']");
	
		//By suggestionsLocator = By.xpath("//div[@class='YGcVZO _2VHNef']/span");
		By suggestionsLocator = By.xpath("//a[@class='oleBil']/div[2]");
		clickElementDoSearch(searchLocator, "macbook", suggestionsLocator, "macbook pro");
	}
	
	public static void clickElementDoSearch(By searchLocator, String searchKeys, By suggestionsLocator, String suggestionValue) throws InterruptedException {
		driver.findElement(searchLocator).sendKeys(searchKeys);
		Thread.sleep(4000);
		List<WebElement> suggestionList = driver.findElements(suggestionsLocator);
		System.out.println(suggestionList.size());
		for(WebElement e: suggestionList) {
			String suggestionText = e.getText();
			if(suggestionText.contains(suggestionValue)) {
				e.click();
				break;
			}
		}
		
	}

}

