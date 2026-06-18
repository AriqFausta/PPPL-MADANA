package id.ac.pppl.testing.steps;

import id.ac.pppl.testing.config.ConfigReader;
import id.ac.pppl.testing.pages.DashboardPage;
import id.ac.pppl.testing.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class AuthenticationSteps {
    private final LoginPage loginPage = new LoginPage();
    private final DashboardPage dashboardPage = new DashboardPage();

    @Given("Admin membuka halaman login")
    public void adminMembukaHalamanLogin() {
        loginPage.openLoginPage();
    }

    @Then("Halaman login tampil")
    public void halamanLoginTampil() {
        loginPage.assertLoginPageDisplayed();
    }

    @When("Admin login dengan username {string} dan password {string}")
    public void adminLoginDenganUsernameDanPassword(String username, String password) {
        loginPage.login(username, password);
    }

    @When("Admin login menggunakan kredensial valid")
    public void adminLoginMenggunakanKredensialValid() {
        loginPage.login(ConfigReader.get("admin.username"), ConfigReader.get("admin.password"));
    }

    @When("Admin submit form login kosong")
    public void adminSubmitFormLoginKosong() {
        loginPage.submitBlank();
    }

    @Then("Dashboard admin tampil")
    public void dashboardAdminTampil() {
        loginPage.assertLoginSuccess();
        dashboardPage.assertDashboardDisplayed();
    }

    @Then("Pesan error login tampil")
    public void pesanErrorLoginTampil() {
        loginPage.assertLoginFailedAlertDisplayed();
    }

    @Then("Validasi field login kosong tampil")
    public void validasiFieldLoginKosongTampil() {
        loginPage.assertBlankValidationDisplayed();
    }

    @Given("Admin sudah login di dashboard")
    public void adminSudahLoginDiDashboard() {
        loginPage.openLoginPage();
        loginPage.login(ConfigReader.get("admin.username"), ConfigReader.get("admin.password"));
        loginPage.assertLoginSuccess();
        dashboardPage.assertDashboardDisplayed();
    }

    @When("Admin klik tombol logout")
    public void adminKlikTombolLogout() {
        dashboardPage.clickLogout();
    }
}
