package org.sele;

import org.openqa.selenium.WebDriver;

import in.mavan.BacsicMethod;
import in.seleele.Elements;


public class Methods extends BacsicMethod {
	public static void main(String[] args) {
		chromeBrowser();
		urlLaunch("https://www.facebook.com/");
		implicitWait(20);
		Elements e=new Elements();
		sendkeys(e.getTxtusername(),"dff");
		sendkeys(e.getTxtusername(),"gggh");
		getTittle();
		currentUrl();
		
		
	}




}
