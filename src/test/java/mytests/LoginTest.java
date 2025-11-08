package mytests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.aventstack.chaintest.plugins.ChainTestListener;
import base.BaseTest;

public class LoginTest extends BaseTest {
	
	@Test(priority = 1)
    public void pageTitleTest() {
        String actualTitle = driver.getTitle();
        System.out.println(actualTitle);
        ChainTestListener.log("actual title : ====>" + actualTitle);
        Assert.assertEquals(actualTitle, "Account Login");
    }

    @Test(priority = 2)
    public void pageURLTest() {
        String actualURL = driver.getCurrentUrl();
        System.out.println(actualURL);
        ChainTestListener.log("actual URL : ====>" + actualURL);
        Assert.assertTrue(actualURL.contains("route=account/login"));
       // ChainTestListener.embed(new File("/Users/naveenautomationlabs/Documents/sync.gif"), "image/gif");

    }

    @Test(priority = 3)
    public void pageLogoTest() {
        ChainTestListener.log("----checking logo displayed or not...");
        Assert.assertTrue(driver.findElement(By.cssSelector("img.img-responsive")).isDisplayed());

    }

}
