Feature: Contact Section
  Sebagai admin, saya ingin mengelola informasi kontak agar pengunjung mendapatkan alamat, email, dan nomor telepon terbaru.

  @contact @MI-42
  Scenario: MI-42 Admin membuka halaman manajemen Contact
    Given Admin membuka halaman manajemen Contact

  @contact @MI-43
  Scenario: MI-43 Admin memperbarui informasi kontak dengan data yang valid
    Given Admin membuka halaman manajemen Contact
    When Admin mengisi Contact dengan data valid
    And Admin menyimpan perubahan Contact
    Then Contact berhasil disimpan

  @contact @MI-44
  Scenario: MI-44 Admin menyimpan Contact dengan alamat kosong
    Given Admin membuka halaman manajemen Contact
    When Admin mengisi Contact dengan data valid
    And Admin mengosongkan alamat Contact
    And Admin menyimpan perubahan Contact
    Then Validasi Contact tampil

  @contact @MI-45
  Scenario: MI-45 Admin mengisi email kontak dengan format yang valid
    Given Admin membuka halaman manajemen Contact
    When Admin mengisi Contact dengan data valid
    And Admin mengisi email kontak valid
    And Admin menyimpan perubahan Contact
    Then Contact berhasil disimpan

  @contact @MI-46
  Scenario: MI-46 Admin mengisi email kontak tanpa simbol at
    Given Admin membuka halaman manajemen Contact
    When Admin mengisi Contact dengan data valid
    And Admin mengisi email kontak tanpa simbol at
    And Admin menyimpan perubahan Contact
    Then Validasi Contact tampil

  @contact @MI-47
  Scenario: MI-47 Admin mengisi nomor telepon di bawah batas minimum
    Given Admin membuka halaman manajemen Contact
    When Admin mengisi Contact dengan data valid
    And Admin mengisi nomor telepon di bawah batas minimum
    And Admin menyimpan perubahan Contact
    Then Validasi Contact tampil

  @contact @MI-48
  Scenario: MI-48 Admin mengisi nomor telepon tepat pada batas minimum
    Given Admin membuka halaman manajemen Contact
    When Admin mengisi Contact dengan data valid
    And Admin mengisi nomor telepon tepat pada batas minimum
    And Admin menyimpan perubahan Contact
    Then Contact berhasil disimpan

  @contact @MI-49
  Scenario: MI-49 Admin mengisi nomor telepon tepat pada batas maksimum
    Given Admin membuka halaman manajemen Contact
    When Admin mengisi Contact dengan data valid
    And Admin mengisi nomor telepon tepat pada batas maksimum
    And Admin menyimpan perubahan Contact
    Then Contact berhasil disimpan

  @contact @MI-50
  Scenario: MI-50 Admin mengisi nomor telepon melebihi batas maksimum
    Given Admin membuka halaman manajemen Contact
    When Admin mengisi Contact dengan data valid
    And Admin mengisi nomor telepon melebihi batas maksimum
    And Admin menyimpan perubahan Contact
    Then Validasi Contact tampil

  @contact @MI-51
  Scenario: MI-51 Admin mengisi nomor telepon menggunakan huruf
    Given Admin membuka halaman manajemen Contact
    When Admin mengisi Contact dengan data valid
    And Admin mengisi nomor telepon menggunakan huruf
    And Admin menyimpan perubahan Contact
    Then Validasi Contact tampil

  @contact @MI-52 @manual
  Scenario: MI-52 Admin memperbarui tautan media sosial dengan URL yang valid
    # Manual/not-automatable saat ini: halaman contact-info.html pada project yang dikirim belum memiliki field URL media sosial.
    Given Admin membuka halaman manajemen Contact
    When Admin memperbarui tautan media sosial dengan URL valid
    Then Tautan media sosial berhasil tersimpan

  @contact @MI-53 @e2e
  Scenario: MI-53 Informasi kontak terbaru tampil pada halaman publik
    Given Admin membuka halaman manajemen Contact
    When Admin mengisi Contact dengan data valid
    And Admin menyimpan perubahan Contact
    Then Contact berhasil disimpan
    And Informasi kontak terbaru tampil pada halaman publik
