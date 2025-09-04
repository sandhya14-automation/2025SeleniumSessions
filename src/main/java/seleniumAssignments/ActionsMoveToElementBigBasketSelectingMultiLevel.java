package seleniumAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class ActionsMoveToElementBigBasketSelectingMultiLevel {
	
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.get("https://www.bigbasket.com/");
		//driver.manage().window().maximize();
		Thread.sleep(2000);
		
		//Here we have to do 2 clicks and 2 mouse overs.
		
		By menuLevel1 = By.xpath("(//span[text()='Shop by'])[2]");
		By menuLevel2 = By.linkText("Beauty & Hygiene");
		By menuLevel3 = By.linkText("Skin Care");
		By menuLevel4 = By.linkText("Body Care");
		
		//Actions act = new Actions(driver);
		
		//driver.findElement(menuLevel1).click(); //1st click, we don't need action class for this.
		
		
		/*act.moveToElement(driver.findElement(menuLevel2)).perform(); //1st mouse over - we use action class to mouse over
		Thread.sleep(2000);
		
		act.moveToElement(driver.findElement(menuLevel3)).perform(); //2nd mouse over - we use action class to mouse over
		Thread.sleep(2000);
		
		//driver.findElement(menuLevel4).click(); //2nd click, we don't need action class for this.
		Thread.sleep(2000);*/
		
		/*ElementUtil object = new ElementUtil(driver); //calling this class from another package so created object as that class is not static
		object.doClick(menuLevel1);
		Thread.sleep(2000);
		mouseOverTheElement(menuLevel2);
		Thread.sleep(2000);
		mouseOverTheElement(menuLevel3);
		Thread.sleep(2000);
		object.doClick(menuLevel4);
		object.menuSubMenuHandlingLevel4(menuLevel1, menuLevel2, menuLevel3, menuLevel4, "click");*/
		
		menuSubMenuHandlingLevel4(menuLevel1, menuLevel2, menuLevel3, menuLevel4);
		
	
	}
	
	//This is a bad practice to create object in the method.
	/*public static void mouseOverAnElement(By locator) {
		Actions act = new Actions(driver);
		ElementUtil object = new ElementUtil(driver);
		act.moveToElement(object.getElement(locator)).perform();		
	}*/
	

	public static void menuSubMenuHandlingLevel4(By menuLevel1, By menuLevel2, By menuLevel3, By menuLevel4) throws InterruptedException {
		Actions act = new Actions(driver);
		getElement(menuLevel1).click();
		Thread.sleep(1000);
		act.moveToElement(getElement(menuLevel2)).perform();
		Thread.sleep(1000);
		act.moveToElement(getElement(menuLevel3)).perform();
		Thread.sleep(1000);
		getElement(menuLevel4).click();	
	}
	
	public static WebElement getElement(By locator) {
		 return driver.findElement(locator);	
	}
	
}
