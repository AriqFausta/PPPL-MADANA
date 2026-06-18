Feature: About Section
  Sebagai admin, saya ingin mengelola konten About agar profil perusahaan pada website publik tetap relevan.

  @about @MI-13
  Scenario: MI-13 Admin membuka halaman manajemen About
    Given Admin membuka halaman manajemen About

  @about @MI-14
  Scenario: MI-14 Admin memperbarui konten About dengan data yang valid
    Given Admin membuka halaman manajemen About
    When Admin mengisi About dengan data valid
    And Admin menyimpan perubahan About
    Then About berhasil disimpan

  @about @MI-15
  Scenario: MI-15 Admin menyimpan About dengan deskripsi kosong
    Given Admin membuka halaman manajemen About
    When Admin mengisi About dengan data valid
    And Admin mengosongkan deskripsi About
    And Admin menyimpan perubahan About
    Then Validasi About tampil

  @about @MI-16
  Scenario: MI-16 Admin mengisi deskripsi di bawah batas minimum
    Given Admin membuka halaman manajemen About
    When Admin mengisi About dengan data valid
    And Admin mengisi deskripsi About di bawah batas minimum
    And Admin menyimpan perubahan About
    Then Validasi About tampil

  @about @MI-17
  Scenario: MI-17 Admin mengisi deskripsi tepat pada batas minimum
    Given Admin membuka halaman manajemen About
    When Admin mengisi About dengan data valid
    And Admin mengisi deskripsi About tepat pada batas minimum
    And Admin menyimpan perubahan About
    Then About berhasil disimpan

  @about @MI-18
  Scenario: MI-18 Admin mengisi deskripsi melebihi batas maksimum
    Given Admin membuka halaman manajemen About
    When Admin mengisi About dengan data valid
    And Admin mengisi deskripsi About melebihi batas maksimum
    And Admin menyimpan perubahan About
    Then Validasi About tampil

  @about @MI-19 @manual
  Scenario: MI-19 Admin mengunggah gambar About dengan format yang valid
    # Manual/not-automatable saat ini: halaman about.html pada project yang dikirim belum memiliki input upload gambar About.
    Given Admin membuka halaman manajemen About
    When Admin mengunggah gambar About berformat valid
    Then Gambar About berhasil tersimpan

  @about @MI-20 @manual
  Scenario: MI-20 Admin mengunggah gambar About dengan format yang tidak valid
    # Manual/not-automatable saat ini: halaman about.html pada project yang dikirim belum memiliki input upload gambar About.
    Given Admin membuka halaman manajemen About
    When Admin mengunggah gambar About berformat tidak valid
    Then Validasi format gambar About tampil

  @about @MI-21 @e2e
  Scenario: MI-21 Perubahan About tampil pada halaman publik
    Given Admin membuka halaman manajemen About
    When Admin mengisi About dengan data valid
    And Admin menyimpan perubahan About
    Then About berhasil disimpan
    And Perubahan About tampil pada halaman publik
