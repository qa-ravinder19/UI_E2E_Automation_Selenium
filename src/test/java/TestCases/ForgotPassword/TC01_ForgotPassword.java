package TestCases.ForgotPassword;

import Pages.Config.BaseClass;
import Pages.Config.Properties;
import org.testng.annotations.Test;

public class TC01_ForgotPassword extends BaseClass {

    @Test(priority = 1, description = "Verify the functionality of Forgot Password")
    public void forgotPasswordWithValidEmail()
    {
        pageFactory.getLoginPage().clickForgotPasswordLink();
        pageFactory.getForgotPasswordPage().sendLink(Properties.emailForForgot);
        pageFactory.getForgotPasswordPage().gmailLogin();
        pageFactory.getForgotPasswordPage().linkVerificationFromLastEmail();
    }

    @Test(priority = 2, description = "Verify the functionality of Forgot Password with Un-registered Email")
    public void forgotPasswordWithInvalidEmail()
    {
        pageFactory.getForgotPasswordPage().sendLinkWithWrongEmail("st.qa0testtest8@gmail.com");
    }
}
