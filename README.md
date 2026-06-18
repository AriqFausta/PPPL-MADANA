# PPPL Selenium Cucumber Automation Testing

Project ini berisi automation testing untuk sistem manajemen website dari `pppl.zip` menggunakan:

- Java 21
- Maven
- Selenium WebDriver
- Cucumber BDD / Gherkin syntax
- JUnit Platform
- Page Object Model (POM)

## Isi Folder

```text
PPPL_Test_Suite_45_Test_Case.xlsx       # Test suite 45 test case + rekap
pom.xml                                 # Maven dependencies dan test runner config
src/test/resources/config.properties    # Base URL, browser, credential
src/test/resources/features/*.feature   # 45 skenario Gherkin
src/test/java/.../pages                 # Page Object Model
src/test/java/.../steps                 # Step definitions
src/test/java/.../hooks                 # Screenshot on failure + driver lifecycle
```

## Catatan Penting dari Source Code yang Diuji

Berdasarkan project yang dikirim:

1. Login admin memakai `username`, bukan email.
   - Username valid: `admin`
   - Password valid: `12345`
2. Halaman About belum memiliki field upload gambar.
3. Halaman Contact Info belum memiliki field URL media sosial.
4. Karena itu, 3 skenario diberi tag `@manual` dan tidak dijalankan oleh default runner:
   - MI-19 Upload gambar About format valid
   - MI-20 Upload gambar About format tidak valid
   - MI-52 Update tautan media sosial URL valid

Default runner memakai filter:

```java
@ConfigurationParameter(key = FILTER_TAGS_PROPERTY_NAME, value = "not @manual")
```

Jadi `mvn test` menjalankan 42 skenario otomatis dan tetap menyimpan total 45 test case dalam test suite.

## Setup Aplikasi yang Diuji

Jalankan dari project asli `pppl`:

```bash
cd backend
npm install
```

Import database MySQL dari file:

```text
backend/pad_pppl.sql
```

Pastikan `.env` backend sesuai, misalnya:

```env
DB_HOST=localhost
DB_USER=root
DB_PASSWORD=
DB_NAME=pad_pppl
DB_PORT=3306
SERVER_PORT=5000
```

Lalu jalankan server:

```bash
npm run dev
```

Cek aplikasi terbuka di:

```text
http://localhost:5000
http://localhost:5000/admin/login.html
```

## Cara Menjalankan Automation Test

Buka folder automation ini di IntelliJ IDEA sebagai Maven Project, lalu jalankan:

```bash
mvn test
```

Atau run class berikut dari IntelliJ:

```text
src/test/java/id/ac/pppl/testing/RunCucumberTest.java
```

## Konfigurasi Browser

Edit file:

```text
src/test/resources/config.properties
```

Contoh:

```properties
base.url=http://localhost:5000
browser=chrome
headless=false
admin.username=admin
admin.password=12345
explicit.wait=10
```

Untuk menjalankan headless:

```bash
mvn test -Dheadless=true
```

Untuk menjalankan browser lain:

```bash
mvn test -Dbrowser=edge
mvn test -Dbrowser=firefox
```

## Menjalankan Module Tertentu

Contoh menjalankan hanya Authentication:

```bash
mvn test -Dcucumber.filter.tags="@authentication"
```

Contoh menjalankan hanya E2E:

```bash
mvn test -Dcucumber.filter.tags="@e2e and not @manual"
```

## Output Report

Setelah test selesai, report dapat dilihat di:

```text
target/cucumber-report.html
target/cucumber-report.json
```

Jika skenario gagal, screenshot otomatis ditempelkan ke Cucumber scenario attachment.

## Catatan Perbaikan v3

Perbaikan berdasarkan log terbaru:

1. Validasi sukses Hero dan About tidak lagi bergantung pada toast, karena pada beberapa run Selenium tidak menemukan elemen toast walaupun tombol Save sudah berhasil diklik. Validasi sekarang dilakukan dengan reload halaman admin lalu memastikan value input tersimpan.
2. Validasi publik Service diarahkan ke halaman `pages/services-pages.html` dan mengecek semua halaman pagination. Halaman home hanya menampilkan 6 service pertama, sehingga service baru yang berada di urutan bawah tidak selalu tampil di homepage.
