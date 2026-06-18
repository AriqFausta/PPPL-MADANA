package id.ac.pppl.testing.steps;

import id.ac.pppl.testing.pages.PublicHomePage;
import id.ac.pppl.testing.pages.ServicesPage;
import id.ac.pppl.testing.utils.ScenarioContext;
import id.ac.pppl.testing.utils.TestData;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ServicesSteps {
    private final ServicesPage servicesPage = new ServicesPage();
    private final PublicHomePage publicHomePage = new PublicHomePage();

    @Given("Admin membuka halaman manajemen Service")
    public void adminMembukaHalamanManajemenService() {
        servicesPage.openServicesPage();
        servicesPage.assertServicesPageDisplayed();
    }

    @When("Admin membuka modal tambah Service")
    public void adminMembukaModalTambahService() {
        servicesPage.openAddModal();
    }

    @When("Admin mengisi Service dengan data valid")
    public void adminMengisiServiceDenganDataValid() {
        String name = TestData.unique("Automation Service");
        String description = "Deskripsi service otomatis untuk pengujian Selenium Cucumber.";
        ScenarioContext.put("serviceName", name);
        ScenarioContext.put("serviceDescription", description);
        servicesPage.fillService(name, description);
    }

    @When("Admin mengisi Service tanpa nama layanan")
    public void adminMengisiServiceTanpaNamaLayanan() {
        servicesPage.fillService("", "Deskripsi service tetap valid untuk mengecek nama kosong.");
    }

    @When("Admin mengisi nama Service di bawah batas minimum")
    public void adminMengisiNamaServiceDiBawahBatasMinimum() {
        servicesPage.fillService("AB", "Deskripsi service valid minimal sepuluh karakter.");
    }

    @When("Admin mengisi nama Service tepat pada batas minimum")
    public void adminMengisiNamaServiceTepatPadaBatasMinimum() {
        String name = "SEO";
        String description = "Deskripsi service valid dengan nama tepat tiga karakter.";
        ScenarioContext.put("serviceName", name);
        ScenarioContext.put("serviceDescription", description);
        servicesPage.fillService(name, description);
    }

    @When("Admin mengisi nama Service melebihi batas maksimum")
    public void adminMengisiNamaServiceMelebihiBatasMaksimum() {
        servicesPage.fillService("Nama Service Valid", "Deskripsi service valid minimal sepuluh karakter.");
        servicesPage.fillServiceNameByJavaScript(TestData.repeat("A", 51));
    }

    @When("Admin mengisi deskripsi Service di bawah batas minimum")
    public void adminMengisiDeskripsiServiceDiBawahBatasMinimum() {
        servicesPage.fillService("Service Valid", "Pendek");
    }

    @When("Admin menyimpan Service")
    public void adminMenyimpanService() {
        servicesPage.saveService();
    }

    @Then("Service berhasil disimpan")
    public void serviceBerhasilDisimpan() {
        servicesPage.assertServiceSaved();
        servicesPage.assertServiceListed(ScenarioContext.getString("serviceName"));
    }

    @Then("Validasi Service tampil")
    public void validasiServiceTampil() {
        servicesPage.assertValidationDisplayed();
    }

    @Given("Admin memiliki layanan sementara")
    public void adminMemilikiLayananSementara() {
        adminMembukaHalamanManajemenService();
        adminMembukaModalTambahService();
        adminMengisiServiceDenganDataValid();
        adminMenyimpanService();
        serviceBerhasilDisimpan();
    }

    @When("Admin mengedit layanan sementara")
    public void adminMengeditLayananSementara() {
        String oldName = ScenarioContext.getString("serviceName");
        servicesPage.clickEditService(oldName);
        String editedName = TestData.unique("Edited Service");
        String editedDesc = "Deskripsi service hasil edit untuk validasi fitur update.";
        ScenarioContext.put("serviceName", editedName);
        ScenarioContext.put("serviceDescription", editedDesc);
        servicesPage.fillService(editedName, editedDesc);
        servicesPage.saveService();
    }

    @Then("Layanan hasil edit tampil")
    public void layananHasilEditTampil() {
        servicesPage.assertServiceSaved();
        servicesPage.assertServiceListed(ScenarioContext.getString("serviceName"));
    }

    @When("Admin menghapus layanan sementara dengan konfirmasi")
    public void adminMenghapusLayananSementaraDenganKonfirmasi() {
        servicesPage.clickDeleteService(ScenarioContext.getString("serviceName"));
        servicesPage.acceptDeleteConfirmation();
    }

    @Then("Layanan sementara terhapus")
    public void layananSementaraTerhapus() {
        servicesPage.assertServiceNotListed(ScenarioContext.getString("serviceName"));
    }

    @When("Admin membatalkan penghapusan layanan sementara")
    public void adminMembatalkanPenghapusanLayananSementara() {
        servicesPage.clickDeleteService(ScenarioContext.getString("serviceName"));
        servicesPage.cancelDeleteConfirmation();
    }

    @Then("Layanan sementara tetap tampil")
    public void layananSementaraTetapTampil() {
        servicesPage.assertServiceListed(ScenarioContext.getString("serviceName"));
    }

    @Then("Layanan baru tampil pada halaman publik")
    public void layananBaruTampilPadaHalamanPublik() {
        publicHomePage.openPublicServicesPage();
        publicHomePage.assertServiceDisplayedOnAnyPublicPage(
                ScenarioContext.getString("serviceName"),
                ScenarioContext.getString("serviceDescription")
        );
    }
}
