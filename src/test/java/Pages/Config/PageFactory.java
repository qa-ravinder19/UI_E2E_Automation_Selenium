package Pages.Config;

import Pages.*;
import SmokeTest.*;

public class PageFactory {
    private SidebarMenu sidebarMenu;
    private LoginPage loginPage;
    private UsersPage usersPage;
    private RulesPage rulesPage;
    private AlertsPage alertsPage;
    private SitesPage sitesPage;
    private MonitoringPage monitorPage;
    private DealerPage dealerPage;
    private CustomerPage customerPage;
    private CamerasPage camerasPage;
    private Logout logout;
    private AdminPage adminPage;
    private ArchivePage archivePage;
    private ForgotPasswordPage forgotPasswordPage;
    private DashboardPage dashboardPage;

    public SidebarMenu getSidebarMenu() {
        if (sidebarMenu == null) {
            sidebarMenu = new SidebarMenu();
        }
        return sidebarMenu;
    }

    public LoginPage getLoginPage() {
        if (loginPage == null) {
            loginPage = new LoginPage();
        }
        return loginPage;
    }

    public UsersPage getUsersPage() {
        if (usersPage == null) {
            usersPage = new UsersPage();
        }
        return usersPage;
    }

    public RulesPage getRulesPage() {
        if (rulesPage == null) {
            rulesPage = new RulesPage();
        }
        return rulesPage;
    }

    public AlertsPage getAlertsPage() {
        if (alertsPage == null) {
            alertsPage = new AlertsPage();
        }
        return alertsPage;
    }

    public SitesPage getSitesPage() {
        if (sitesPage == null) {
            sitesPage = new SitesPage();
        }
        return sitesPage;
    }

    public MonitoringPage getMonitorPage() {
        if (monitorPage == null) {
            monitorPage = new MonitoringPage();
        }
        return monitorPage;
    }

    public DealerPage getDealerPage() {
        if (dealerPage == null) {
            dealerPage = new DealerPage();
        }
        return dealerPage;
    }

    public CustomerPage getCustomerPage() {
        if (customerPage == null) {
            customerPage = new CustomerPage();
        }
        return customerPage;
    }

    public CamerasPage getCamerasPage() {
        if (camerasPage == null) {
            camerasPage = new CamerasPage();
        }
        return camerasPage;
    }

    public Logout logout() {
        if (logout == null) {
            logout = new Logout();
        }
        return logout;
    }

    public AdminPage getAdminPage() {
        if (adminPage == null) {
            adminPage = new AdminPage();
        }
        return adminPage;
    }

    public ArchivePage getArchivePage() {
        if (archivePage == null) {
            archivePage = new ArchivePage();
        }
        return archivePage;
    }

    public ForgotPasswordPage getForgotPasswordPage() {
        if (forgotPasswordPage == null) {
            forgotPasswordPage = new ForgotPasswordPage();
        }
        return forgotPasswordPage;
    }

    public DashboardPage getDashboardPage()
    {
        if(dashboardPage == null)
        {
            dashboardPage = new DashboardPage();
        }
        return dashboardPage;
    }
}