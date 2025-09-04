package seleniumAssignments;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FacebookDropDown {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		Thread.sleep(4000);

		// Click on Create New Account Button link
		driver.findElement(By.xpath("//a[text()='Create new account']")).click();

		// Locators
		By birthMonthLocatorSelect = By.id("month"); // for select class we have to point to the select tag elements to
														// get the right number of options in the drop down.
		By birthMonthLocator = By.xpath("//select[@id='month']/option"); // for without select class we have to point to
																			// the option to get the right number of
																			// options in the drop down.
		By birthDayLocatorSelect = By.id("day");
		By birthDayLocator = By.xpath("//select[@id='day']/option");
		By birthYearLocatorSelect = By.id("year");
		By birthYearLocator = By.xpath("//select[@id='year']/option");

		// Create WebElements as Select constructor only takes WebElement
		/*
		 * WebElement birthMonthEle = driver.findElement(birthMonthLocator); WebElement
		 * birthDayEle = driver.findElement(birthDayLocator); WebElement birthYearEle =
		 * driver.findElement(birthYearLocator);
		 */

		// Use Select Class
		/*
		 * Select selectMonth = new Select(birthMonthEle); Select selectDay = new
		 * Select(birthDayEle); Select selectYear = new Select(birthYearEle);
		 */

		// Rough draft:
		/*
		 * List<WebElement> optionsList = selectMonth.getOptions();
		 * System.out.println(optionsList.size()); for(WebElement e: optionsList) {
		 * String text = e.getText(); if(text.contains("Mar")) { e.click(); break; }
		 * else { System.out.println("Given month is not displayed"); } }
		 */

		// selectMonth.selectByIndex(7);
		// selectDay.selectByIndex(14);
		// selectYear.selectByVisibleText("1947");

		// Generic calls
		WebElement month = doClickDropDownElementByIndex(birthMonthLocatorSelect, 7);
		WebElement day = doClickDropDownElementByIndex(birthDayLocatorSelect, 14);
		WebElement year = doClickDropDownElementByVisibleText(birthYearLocatorSelect, "1947");
		System.out.println("Selected month, day and year: " + month.getText() + " " + day.getText() + " " + year.getText());

		List<String> monthOptionsList = getDropDownOptionsList(birthMonthLocator);
		System.out.println("Month Count:" + getDropDownCount(birthMonthLocatorSelect));
		boolean monthresult = verifyDropDownCount(birthMonthLocatorSelect, 12);
		System.out.println("Month Count validation: " + monthresult);
		System.out.println("Month Options List: " + monthOptionsList);
		List<String> monthOptionsListWithSelectClass = getDropDownOptionsListWithSelectClass(birthMonthLocatorSelect);
		System.out.println("Month Options List with Select Class: " + monthOptionsListWithSelectClass);

		List<String> dayOptionsList = getDropDownOptionsList(birthDayLocator);
		System.out.println("Day Count:" + getDropDownCount(birthDayLocatorSelect));
		boolean dayresult = verifyDropDownCount(birthDayLocatorSelect, 31);
		System.out.println("Day Count validation: " + dayresult);
		System.out.println("Day Options List: " + dayOptionsList);
		List<String> dayOptionsListWithSelectClass = getDropDownOptionsListWithSelectClass(birthDayLocatorSelect);
		System.out.println("Day Options List with Select Class: " + dayOptionsListWithSelectClass);

		List<String> yearOptionsList = getDropDownOptionsList(birthYearLocator);
		System.out.println("Year Count:" + getDropDownCount(birthYearLocatorSelect));
		boolean yearresult = verifyDropDownCount(birthYearLocatorSelect, 121);
		System.out.println("Year Count validation: " + yearresult);
		System.out.println("Year Options List: " + yearOptionsList);
		List<String> yearOptionsListWithSelectClass = getDropDownOptionsListWithSelectClass(birthYearLocatorSelect);
		System.out.println("Year Options List with Select Class: " + yearOptionsListWithSelectClass);

	}

	public static WebElement doClickDropDownElementByIndex(By locator, int index) {
		Select select = new Select(getElement(locator));
		select.selectByIndex(index);
		return select.getFirstSelectedOption();

	}

	public static WebElement doClickDropDownElementByValue(By locator, String value) {
		Select select = new Select(getElement(locator));
		select.selectByValue(value);
		return select.getFirstSelectedOption();
	}

	public static WebElement doClickDropDownElementByVisibleText(By locator, String text) {
		Select select = new Select(getElement(locator));
		select.selectByVisibleText(text);
		return select.getFirstSelectedOption();
	}

	public static List<String> getDropDownOptionsListWithSelectClass(By locator) {
		Select select = new Select(getElement(locator));
		List<WebElement> optionsList = select.getOptions();
		System.out.println("Options list size using Select Class: " + optionsList.size());
		List<String> list = new ArrayList<String>();
		for (WebElement e : optionsList) {
			String text = e.getText();
			list.add(text);
		}
		return list;
	}

	public static List<String> getDropDownOptionsList(By locator) {
		List<WebElement> optionsList = driver.findElements(locator);
		System.out.println("Options list size without using Select Class: " + optionsList.size());
		List<String> list = new ArrayList<String>();
		for (WebElement e : optionsList) {
			String text = e.getText();
			list.add(text);
		}
		return list;
	}

	public static int getDropDownCount(By locator) {
		Select select = new Select(getElement(locator));
		return select.getOptions().size();
	}

	public static boolean verifyDropDownCount(By locator, int size) {
		if (getDropDownCount(locator) == size) {
			System.out.println("PASS");
			return true;
		} else {
			System.out.println("FAIL");
			return false;
		}
	}

	public static WebElement getElement(By locator) {
		return driver.findElement(locator);

	}

}
