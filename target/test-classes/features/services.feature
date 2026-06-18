Feature: Services Section
  Sebagai admin, saya ingin mengelola layanan agar informasi service yang tampil di website publik selalu mutakhir.

  @services @SV-01
  Scenario: SV-01 Admin membuka halaman manajemen Service
    Given Admin membuka halaman manajemen Service

  @services @SV-02
  Scenario: SV-02 Admin menambahkan layanan baru dengan data yang valid
    Given Admin membuka halaman manajemen Service
    When Admin membuka modal tambah Service
    And Admin mengisi Service dengan data valid
    And Admin menyimpan Service
    Then Service berhasil disimpan

  @services @SV-03
  Scenario: SV-03 Admin menambahkan layanan tanpa nama layanan
    Given Admin membuka halaman manajemen Service
    When Admin membuka modal tambah Service
    And Admin mengisi Service tanpa nama layanan
    And Admin menyimpan Service
    Then Validasi Service tampil

  @services @SV-04
  Scenario: SV-04 Admin mengisi nama layanan di bawah batas minimum
    Given Admin membuka halaman manajemen Service
    When Admin membuka modal tambah Service
    And Admin mengisi nama Service di bawah batas minimum
    And Admin menyimpan Service
    Then Validasi Service tampil

  @services @SV-05
  Scenario: SV-05 Admin mengisi nama layanan tepat pada batas minimum
    Given Admin membuka halaman manajemen Service
    When Admin membuka modal tambah Service
    And Admin mengisi nama Service tepat pada batas minimum
    And Admin menyimpan Service
    Then Service berhasil disimpan

  @services @SV-06
  Scenario: SV-06 Admin mengisi nama layanan melebihi batas maksimum
    Given Admin membuka halaman manajemen Service
    When Admin membuka modal tambah Service
    And Admin mengisi nama Service melebihi batas maksimum
    And Admin menyimpan Service
    Then Validasi Service tampil

  @services @SV-07
  Scenario: SV-07 Admin mengisi deskripsi layanan di bawah batas minimum
    Given Admin membuka halaman manajemen Service
    When Admin membuka modal tambah Service
    And Admin mengisi deskripsi Service di bawah batas minimum
    And Admin menyimpan Service
    Then Validasi Service tampil

  @services @SV-08
  Scenario: SV-08 Admin mengedit layanan yang sudah ada
    Given Admin memiliki layanan sementara
    When Admin mengedit layanan sementara
    Then Layanan hasil edit tampil

  @services @SV-09
  Scenario: SV-09 Admin menghapus layanan dengan konfirmasi
    Given Admin memiliki layanan sementara
    When Admin menghapus layanan sementara dengan konfirmasi
    Then Layanan sementara terhapus

  @services @SV-10
  Scenario: SV-10 Admin membatalkan penghapusan layanan
    Given Admin memiliki layanan sementara
    When Admin membatalkan penghapusan layanan sementara
    Then Layanan sementara tetap tampil

  @services @SV-11 @e2e
  Scenario: SV-11 Layanan baru tampil pada halaman publik
    Given Admin membuka halaman manajemen Service
    When Admin membuka modal tambah Service
    And Admin mengisi Service dengan data valid
    And Admin menyimpan Service
    Then Service berhasil disimpan
    And Layanan baru tampil pada halaman publik
