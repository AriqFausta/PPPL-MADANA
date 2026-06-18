package id.ac.pppl.testing.pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;

public class ContactPage extends BasePage {
    private final By pageTitle = By.cssSelector(".page-title");
    private final By officeAddress = By.id("officeAddress");
    private final By contactEmail = By.id("contactEmail");
    private final By contactPhone = By.id("contactPhone");
    private final By saveButton = By.id("saveBtn");

    public void openContactPage() {
        openAdminPageWithSession("/admin/contact-info.html");
    }

    public void assertContactPageDisplayed() {
        assertElementVisible(pageTitle, "Judul halaman Contact Info tidak tampil.");
        Assertions.assertEquals("Contact Info", text(pageTitle));
        assertElementVisible(officeAddress, "Input alamat tidak tampil.");
    }

    public void fillContact(String address, String email, String phone) {
        clearAndType(officeAddress, address);
        clearAndType(contactEmail, email);
        clearAndType(contactPhone, phone);
    }

    public void clearAddress() {
        clear(officeAddress);
    }

    public void setEmail(String email) {
        clearAndType(contactEmail, email);
    }

    public void setPhone(String phone) {
        clearAndType(contactPhone, phone);
    }

    public void save() {
        click(saveButton);
    }

    public void assertSaved() {
        waitForToastContaining("Contact info saved successfully");
    }

    public void assertValidationDisplayed() {
        By error = By.cssSelector(".field-error.show");
        assertElementVisible(error, "Validasi Contact tidak tampil.");
    }
}
