package Pages;

import ExtentReporter.ExtentLogger;
import Helpers.CommonMethods;
import Pages.Config.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BaseClass {
    By emailInputBox = By.xpath("//input[@id='email']");
    By passwordInputBox = By.xpath("//input[@id='password']");
    By loginButton = By.xpath("// button[text()='Sign In']");
    By forgotPasswordLink = By.xpath("//div[text()='Forgot password?']");

    public void loginWithValidCredentials(String email, String password) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(emailInputBox)).clear();
            driver.findElement(emailInputBox).sendKeys(email);
            driver.findElement(passwordInputBox).clear();
            driver.findElement(passwordInputBox).sendKeys(password);
            driver.findElement(loginButton).click();
            ExtentLogger.pass("Logged in with " + email + " user");
        }
        catch (Exception e)
        {
            ExtentLogger.fail("Login failed with "+email);
        }
    }

    public void clickForgotPasswordLink()
    {
        wait.until(ExpectedConditions.elementToBeClickable(forgotPasswordLink)).click();
        CommonMethods.wait(1000);
        ExtentLogger.pass("Clicked Forgot Password Link");
    }
}