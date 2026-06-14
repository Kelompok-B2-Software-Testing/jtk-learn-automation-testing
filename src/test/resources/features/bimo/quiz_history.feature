Feature: Quiz Results History
  Sebagai pengguna yang telah login di JTKLearn,
  saya ingin dapat melihat riwayat hasil kuis
  dan menavigasi ke detail kuis yang spesifik.

  Background:
    Given User telah membuka browser dan mengakses halaman login JTKLearn

  Scenario: TC 10 – Memverifikasi fungsi navigasi tombol "Lihat Detail"
    Given User telah login dengan akun yang valid
    And User berada di halaman inisialisasi riwayat kuis
    When User mengklik tombol "Lihat Detail" pada baris "Cara berkokok yang benar"
    Then Sistem berpindah ke halaman Detail Riwayat Kuis untuk "Cara berkokok yang benar"
