package id.ac.pppl.testing.pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;

public class PublicHomePage extends BasePage {
    public void openHomePage() {
        open("/");
    }

    public void openPublicServicesPage() {
        open("/pages/services-pages.html");
    }

    public void assertHeroDisplayed(String title, String description, String tagline) {
        waitUntilAnyTextPresent(title);
        Assertions.assertTrue(pageContains(description), "Deskripsi Hero tidak tampil di halaman publik.");
        Assertions.assertTrue(pageContains(tagline), "Tagline Hero tidak tampil di halaman publik.");
    }

    public void assertAboutDisplayed(String title, String description) {
        waitUntilAnyTextPresent(title);
        Assertions.assertTrue(pageContains(description), "Konten About tidak tampil di halaman publik.");
    }

    public void assertServiceDisplayed(String serviceName, String description) {
        waitUntilAnyTextPresent(serviceName);
        Assertions.assertTrue(pageContains(description), "Deskripsi service tidak tampil di halaman publik.");
    }

    public void assertServiceDisplayedOnAnyPublicPage(String serviceName, String description) {
        // Halaman home hanya melakukan render services.slice(0, 6).
        // Oleh karena itu validasi publik diarahkan ke halaman Services penuh dan menelusuri pagination.
        pause(1000);

        int totalPages = 1;
        Object pageCount = ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "return document.querySelectorAll('#pagination button.pagination-number, #pagination button.pagination-number-active').length || 1;"
        );
        if (pageCount instanceof Number number) {
            totalPages = Math.max(1, number.intValue());
        }

        for (int page = 1; page <= totalPages; page++) {
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                    "if (typeof window.goToPage === 'function') { window.goToPage(arguments[0]); }", page
            );
            pause(600);
            if (bodyContains(serviceName) && bodyContains(description)) {
                return;
            }
        }

        Assertions.fail("Service tidak tampil pada halaman publik Services: " + serviceName);
    }

    public void assertContactDisplayed(String address, String email, String phone) {
        waitUntilAnyTextPresent(address);
        Assertions.assertTrue(pageContains(email), "Email kontak tidak tampil di halaman publik.");
        Assertions.assertTrue(pageContains(phone), "Nomor telepon tidak tampil di halaman publik.");
    }

    public void assertContactSectionVisible() {
        assertElementVisible(By.id("contact"), "Section Contact publik tidak tampil.");
    }
}
