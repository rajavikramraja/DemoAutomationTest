package com.automationtesting.pom;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;
public class RegisterPage {
public RegisterPage(WebDriver driver) {
PageFactory.initElements(driver, this);                                                                                                                                                                                                                                                                                                                                                         
	// TODO Auto-generated constructor stub
}
@FindBy(className = "form-control ng-pristine ng-invalid ng-invalid-required ng-touched")
WebElement fullName;
@FindBy(xpath = "//input[@placeholder='Last Name']")
WebElement lastName;
@FindBy(xpath = "//textarea[@ng-model='Adress']")
WebElement address;
@FindBy(xpath = "//input[@ng-model='EmailAdress']")
WebElement email;
@FindBy(xpath = "//input[@ng-model='Phone']")
WebElement phone;
@FindBy(xpath = "//input[@value='Male']")
WebElement genderMale;
@FindBy(xpath = "//input[@value='FeMale']")
WebElement genderFemale;
@FindBy(xpath = "//input[@value='Cricket']")
WebElement hobbiesCricket;
@FindBy(xpath = "//input[@value='Movies']")
WebElement hobbiesMovies;
@FindBy(xpath = "//input[@value='Hockey']")
WebElement hobbiesHockey;
@FindBy(id="msdd")
WebElement language;
@FindBy(className ="ui-autocomplete ui-front ui-menu ui-widget ui-widget-content ui-corner-all")
List<WebElement> listLanguage;
public void selectLanguage(String... languages)
{
	for (String lang : languages) {
	language.click();
	language.sendKeys(lang);
	for (WebElement options : listLanguage) {
		if (options.getText().equalsIgnoreCase(lang))
		{
		options.click();
		break;
		}}
	}
	}
}
