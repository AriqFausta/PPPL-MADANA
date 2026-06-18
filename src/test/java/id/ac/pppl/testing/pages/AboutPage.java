package id.ac.pppl.testing.pages;

import id.ac.pppl.testing.utils.ScenarioContext;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;

public class AboutPage extends BasePage {
    private final By pageTitle = By.cssSelector(".page-title");
    private final By aboutTitle = By.id("aboutTitle");
    private final By aboutP1 = By.id("aboutP1");
    private final By aboutP2 = By.id("aboutP2");
    private final By badgeNum = By.id("badgeNum");
    private final By badgeLabel = By.id("badgeLbl");
    private final By saveButton = By.id("saveAboutBtn");

    public void openAboutPage() {
        openAdminPageWithSession("/admin/about.html");
    }

    public void assertAboutPageDisplayed() {
        assertElementVisible(pageTitle, "Judul halaman About tidak tampil.");
        Assertions.assertEquals("About", text(pageTitle));
        assertElementVisible(aboutTitle, "Input About Title tidak tampil.");
    }

    public void fillAbout(String title, String p1, String p2, String years, String label) {
        clearAndType(aboutTitle, title);
        clearAndType(aboutP1, p1);
        clearAndType(aboutP2, p2);
        clearAndType(badgeNum, years);
        clearAndType(badgeLabel, label);
    }

    public void clearDescription() {
        clear(aboutP1);
    }

    public void setDescription1(String value) {
        clearAndType(aboutP1, value);
    }

    public void save() {
        click(saveButton);
    }

    public void assertSaved() {
        String expectedTitle = ScenarioContext.getString("aboutTitle");
        String expectedDescription = ScenarioContext.getString("aboutP1");

        pause(700);
        driver.navigate().refresh();

        Assertions.assertEquals(expectedTitle, value(aboutTitle),
                "Data About tidak tersimpan pada field title setelah halaman dimuat ulang.");
        Assertions.assertEquals(expectedDescription, value(aboutP1),
                "Data About tidak tersimpan pada field deskripsi setelah halaman dimuat ulang.");
    }

    public void assertValidationDisplayed() {
        By error = By.cssSelector(".field-error.show");
        assertElementVisible(error, "Validasi form About tidak tampil.");
    }
}
