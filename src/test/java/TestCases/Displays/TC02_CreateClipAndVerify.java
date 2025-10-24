package TestCases.Displays;

import Helpers.CommonMethods;
import Pages.Config.BaseClass;
import Pages.Config.Properties;
import org.testng.annotations.Test;

interface ClipDetails {
    String clipTitle = "clip_title_"+CommonMethods.getTimestamp_hh_mm_ss();
}

public class TC02_CreateClipAndVerify extends BaseClass implements ClipDetails {


    @Test(priority = 1, description = "Create Clip")
    public void verifyCreateClip()
    {
        pageFactory.getLoginPage().loginWithValidCredentials(Properties.userEmail, Properties.userPassword);
        pageFactory.getSidebarMenu().navigateToMonitoringPageFromSidemenu();
        pageFactory.getMonitorPage().switchToSitesTab();
        pageFactory.getMonitorPage().dragAndDropCamera(Properties.cameraForAlert);
        pageFactory.getMonitorPage().selectRecordingFromLivePreviewDropDown();
        pageFactory.getMonitorPage().createClip(clipTitle);
    }

    @Test(priority = 2, description = "Verify created clip from Archive page")
    public void verifyCreatedClipFromArchive()
    {
        pageFactory.getSidebarMenu().navigateToArchivePageFromSideManu();
        pageFactory.getArchivePage().verifyCreateClipFromArchive(clipTitle);
    }

    @Test(priority = 3, description = "Share created clip from Archive page")
    public void shareCreatedClip()
    {
        pageFactory.getArchivePage().sharedCreatedClip(clipTitle);
        CommonMethods.wait(1000);
    }

    @Test(priority = 4, description = "Delete created clip from Archive page")
    public void deleteCreatedClip()
    {
        pageFactory.getArchivePage().deleteCreatedClip(clipTitle);
        CommonMethods.wait(1000);
    }
}
