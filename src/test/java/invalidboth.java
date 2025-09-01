import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class invalidboth extends base_test{
    @Test
    public void username_invalid()
    {
        driver.findElement(By.name("username")).sendKeys("admin");
        driver.findElement(By.name("password")).sendKeys("dmin123");
        driver.findElement(By.cssSelector("button[@type='submit']")).click();
        WebElement error=driver.findElement(By.xpath("//p[contains(@class,'oxd-alert-content-text')]"));
        Assert.assertTrue(error.isDisplayed());


    }
}
