package id.ac.pppl.testing.steps;

import id.ac.pppl.testing.pages.ContactPage;
import id.ac.pppl.testing.pages.PublicHomePage;
import id.ac.pppl.testing.utils.ScenarioContext;
import id.ac.pppl.testing.utils.TestData;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ContactSteps {
    private final ContactPage contactPage = new ContactPage();
    private final PublicHomePage publicHomePage = new PublicHomePage();

    @Given("Admin membuka halaman manajemen Contact")
    public void adminMembukaHalamanManajemenContact() {
        contactPage.openContactPage();
        contactPage.assertContactPageDisplayed();
    }

    @When("Admin mengisi Contact dengan data valid")
    public void adminMengisiContactDenganDataValid() {
        String address = TestData.unique("Jl. Automation Testing No. 9 Jakarta");
        String email = "automation.test@example.com";
        String phone = "+6281234567890";
        ScenarioContext.put("contactAddress", address);
        ScenarioContext.put("contactEmail", email);
        ScenarioContext.put("contactPhone", phone);
        contactPage.fillContact(address, email, phone);
    }

    @When("Admin mengosongkan alamat Contact")
    public void adminMengosongkanAlamatContact() {
        contactPage.clearAddress();
    }

    @When("Admin mengisi email kontak valid")
    public void adminMengisiEmailKontakValid() {
        contactPage.setEmail("valid.contact@example.com");
    }

    @When("Admin mengisi email kontak tanpa simbol at")
    public void adminMengisiEmailKontakTanpaSimbolAt() {
        contactPage.setEmail("valid.contact.example.com");
    }

    @When("Admin mengisi nomor telepon di bawah batas minimum")
    public void adminMengisiNomorTeleponDiBawahBatasMinimum() {
        contactPage.setPhone("12345");
    }

    @When("Admin mengisi nomor telepon tepat pada batas minimum")
    public void adminMengisiNomorTeleponTepatPadaBatasMinimum() {
        contactPage.setPhone("123456");
    }

    @When("Admin mengisi nomor telepon tepat pada batas maksimum")
    public void adminMengisiNomorTeleponTepatPadaBatasMaksimum() {
        contactPage.setPhone("12345678901234567890");
    }

    @When("Admin mengisi nomor telepon melebihi batas maksimum")
    public void adminMengisiNomorTeleponMelebihiBatasMaksimum() {
        contactPage.setPhone("123456789012345678901");
    }

    @When("Admin mengisi nomor telepon menggunakan huruf")
    public void adminMengisiNomorTeleponMenggunakanHuruf() {
        contactPage.setPhone("0812ABCDEF");
    }

    @When("Admin menyimpan perubahan Contact")
    public void adminMenyimpanPerubahanContact() {
        contactPage.save();
    }

    @Then("Contact berhasil disimpan")
    public void contactBerhasilDisimpan() {
        contactPage.assertSaved();
    }

    @Then("Validasi Contact tampil")
    public void validasiContactTampil() {
        contactPage.assertValidationDisplayed();
    }

    @Then("Informasi kontak terbaru tampil pada halaman publik")
    public void informasiKontakTerbaruTampilPadaHalamanPublik() {
        publicHomePage.openHomePage();
        publicHomePage.assertContactDisplayed(
                ScenarioContext.getString("contactAddress"),
                ScenarioContext.getString("contactEmail"),
                ScenarioContext.getString("contactPhone")
        );
    }
}
