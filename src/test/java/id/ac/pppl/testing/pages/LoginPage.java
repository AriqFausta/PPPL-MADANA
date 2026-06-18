package id.ac.pppl.testing.pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {
    private final By usernameInput = By.id("username");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.id("loginBtn");
    private final By loginAlert = By.id("loginAlert");
    private final By successAlert = By.id("successAlert");
    private final By usernameError = By.id("usernameError");
    private final By passwordError = By.id("passwordError");
    private final By title = By.cssSelector(".login-title");

    public void openLoginPage() {
        open("/admin/login.html");
    }

    public void login(String username, String password) {
        clearAndType(usernameInput, username);
        clearAndType(passwordInput, password);
        click(loginButton);
    }

    public void submitBlank() {
        clear(usernameInput);
        clear(passwordInput);
        click(loginButton);
    }

    public void assertLoginPageDisplayed() {
        assertElementVisible(usernameInput, "Input username tidak tampil.");
        assertElementVisible(passwordInput, "Input password tidak tampil.");
        assertElementVisible(loginButton, "Tombol login tidak tampil.");
        Assertions.assertTrue(text(title).contains("Welcome"), "Judul login tidak sesuai.");
    }

    public void assertLoginFailedAlertDisplayed() {
        assertElementVisible(loginAlert, "Alert login gagal tidak tampil.");
        Assertions.assertTrue(text(loginAlert).contains("Username atau password salah"), "Pesan error login tidak sesuai.");
    }

    public void assertBlankValidationDisplayed() {
        assertElementVisible(usernameError, "Validasi username kosong tidak tampil.");
        assertElementVisible(passwordError, "Validasi password kosong tidak tampil.");
    }

    public void assertLoginSuccess() {
        assertElementVisible(successAlert, "Alert login berhasil tidak tampil.");
    }
}
