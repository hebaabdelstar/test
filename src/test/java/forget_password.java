import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class forget_password extends base_test{
    @Test
    public void forget()
    {
        driver.findElement(By.cssSelector("p[@class='oxd-text oxd-text--p orangehrm-login-forgot-header']")).click();
        Assert.assertTrue(driver.getCurrentUrl().contains("requestPasswordResetCode"));

    }
}
