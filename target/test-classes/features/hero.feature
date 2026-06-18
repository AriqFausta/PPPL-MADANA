Feature: Hero Section
  Sebagai admin, saya ingin mengelola Hero Section agar informasi utama pada halaman publik selalu sesuai.

  @hero @HR-01
  Scenario: HR-01 Admin membuka halaman manajemen Hero
    Given Admin membuka halaman manajemen Hero

  @hero @HR-02
  Scenario: HR-02 Admin memperbarui Hero Section dengan data yang valid
    Given Admin membuka halaman manajemen Hero
    When Admin mengisi Hero dengan data valid
    And Admin menyimpan perubahan Hero
    Then Hero berhasil disimpan

  @hero @HR-03
  Scenario: HR-03 Admin menyimpan Hero dengan form kosong
    Given Admin membuka halaman manajemen Hero
    When Admin mengosongkan form Hero
    And Admin menyimpan perubahan Hero
    Then Validasi Hero tampil

  @hero @HR-04
  Scenario: HR-04 Admin menyimpan Hero dengan data yang tidak valid
    Given Admin membuka halaman manajemen Hero
    When Admin mengisi Hero dengan data tidak valid
    And Admin menyimpan perubahan Hero
    Then Validasi Hero tampil

  @hero @HR-05 @e2e
  Scenario: HR-05 Perubahan Hero tampil pada halaman publik
    Given Admin membuka halaman manajemen Hero
    When Admin mengisi Hero dengan data valid
    And Admin menyimpan perubahan Hero
    Then Hero berhasil disimpan
    And Perubahan Hero tampil pada halaman publik
