import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class validusername_withoutpassword extends base_test{

@Test
    public void withoutpassword()
{
    driver.findElement(By.name("username")).sendKeys("Admin");
    driver.findElement(By.cssSelector("button[@type='submit']")).click();
    WebElement error =driver.findElement(By.xpath("//span[text()='Required']"));
    Assert.assertTrue(error.isDisplayed());

}
}
