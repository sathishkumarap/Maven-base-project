package in.seleele;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import in.mavan.BacsicMethod;

public class Elements extends BacsicMethod {
	public Elements() {
	PageFactory.initElements(driver, this);
		}
	@FindBy (id="email")
	private WebElement txtusername;
	public WebElement getTxtusername() {
		return txtusername;
	}
	public WebElement getTxtpssword() {
		return txtpssword;
	}
	public WebElement getLoginbtn() {
		return loginbtn;
	}
	@FindBy (id="pass")
	private WebElement txtpssword;
	@FindBy (id="login")
	private WebElement loginbtn;
	
		
		

	

}
