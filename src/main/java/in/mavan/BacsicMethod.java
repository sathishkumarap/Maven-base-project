package in.mavan;

import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BacsicMethod {
   
    public static WebDriver driver;
    public static WebDriver chromeBrowser() {
    	WebDriverManager.chromedriver().setup();
    	WebDriver driver = new ChromeDriver();
        return driver;  
    }
    public static void urlLaunch(String url) {
	driver.get(url);
	driver.manage().window().maximize();
	}
    public static void implicitWait(int sec) {
    driver.manage().timeouts().implicitlyWait(sec, TimeUnit.SECONDS);

	}
    public static void sendkeys(WebElement element,String value) {
    	element.sendKeys(value);
    }
    
    public static void click(WebElement element) {
    	element.click();
    }
    public static String getTittle() {
    	String text = driver.getTitle();
    	return text;
    }
    
    public static String currentUrl() {
    	String currentUrl = driver.getCurrentUrl();
		return currentUrl;
    }
    public static Set<String> windowHandles() {
	Set<String> windowHandles = driver.getWindowHandles();
	return windowHandles;
		}
    public static List<WebElement>alloptions(WebElement element){
    	Select s=new Select(element);
    	List<WebElement> op = s.getOptions();
		return op;
    }
    public static Actions moveElement(WebDriver element){
    	Actions a=new Actions (element);
    	Actions moveToElement = a.moveToElement((WebElement) element);
		return moveToElement;
    }
    
    
    
}

