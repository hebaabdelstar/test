import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class validusername_password extends base_test{
    @Test
    public void validdata()
    {
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.cssSelector("button[@type='submit']")).click();
        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
    }
}
