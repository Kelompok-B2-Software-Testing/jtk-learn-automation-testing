Feature: Quiz Results History – Data Aggregation
  Sebagai pengguna yang telah login di JTKLearn,
  saya ingin memverifikasi kebenaran data agregasi pada tabel riwayat kuis.

  Background:
    Given User telah membuka browser dan mengakses halaman login JTKLearn

  Scenario: TC-030-05 – Memverifikasi kebenaran data agregasi pada Halaman Inisialisasi
    When User memasukkan username dan password yang valid
    And User mengklik tombol Login
    Then User berhasil diarahkan ke halaman Dashboard
    And User membuka halaman riwayat kuis
    Then Data baris pada tabel Riwayat Kuis menampilkan kalkulasi yang benar
