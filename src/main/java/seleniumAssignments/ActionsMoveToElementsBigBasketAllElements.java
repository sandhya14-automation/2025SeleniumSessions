package seleniumAssignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsMoveToElementsBigBasketAllElements {
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get("https://www.bigbasket.com/");
		Thread.sleep(1000);

		By menuLevel1 = By.xpath("(//span[text()='Shop by'])[2]");
		By menuLevel2 = By.xpath(
				"(//div[contains(@class,'CategoryMenu')]//ul[contains(@class,'bg-darkOnyx-800 text-silverSurfer-100')])[2]/li");
		By menuLevel3 = By.xpath(
				"(//div[contains(@class,'CategoryMenu')]//ul[contains(@class,'bg-silverSurfer-200 text-darkOnyx-800')])[2]/li");
		By menuLevel4 = By.xpath(
				"(//div[contains(@class,'CategoryMenu')]//ul[contains(@class,'bg-white text-darkOnyx-800')])[2]/li");

		driver.findElement(menuLevel1).click();
		Thread.sleep(2000);

		// Iterate menu list number 2
		int menuLevel2ListSize = menuLevelSize(menuLevel2);
		System.out.println("Menu Level 2 List Size: " + menuLevel2ListSize);
		for (int i = 0; i <= menuLevel2ListSize - 1; i++) {
			String text = menuLevelListElement(menuLevel2, i);
			System.out.println("Menu Level 2 List Name: " + "#####" + text + "#####");

			// Iterate menu list number 3
			int menuLevel3ListSize = menuLevelSize(menuLevel3);
			System.out.println("Menu Level 3 List Size: " + menuLevel3ListSize);
			for (int j = 0; j <= menuLevel3ListSize - 1; j++) {
				String text1 = menuLevelListElement(menuLevel3, j);
				System.out.println("Menu Level 3 List Name: " + "*****" + text1 + "*****");

				// Iterate menu list number 4
				int menuLevel4ListSize = menuLevelSize(menuLevel4);
				System.out.println("Menu Level 4 List Size: " + menuLevel4ListSize);
				for (int k = 0; k <= menuLevel4ListSize - 1; k++) {
					//menuLevel4ListElement(menuLevel4, k);
					String text2 = menuLevelListElement(menuLevel4, k);
					System.out.println(text2);
				}
			}
		}
	}

	public static int menuLevelSize(By locator) {
		List<WebElement> menuLevelList = driver.findElements(locator);
		return menuLevelList.size();
	}

	public static String menuLevelListElement(By locator, int index) {
		Actions act = new Actions(driver);
		List<WebElement> menuLevelList = driver.findElements(locator);
		WebElement textEl = menuLevelList.get(index);
		String text = textEl.getText();
		act.moveToElement(textEl).perform();
		return text;
	}

	/*public static void menuLevel4ListElement(By locator, int index) {
		List<WebElement> menuLevelList = driver.findElements(locator);
		WebElement textEl = menuLevelList.get(index);
		String text = textEl.getText();
		System.out.println(text);
	}*/

}
