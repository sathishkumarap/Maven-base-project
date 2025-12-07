package org.sele;
import org.main.Baseclass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Sample extends Baseclass {
	
	public static void main(String[] args) {
		
		chromeBrowser();
		urlLaunch("https://www.facebook.com/");
		
		
	}

}
