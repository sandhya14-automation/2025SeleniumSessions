package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticWebTable {
	
	static WebDriver driver;

	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		driver.get("https://www.w3schools.com/html/html_tables.asp");
		
		//*[@id="customers"]
		//*[@id="customers"]/tbody/tr[2]
		//*[@id="customers"]/tbody/tr[3]
		//*[@id="customers"]/tbody/tr[4]
		//*[@id="customers"]/tbody/tr[5]
		//*[@id="customers"]/tbody/tr[6]
		//*[@id="customers"]/tbody/tr[7]
		//here column same row differs for 1st column
		//table[@id="customers"]/tbody/tr[2]/td[1]
		getTableData(1);
		
	}
	
	public static void getTableData(int columnNumber) {
		String beforeXpath = "//table[@id='customers']/tbody/tr[";
		String afterXpath = "]/td["+columnNumber+"]";
		int rowCount = driver.findElements(By.xpath("//table[@id='customers']/tbody/tr")).size();
		for(int row =2; row<=rowCount; row++) {
			String xpath = beforeXpath + row + afterXpath;
			String text = driver.findElement(By.xpath(xpath)).getText();
			System.out.println(text);
			
		}
	}

}
