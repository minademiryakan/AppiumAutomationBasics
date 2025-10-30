package minadyn;

import java.net.MalformedURLException;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class ScrollDemo extends BaseTest{
	
	@Test
	public void ScrollDemoTest() throws MalformedURLException, InterruptedException
	{
	driver.findElement(AppiumBy.accessibilityId("Views")).click();
	driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"WebView\"));")).click();
	//check if your are in Views/WebView page
	String textView = driver.findElement(By.xpath("//android.widget.TextView[@text=\'Views/WebView\']")).getText();
	Assert.assertEquals(textView, "Views/WebView");
	//Scroll until down gesture
	//ScrollToEndAction();;
	}
}
