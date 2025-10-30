package minadyn;

import java.net.MalformedURLException;

import org.openqa.selenium.By;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class dragDropDemo extends BaseTest{
	
	@Test
	public void dragDropDemoTest() throws MalformedURLException, InterruptedException
	{
	driver.findElement(AppiumBy.accessibilityId("Views")).click();
	driver.findElement(AppiumBy.accessibilityId("Drag and Drop")).click();
	WebElement source = driver.findElement(By.id("io.appium.android.apis:id/drag_dot_1"));
	dragDropAction(source, 650, 506);
	String result = driver.findElement(By.id("io.appium.android.apis:id/drag_result_text")).getText();
	Assert.assertEquals(result, "Dropped!");
	}
}

