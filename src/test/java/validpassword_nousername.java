import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class validpassword_nousername extends base_test{
    @Test
    public void nousername()
    {
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.cssSelector("button[@type='submit']")).click();
        WebElement error = driver.findElement(By.xpath("//span[text()='Required']"));
        Assert.assertTrue(error.isDisplayed());
    }
}
