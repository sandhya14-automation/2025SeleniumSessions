package seleniumsessions;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTableConcept {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get("https://selectorshub.com/xpath-practice-page/");
		Thread.sleep(6000);
		// driver.manage().window().maximize();

		// we have to select the checkbox next to the username in Users table
		selectUser("Joe.Root");
		selectUser("Garry.White");

		List<String> list = getUserInfoList("Joe.Root");
		System.out.println(list);

		List<String> list1 = getUserInfoList("Kevin.Mathews");
		System.out.println(list1);
	}

	// *** generic method for selecting the checkbox next to the username in Users
	// table ***
	public static void selectUser(String username) {

		driver.findElement(
				By.xpath("//a[text()='" + username + "']/parent::td/preceding-sibling::td/input[@type='checkbox']"))
				.click();

	}

	// *** generic method for getting user's info which is on the right hand side of
	// the username ***
	public static List<String> getUserInfoList(String username) {

		List<WebElement> userInfoList = driver
				.findElements(By.xpath("//a[text()='" + username + "']/parent::td/following-sibling::td"));
		System.out.println(userInfoList.size());
		List<String> infoList = new ArrayList<String>();// default PC=0

		for (WebElement e : userInfoList) {
			String text = e.getText();
			System.out.println(text);
			infoList.add(text);// PC gets increased
		}

		return infoList;
	}
}
