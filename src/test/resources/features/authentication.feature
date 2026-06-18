Feature: Authentication
  Sebagai admin, saya ingin mengakses panel admin secara aman agar hanya pengguna valid yang dapat mengelola konten website.

  @authentication @AU-01
  Scenario: AU-01 Admin membuka halaman login
    Given Admin membuka halaman login
    Then Halaman login tampil

  @authentication @AU-02
  Scenario: AU-02 Admin login menggunakan kredensial yang valid
    Given Admin membuka halaman login
    When Admin login menggunakan kredensial valid
    Then Dashboard admin tampil

  @authentication @AU-03
  Scenario: AU-03 Admin login menggunakan email atau username yang tidak terdaftar
    Given Admin membuka halaman login
    When Admin login dengan username "notregistered@example.com" dan password "12345"
    Then Pesan error login tampil

  @authentication @AU-04
  Scenario: AU-04 Admin login menggunakan password yang salah
    Given Admin membuka halaman login
    When Admin login dengan username "admin" dan password "wrong-password"
    Then Pesan error login tampil

  @authentication @AU-05
  Scenario: AU-05 Admin login menggunakan format email yang tidak valid
    Given Admin membuka halaman login
    When Admin login dengan username "admin-email-tidak-valid" dan password "12345"
    Then Pesan error login tampil

  @authentication @AU-06
  Scenario: AU-06 Admin login dengan field kosong
    Given Admin membuka halaman login
    When Admin submit form login kosong
    Then Validasi field login kosong tampil

  @authentication @AU-07
  Scenario: AU-07 Admin login dengan password di bawah batas minimum
    Given Admin membuka halaman login
    When Admin login dengan username "admin" dan password "12"
    Then Pesan error login tampil

  @authentication @AU-08
  Scenario: AU-08 Admin logout dari dashboard
    Given Admin sudah login di dashboard
    When Admin klik tombol logout
    Then Halaman login tampil
