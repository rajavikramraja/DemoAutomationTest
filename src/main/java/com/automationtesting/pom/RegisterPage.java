package com.automationtesting.pom;

import java.io.File;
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
@FindBy(xpath = "//input[@placeholder='First Name']")
WebElement firstName;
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
@FindBy(xpath = "//label[@class=\"checks\"]")
List<WebElement> hobbies;
@FindBy(id="msdd")
WebElement language;
@FindBy(xpath ="//ul[@class='ui-autocomplete ui-front ui-menu ui-widget ui-widget-content ui-corner-all']")
List<WebElement> listLanguage;
@FindBy(id = "imagesrc")
WebElement uploadImage;
@FindBy(xpath = "//span[@class='select2-selection select2-selection--single']")
WebElement clickcountry;
@FindBy(xpath = "//ul[@id='select2-country-results']")
List<WebElement> listCountry; 
@FindBy(xpath = "//button[@type='submit']")
WebElement submitButton;
public void enterFirstName(String firName) {
	firstName.sendKeys(firName);
}
public void enterLastName(String lasName) {
	lastName.sendKeys(lasName);
}
public void enterAddress(String addr) {
	address.sendKeys(addr);
	}
public void enterEmail(String ema) {
	email.sendKeys(ema);
	}
public void enterPhone(String phon) {
	phone.sendKeys(phon);
}
public void selectMale() {
	genderMale.click();
}
public void selectFeMale() {
	genderFemale.click();
}
public void selectHobbies(String... hobb ) {
	for (String enterhobb : hobb) {
		for (WebElement option : hobbies) {
			if (option.getText().equalsIgnoreCase(enterhobb)) {
				if (!option.isSelected()) {
					option.click();
				}
				break;
			}
		}
	}
}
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
public void verifyPhoto(String imgPath) {
	File image=new File(imgPath);
	String filepath = image.getAbsolutePath();
	uploadImage.sendKeys(filepath);
}
public void selectCountry(String country) {
	clickcountry.click();
	clickcountry.sendKeys(country);
	for (WebElement option : listCountry) {
		if (option.getText().equalsIgnoreCase(country)) {
			option.click();
			break;
		}
	}
}
public void clickSubmit() {
	submitButton.click();
}

}
