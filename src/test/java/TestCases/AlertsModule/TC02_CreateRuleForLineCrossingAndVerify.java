package TestCases.AlertsModule;

import Helpers.CommonMethods;
import Pages.Config.BaseClass;
import Pages.Config.Properties;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

public class TC02_CreateRuleForLineCrossingAndVerify extends BaseClass {

    String testRuleName = "LineCrossingTestRule_" + CommonMethods.getTimestamp_hh_mm_ss();
    String cameraOption = Properties.cameraForAlert;
    String siteName = Properties.siteForAlert;
    String testRuleRecipientEmail = "tqa4712@gmail.com";
    By rulesMenuOption = By.xpath("//div/span[text()='Rules']");
    String ruleType = "Line Crossing";
    String day = "Thursday";
    String startFromTime = "01:00";
    String endToTime = "02:00";


    @Test(priority = 1,description = "Create Rule Alert for LineCrossing")
    public void createLineCrossingRuleAndVerifyFromAlertPage() {
        pageFactory.getLoginPage().loginWithValidCredentials(Properties.userEmail, Properties.userPassword);
        pageFactory.getSidebarMenu().navigateToRulesPageFromSidemenu();
        pageFactory.getRulesPage().clickAddNewRuleButton();
        pageFactory.getRulesPage().enterRuleName(testRuleName);
        pageFactory.getRulesPage().selectRuleSite(siteName);
        pageFactory.getRulesPage().selectCameraForRule(cameraOption);
        pageFactory.getRulesPage().selectAllDayScheduleForRule();
        pageFactory.getRulesPage().saveRuleScheduleDetails();
        pageFactory.getRulesPage().enterRuleRecipientEmailOrPhone(testRuleRecipientEmail);
        pageFactory.getRulesPage().selectAlertType(ruleType);
        pageFactory.getRulesPage().clickCreateAlertButton();
        pageFactory.getRulesPage().emailTest();
        pageFactory.getRulesPage().verifyRuleFromRulesTable(testRuleName);
    }

    @Test(priority = 2,description = "Verify Rule Alert for LineCrossing From Alerts Page")
    public void verifyLineCrossingRuleFromAlertsPage()
    {
        pageFactory.getSidebarMenu().navigateToAlertsPageFromSidemenu();
        pageFactory.getAlertsPage().filterAlertsTableBySiteName(siteName);
        pageFactory.getAlertsPage().filterAlertsTableByCameraName(cameraOption);
        pageFactory.getAlertsPage().filterAlertsTableByRuleNameFilter(testRuleName);
        pageFactory.getAlertsPage().filterAlertsTableByDays();
        pageFactory.getAlertsPage().verifyNoRecordInAlertsTable(testRuleName);

    }

    @Test (priority = 3,description = "Verify Rule Alert Data - Edit And Verify ")
    public void verifyLineCrossingRuleDataAndEditRule()
    {
        wait.until(ExpectedConditions.elementToBeClickable(rulesMenuOption)).click();
        pageFactory.getRulesPage().searchTheRuleFromRulesTable(testRuleName);
        pageFactory.getRulesPage().editRuleFromRulesTable(testRuleName);
        pageFactory.getRulesPage().verifyCameraForRule(cameraOption);
        pageFactory.getRulesPage().verifyRecipientsForRule(testRuleRecipientEmail);
        pageFactory.getRulesPage().verifyNotificationAlertsForRule();
        pageFactory.getRulesPage().verifyAlertTypeForRule(ruleType);
        pageFactory.getRulesPage().editNotificationSchedule(day,startFromTime,endToTime);
        pageFactory.getRulesPage().searchTheRuleFromRulesTable(testRuleName);
        pageFactory.getRulesPage().editRuleFromRulesTable(testRuleName);
        pageFactory.getRulesPage().verifyNotificationForCustomDays(day,startFromTime,endToTime);
        pageFactory.getRulesPage().closeTheEditPopup();

    }

    @Test(priority =4,description = "Delete the Created Rule Alert for LineCrossing")
    public void deleteLineCrossingRule(){
        pageFactory.getRulesPage().searchTheRuleFromRulesTable(testRuleName);
        pageFactory.getRulesPage().deleteRule(testRuleName);
        pageFactory.getRulesPage().confirmDeletion();
    }

}
