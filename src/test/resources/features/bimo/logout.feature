Feature: Logout
  Sebagai pengguna yang telah login di JTKLearn,
  saya ingin dapat melakukan logout
  agar sesi saya berakhir dengan aman.

  Background:
    Given User telah membuka browser dan mengakses halaman login JTKLearn

  Scenario: TC 2.0.1 – Memverifikasi fungsi logout berhasil dilakukan
    Given User telah login dengan akun yang valid
    And User berada di halaman Dashboard
    When User mengklik ikon profil atau menu navigasi di pojok kanan atas
    And User mengklik tombol "Log out"
    Then Sesi pengguna berhasil diakhiri
    And Sistem menampilkan kembali halaman login JTKLearn
    And User tidak dapat mengakses halaman dashboard tanpa login ulang
