package org.step;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BaseClass1 {
	public static WebDriver driver;

	public static void browserSetup()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();

	}

	public static void url(String url) {
		driver.get(url);
	}
     
	public static void browserSetup(String url) {

		driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();

	}

	// FIND ELEMENT//

	public static WebElement findId(String id) {
		WebElement element = driver.findElement(By.id(id));
		return element;
	}

	public static WebElement findName(String name) {
		WebElement element1 = driver.findElement(By.name(name));
		return element1;

	}

	public static WebElement findClassname(String name) {
		WebElement e = driver.findElement(By.className(name));
		return e;
	}

	public static WebElement findXpath(String xpath) {
		WebElement element2 = driver.findElement(By.xpath(xpath));
		return element2;
	}
	
	public static List<WebElement> findTagname(String name) 
	{
		List<WebElement> elements = driver.findElements(By.tagName(name));
		return elements;
	}

	// SENDKEYS//

	public static void sendkeys(WebElement element, String value) {
		element.sendKeys(value);
	}

	public static void sendKeys1(WebElement element, String value) {
		element.sendKeys(value, Keys.ENTER);

	}

	// TEXT AND ATTRIBUTES//

	public static String getText(WebElement element) {
		String s = element.getText();
		return s;

	}

	public static String getAttribute( WebElement element) {
		
		@Nullable
		String attribute = element.getAttribute("value");
		return attribute;
	}

	// WEBELEMENT AND WEBDRIVER//

	public static String getitle(WebDriver driver) {
		String title = driver.getTitle();
		return title;
	}

	public static void click(WebElement element) {
		element.click();
	}

	public static void clear(WebElement element) {
		element.clear();

	}

	public static boolean idDisplayed(WebElement element) {
		boolean displayed = element.isDisplayed();
		return displayed;
	}

	public static boolean isEnabled(WebElement element) {
		boolean enabled = element.isEnabled();
		return enabled;
	}

	public static boolean isSelected(WebElement element) {
		boolean selected = element.isSelected();
		return selected;
	}

	public static void refresh() {
		driver.navigate().refresh();
	}

	// SELECT AND DESELECT METHODS//

	public static void selectIndex(WebElement element, int index) 
	{
		Select s = new Select(element);
		s.selectByIndex(index);
	}

	public static void selectText(WebElement element, String text) {
		Select s = new Select(element);
		s.selectByVisibleText(text);
	}

	public static void selectAttributevalue(WebElement element, String value) {
		Select s = new Select(element);
		s.selectByValue(value);
	}

	public static void deselectIndex(WebElement element, int index) {
		Select s = new Select(element);
		s.deselectByIndex(index);
	}

	public static void deselectText(WebElement element, String text) {
		Select s = new Select(element);
		s.deselectByVisibleText(text);
	}

	public static void deselectAttributevalue(WebElement element, String value) {
		Select s = new Select(element);
		s.deselectByValue(value);
	}

	public static void deSelectAll(WebElement element) {
		Select s = new Select(element);
		s.deselectAll();
	}

	public static boolean multiselect(WebElement element) {
		Select s = new Select(element);
		boolean m = s.isMultiple();
		return m;
	}

	public static List<WebElement> getoptions(WebElement element) {
		Select s = new Select(element);
		List<WebElement> options = s.getOptions();
		return options;
	}

	public static List<WebElement> getAllSelectedOptions(WebElement element) {
		Select s = new Select(element);
		List<WebElement> all = s.getAllSelectedOptions();
		return all;
	}

	public static WebElement getFirstSelectedOptions(WebElement element) {
		Select s = new Select(element);
		WebElement fs = s.getFirstSelectedOption();
		return fs;

	}

	// JAVASCRIPT//

	public static void javaScriptsetAttribute(int index, String val, WebElement element)

	{
		JavascriptExecutor j = (JavascriptExecutor) driver;
		j.executeScript("arguments[" + index + "].setAttribute('val','" + val + "')", element);

	}

	public static Object javascriptgetAttribute(WebElement element, int index, String value)

	{
		JavascriptExecutor j = (JavascriptExecutor) driver;
		Object z = j.executeScript("return arguments["+index+"].getAttribute('value')", element);
		return z;
	}

	public static void javascriptClick(WebElement element, int index) {
		JavascriptExecutor j = (JavascriptExecutor) driver;
		j.executeScript("arguments["+index+"].click()", element);
	}

	// FRAMES//

	public static void frameindex(int index) 
	{
		driver.switchTo().frame(index);
	}

	public static void frameid(String idname)
	{
		driver.switchTo().frame(idname);
	}

	// ALERTS//

	public static void accept() {
		driver.switchTo().alert().accept();

	}

	public static void Cancel() {
		driver.switchTo().alert().dismiss();

	}

	public static void alertSendkeys(String value) {
		driver.switchTo().alert().sendKeys(value);
	}

	// WINDOWS//

	public static String parentWindow(WebDriver driver) {
		String w = driver.getWindowHandle();
		return w;
	}

	public static Set<String> childWindow(WebDriver driver) {
		Set<String> w1 = driver.getWindowHandles();
		return w1;
	}

	public static void switchchildwindow(String name) {
		driver.switchTo().window(name);
	}

	// SCREENSHOT//

	public static void screenshots(String path) throws IOException
	{
		TakesScreenshot s = (TakesScreenshot)driver;
		File a = s.getScreenshotAs(OutputType.FILE);
		File b = new File(path);
		FileUtils.copyFile(a, b);
	}


	// ACTION CLASS//


	public static void moveToElement(WebElement element) {
		Actions a = new Actions(driver);
		a.moveToElement(element).perform();

	}

	public static void dragAndDrop(WebElement element, WebElement element1) {
		Actions a = new Actions(driver);
		a.dragAndDrop(element, element1).perform();

	}

	public static void rightclick(WebElement element) {
		Actions a = new Actions(driver);
		a.contextClick().perform();

	}

	public static void doubleClick(WebElement element) {
		Actions a = new Actions(driver);
		a.doubleClick().perform();
	}

	// WAITS//

	public static void implicitWait(long sec) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(sec));
	}

	public static WebElement explicitWait(String value)  {
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(0));
		WebElement until = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(value)));
        return until;
	}

	public static WebElement fluentWait(String value,long sec, long sec1) {
		Wait w = new FluentWait(driver).withTimeout(Duration.ofSeconds(sec)).pollingEvery(Duration.ofSeconds(sec1))
				.ignoring(Exception.class);

		Object until = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(value)));
		WebElement web =(WebElement)until;
		return web;
	}

	public void close() throws InterruptedException {
		driver.close();
	}

	public static void quit() {
		driver.quit();
	}
	
	
	
	              // CROSS BROWSER//
	
	public static void browserLaunch(String browserType)
	{
		switch(browserType)
		{
		case "chrome":
			driver= new ChromeDriver();
			break;
			
		case "internetExplorer":
			driver= new InternetExplorerDriver();
			break;
			
		case "edge":
			driver= new EdgeDriver();
			break;
			
		case "firefox":
			driver= new FirefoxDriver();
			
			default:
		    break;
	
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
