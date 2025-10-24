package TestCases.AlertsModule;

import ExtentReporter.ExtentLogger;
import Pages.Config.BaseClass;
import Pages.Config.Properties;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC05_ValidationCheckerCreateRule extends BaseClass {

    String cameraOption = Properties.cameraForAlert;
    String siteName = Properties.siteForAlert;

    @Test(priority = 1, description = "Verify Validation message appears while creating Rule with No Data")
    public void createRuleBlankData()
    {
        pageFactory.getLoginPage().loginWithValidCredentials(Properties.userEmail, Properties.userPassword);
        pageFactory.getSidebarMenu().navigateToRulesPageFromSidemenu();
        pageFactory.getRulesPage().clickAddNewRuleButton();

        try {
            pageFactory.getRulesPage().clickCreateAlertButton();

            pageFactory.getRulesPage().validationMessageRuleNameField();
            pageFactory.getRulesPage().validationMessageSiteField();

            pageFactory.getRulesPage().selectRuleSite(siteName);
            pageFactory.getRulesPage().clickCreateAlertButton();

            pageFactory.getRulesPage().validationMessageCameraField();

            pageFactory.getRulesPage().selectCameraForRule(cameraOption);
            pageFactory.getRulesPage().clickCreateAlertButton();

        }
        catch (Exception e)
        {
            ExtentLogger.fail("Validations are not working as Expected");
        }

        // Test case is passed if validation messages count is equals to 5
        Assert.assertTrue(pageFactory.getRulesPage().validationMessageCountRulePage()==3);

    }
}
