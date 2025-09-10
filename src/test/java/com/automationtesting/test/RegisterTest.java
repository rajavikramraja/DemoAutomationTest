package com.automationtesting.test;

import org.testng.annotations.Test;
import com.automationtesting.pom.RegisterPage;

import com.automationtesting.base.BaseTest;

public class RegisterTest extends BaseTest {
@Test(priority = 1)
public void registerWithValidDetails() {
	RegisterPage register=new RegisterPage(driver);
register.enterFirstName("Vikramraja");
register.enterLastName("K");
register.enterEmail("vikramraja161196@gmail.com");
register.enterPhone("8526175415");
register.selectMale();
register.selectHobbies("Cricket","Hockey");
register.selectCountry("India");
register.clickSubmit();

}

@Test(priority=2)
public void withoutFirstName() {
System.out.println("hi");
}}
