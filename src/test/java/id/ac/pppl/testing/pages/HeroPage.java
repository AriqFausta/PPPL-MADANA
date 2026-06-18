package id.ac.pppl.testing.pages;

import id.ac.pppl.testing.utils.ScenarioContext;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;

public class HeroPage extends BasePage {
    private final By pageTitle = By.cssSelector(".page-title");
    private final By heroTitle = By.id("heroTitle");
    private final By heroDescription = By.id("heroDescription");
    private final By heroTagline = By.id("heroTagline");
    private final By stat1 = By.id("stat1val");
    private final By stat2 = By.id("stat2val");
    private final By stat3 = By.id("stat3val");
    private final By saveButton = By.id("saveBtn");

    public void openHeroPage() {
        openAdminPageWithSession("/admin/hero.html");
    }

    public void assertHeroPageDisplayed() {
        assertElementVisible(pageTitle, "Judul halaman Hero tidak tampil.");
        Assertions.assertEquals("Hero Section", text(pageTitle));
        assertElementVisible(heroTitle, "Input Hero Title tidak tampil.");
    }

    public void fillHero(String title, String description, String tagline, String years, String projects, String satisfaction) {
        clearAndType(heroTitle, title);
        clearAndType(heroDescription, description);
        clearAndType(heroTagline, tagline);
        clearAndType(stat1, years);
        clearAndType(stat2, projects);
        clearAndType(stat3, satisfaction);
    }

    public void fillInvalidHero() {
        fillHero("Bad", "Short", "Tagline valid", "abc", "x", "99");
    }

    public void clearHeroForm() {
        clear(heroTitle);
        clear(heroDescription);
        clear(heroTagline);
        clear(stat1);
        clear(stat2);
        clear(stat3);
    }

    public void save() {
        click(saveButton);
    }

    public void assertSaved() {
        String expectedTitle = ScenarioContext.getString("heroTitle");
        String expectedDescription = ScenarioContext.getString("heroDescription");
        String expectedTagline = ScenarioContext.getString("heroTagline");

        pause(700);
        driver.navigate().refresh();

        Assertions.assertEquals(expectedTitle, value(heroTitle),
                "Data Hero tidak tersimpan pada field title setelah halaman dimuat ulang.");
        Assertions.assertEquals(expectedDescription, value(heroDescription),
                "Data Hero tidak tersimpan pada field deskripsi setelah halaman dimuat ulang.");
        Assertions.assertEquals(expectedTagline, value(heroTagline),
                "Data Hero tidak tersimpan pada field tagline setelah halaman dimuat ulang.");
    }

    public void assertValidationDisplayed() {
        By error = By.cssSelector(".field-error");
        assertElementVisible(error, "Validasi form Hero tidak tampil.");
    }
}
