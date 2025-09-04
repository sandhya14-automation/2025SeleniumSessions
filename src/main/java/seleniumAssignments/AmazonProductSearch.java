package seleniumAssignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonProductSearch {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get("https://www.amazon.com/");
		driver.manage().window().maximize();
		Thread.sleep(4000);

		By searchLocator = By.id("twotabsearchtextbox");
		// div[@class='left-pane-results-container']//div[@class='s-suggestion
		// s-suggestion-ellipsis-direction']/span");
		By suggestionsLocator = By.xpath(
				"//div[@id='sac-autocomplete-results-container']//div[@class='s-suggestion s-suggestion-ellipsis-direction']/span");
		clickElementDoSearch(searchLocator, "apple macbook", suggestionsLocator, "charger");
	}

	public static void clickElementDoSearch(By searchLocator, String searchKeys, By suggestionsLocator,
			String suggestionValue) throws InterruptedException {
		driver.findElement(searchLocator).sendKeys(searchKeys);
		Thread.sleep(4000);
		List<WebElement> suggestionList = driver.findElements(suggestionsLocator);
		System.out.println(suggestionList.size());
		for (WebElement e : suggestionList) {
			String suggestionText = e.getText();

			if (suggestionText.equals(suggestionValue)) {
				e.click();
				break;
			} //else {
				//System.out.println("Text does not contain suggested value");
			//}
		}
	}

}
