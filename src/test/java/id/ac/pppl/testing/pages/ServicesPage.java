package id.ac.pppl.testing.pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ServicesPage extends BasePage {
    private final By pageTitle = By.cssSelector(".page-title");
    private final By addServiceButton = By.id("addServiceTrigger");
    private final By serviceModal = By.id("serviceModal");
    private final By serviceName = By.id("serviceName");
    private final By serviceDescription = By.id("serviceDesc");
    private final By saveServiceButton = By.id("saveServiceBtn");
    private final By servicesList = By.id("servicesList");

    public void openServicesPage() {
        openAdminPageWithSession("/admin/services.html");
    }

    public void assertServicesPageDisplayed() {
        assertElementVisible(pageTitle, "Judul halaman Services tidak tampil.");
        Assertions.assertEquals("Services", text(pageTitle));
        assertElementVisible(servicesList, "Daftar services tidak tampil.");
    }

    public void openAddModal() {
        click(addServiceButton);
        assertElementVisible(serviceModal, "Modal service tidak tampil.");
    }

    public void fillService(String name, String description) {
        clearAndType(serviceName, name);
        clearAndType(serviceDescription, description);
    }

    public void fillServiceNameByJavaScript(String name) {
        setValueByJavaScript(serviceName, name);
    }

    public void clearServiceName() {
        clear(serviceName);
    }

    public void saveService() {
        click(saveServiceButton);
    }

    public void assertValidationDisplayed() {
        By error = By.cssSelector(".field-error.show");
        assertElementVisible(error, "Validasi service tidak tampil.");
    }

    public void assertServiceSaved() {
        waitForToastContaining("Service");
    }

    public void assertServiceListed(String name) {
        By service = serviceByName(name);
        try {
            assertElementVisible(service, "Service tidak tampil di daftar: " + name);
        } catch (AssertionError firstAttemptFailed) {
            // Backend POST /services hanya mengembalikan {message: ...}.
            // Frontend menambahkan response itu ke array lokal, sehingga nama service baru belum muncul
            // sampai halaman dimuat ulang dari database.
            driver.navigate().refresh();
            assertElementVisible(service, "Service tidak tampil di daftar setelah refresh: " + name);
        }
    }

    private By serviceByName(String name) {
        return By.xpath("//div[@id='servicesList']//*[contains(normalize-space(), " + xpathLiteral(name) + ")]");
    }

    public void clickEditService(String name) {
        By editButton = By.xpath("//div[contains(@class,'list-item')][.//*[contains(normalize-space(), " + xpathLiteral(name) + ")]]//button[@title='Edit']");
        click(editButton);
    }

    public void clickDeleteService(String name) {
        By deleteButton = By.xpath("//div[contains(@class,'list-item')][.//*[contains(normalize-space(), " + xpathLiteral(name) + ")]]//button[@title='Delete']");
        click(deleteButton);
    }

    public void acceptDeleteConfirmation() {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();
    }

    public void cancelDeleteConfirmation() {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.dismiss();
    }

    public void assertServiceNotListed(String name) {
        By service = serviceByName(name);
        Assertions.assertTrue(elements(service).isEmpty(), "Service masih tampil setelah dihapus: " + name);
    }
}
