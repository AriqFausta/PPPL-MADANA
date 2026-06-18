package id.ac.pppl.testing.pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;

public class DashboardPage extends BasePage {
    private final By pageTitle = By.cssSelector(".page-title");
    private final By logoutButton = By.xpath("//button[normalize-space()='Logout']");

    public void assertDashboardDisplayed() {
        waitUntilUrlContains("/admin/index.html");
        assertElementVisible(pageTitle, "Judul dashboard tidak tampil.");
        Assertions.assertEquals("Dashboard", text(pageTitle), "Halaman yang tampil bukan Dashboard.");
    }

    public void clickLogout() {
        click(logoutButton);
    }
}
