package id.ac.pppl.testing.steps;

import id.ac.pppl.testing.pages.HeroPage;
import id.ac.pppl.testing.pages.PublicHomePage;
import id.ac.pppl.testing.utils.ScenarioContext;
import id.ac.pppl.testing.utils.TestData;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class HeroSteps {
    private final HeroPage heroPage = new HeroPage();
    private final PublicHomePage publicHomePage = new PublicHomePage();

    @Given("Admin membuka halaman manajemen Hero")
    public void adminMembukaHalamanManajemenHero() {
        heroPage.openHeroPage();
        heroPage.assertHeroPageDisplayed();
    }

    @When("Admin mengisi Hero dengan data valid")
    public void adminMengisiHeroDenganDataValid() {
        String title = TestData.unique("Automation Hero Title");
        String description = "Deskripsi hero otomatis untuk pengujian end to end website.";
        String tagline = "Automation Test Jakarta";
        ScenarioContext.put("heroTitle", title);
        ScenarioContext.put("heroDescription", description);
        ScenarioContext.put("heroTagline", tagline);
        heroPage.fillHero(title, description, tagline, "11+", "250+", "99%");
    }

    @When("Admin mengosongkan form Hero")
    public void adminMengosongkanFormHero() {
        heroPage.clearHeroForm();
    }

    @When("Admin mengisi Hero dengan data tidak valid")
    public void adminMengisiHeroDenganDataTidakValid() {
        heroPage.fillInvalidHero();
    }

    @When("Admin menyimpan perubahan Hero")
    public void adminMenyimpanPerubahanHero() {
        heroPage.save();
    }

    @Then("Hero berhasil disimpan")
    public void heroBerhasilDisimpan() {
        heroPage.assertSaved();
    }

    @Then("Validasi Hero tampil")
    public void validasiHeroTampil() {
        heroPage.assertValidationDisplayed();
    }

    @Then("Perubahan Hero tampil pada halaman publik")
    public void perubahanHeroTampilPadaHalamanPublik() {
        publicHomePage.openHomePage();
        publicHomePage.assertHeroDisplayed(
                ScenarioContext.getString("heroTitle"),
                ScenarioContext.getString("heroDescription"),
                ScenarioContext.getString("heroTagline")
        );
    }
}
