import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class invalid_password extends base_test{
    @Test
    public void password_invalid()
    {
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin23");
        driver.findElement(By.cssSelector("button[@type='submit']")).click();
        WebElement error=driver.findElement(By.name("password"));
        Assert.assertTrue(error.isDisplayed());


    }
}











