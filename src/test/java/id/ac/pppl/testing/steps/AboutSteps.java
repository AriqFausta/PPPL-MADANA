package id.ac.pppl.testing.steps;

import id.ac.pppl.testing.pages.AboutPage;
import id.ac.pppl.testing.pages.PublicHomePage;
import id.ac.pppl.testing.utils.ScenarioContext;
import id.ac.pppl.testing.utils.TestData;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AboutSteps {
    private final AboutPage aboutPage = new AboutPage();
    private final PublicHomePage publicHomePage = new PublicHomePage();

    @Given("Admin membuka halaman manajemen About")
    public void adminMembukaHalamanManajemenAbout() {
        aboutPage.openAboutPage();
        aboutPage.assertAboutPageDisplayed();
    }

    @When("Admin mengisi About dengan data valid")
    public void adminMengisiAboutDenganDataValid() {
        String title = TestData.unique("Automation About Title");
        String p1 = "Paragraf pertama otomatis berisi deskripsi perusahaan untuk pengujian.";
        String p2 = "Paragraf kedua otomatis berisi pendekatan layanan dan kualitas tim.";
        ScenarioContext.put("aboutTitle", title);
        ScenarioContext.put("aboutP1", p1);
        aboutPage.fillAbout(title, p1, p2, "12+", "Years of Excellence");
    }

    @When("Admin mengosongkan deskripsi About")
    public void adminMengosongkanDeskripsiAbout() {
        aboutPage.clearDescription();
    }

    @When("Admin mengisi deskripsi About di bawah batas minimum")
    public void adminMengisiDeskripsiAboutDiBawahBatasMinimum() {
        aboutPage.setDescription1("Terlalu pendek");
    }

    @When("Admin mengisi deskripsi About tepat pada batas minimum")
    public void adminMengisiDeskripsiAboutTepatPadaBatasMinimum() {
        aboutPage.setDescription1("12345678901234567890");
    }

    @When("Admin mengisi deskripsi About melebihi batas maksimum")
    public void adminMengisiDeskripsiAboutMelebihiBatasMaksimum() {
        aboutPage.setDescription1(TestData.repeat("A", 301));
    }

    @When("Admin menyimpan perubahan About")
    public void adminMenyimpanPerubahanAbout() {
        aboutPage.save();
    }

    @Then("About berhasil disimpan")
    public void aboutBerhasilDisimpan() {
        aboutPage.assertSaved();
    }

    @Then("Validasi About tampil")
    public void validasiAboutTampil() {
        aboutPage.assertValidationDisplayed();
    }

    @Then("Perubahan About tampil pada halaman publik")
    public void perubahanAboutTampilPadaHalamanPublik() {
        publicHomePage.openHomePage();
        publicHomePage.assertAboutDisplayed(
                ScenarioContext.getString("aboutTitle"),
                ScenarioContext.getString("aboutP1")
        );
    }
}
