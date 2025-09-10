package com.automationtesting.pom;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SwitchToPage {
 WebDriver driver;
 WebDriverWait wait;
	public  SwitchToPage(WebDriver driver){
this.driver=driver;
this.wait =new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
			}
//@FindBy(linkText = "SwitchTo")
@FindBy(xpath = "//a[normalize-space()='SwitchTo']")
WebElement SwitchToDropdown;

//@FindBy(linkText = "Alerts")
@FindBy(xpath = "//a[normalize-space()='Alerts']")
WebElement alertMenu;
@FindBy(xpath = "//button[@class='btn btn-danger']")
WebElement alertOK;

public void SwithToMouseHover() {
	Actions a=new Actions(driver);
	a.moveToElement(SwitchToDropdown).perform();
	}
public void ClickAlertMenu() {

WebElement alertsdrop = wait.until(ExpectedConditions.elementToBeClickable(alertMenu));
alertsdrop.click();
			}
public void ClickAlertOkBtn() {
	WebElement alertOkBtn = wait.until(ExpectedConditions.elementToBeClickable(alertOK));
alertOkBtn.click();
Alert alertOk = wait.until(ExpectedConditions.alertIsPresent());
alertOk.accept();
}

}
