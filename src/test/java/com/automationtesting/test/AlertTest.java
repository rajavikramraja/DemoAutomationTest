package com.automationtesting.test;

import org.testng.annotations.Test;

import com.automationtesting.base.BaseTest;
import com.automationtesting.pom.SwitchToPage;

public class AlertTest extends BaseTest {
@Test
public void OkAlert() {
	SwitchToPage sw=new SwitchToPage(driver);
	sw.SwithToMouseHover();
	sw.ClickAlertMenu();
	sw.ClickAlertOkBtn();
}
}
