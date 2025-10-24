package SmokeTest;

import Helpers.CommonMethods;
import Pages.Config.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC007_DeleteCreatedDealerAndCustomer extends BaseClass implements CustomerDetails, DealerDetails {

    @Test(priority = 1, description = "Delete Created Customer with Dealer Account")
    public void deleteCreatedCustomerByDealer()
    {
        CommonMethods.wait(1000);
        pageFactory.getLoginPage().loginWithValidCredentials(partnerEmail,"123456");
        pageFactory.getDealerPage().deleteCustomer(customerComNameEdited);
        pageFactory.logout().logoutDealerOrAdmin();
    }

    @Test(priority = 2, description = "Delete Created Dealer with Admin Account")
    public void deleteCreatedDealerByAdmin()
    {
        pageFactory.getLoginPage().loginWithValidCredentials("admin@gmail.com","123456");
        pageFactory.getAdminPage().deleteDealer(dealerComNameEdited);
        pageFactory.logout().logoutDealerOrAdmin();
    }
}