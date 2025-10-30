package minadyn;

import java.net.MalformedURLException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class longPressDemo extends BaseTest{
	
	@Test
	public void LongPressDemoTest() throws MalformedURLException, InterruptedException
	{
		driver.findElement(AppiumBy.accessibilityId("Views")).click();
		driver.findElement(By.xpath("//android.widget.TextView[@content-desc=\'Expandable Lists\']")).click();
		driver.findElement(AppiumBy.accessibilityId("1. Custom Adapter")).click();
		WebElement pNames = driver.findElement(By.xpath("//android.widget.TextView[@text='People Names']"));
		longPressAction(pNames);
		// Check if Sample Menu displayed
		Assert.assertTrue(driver.findElement(By.id("android:id/title")).isDisplayed());
		// Compare both texts are the same
		String sampleMenu = driver.findElement(By.id("android:id/title")).getText();
		Assert.assertEquals(sampleMenu, "Sample menu");
	}

}

