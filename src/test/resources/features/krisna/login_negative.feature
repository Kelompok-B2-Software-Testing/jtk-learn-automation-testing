Feature: Login – Negative Case
  Sebagai sistem JTKLearn,
  saya harus menolak login dengan kredensial yang tidak valid
  agar keamanan akun terjaga.

  Background:
    Given User telah membuka browser dan mengakses halaman login JTKLearn

  Scenario: TC 0.0.2 – Check login is unsuccessful with invalid credentials (username not registered)
    When User memasukkan username "indra" dan password "tes123"
    And User mengklik tombol Login
    Then Sistem menampilkan pesan notifikasi "Alamat email tidak ditemukan! Masukkan alamat email yang benar!"
    And User tetap berada di halaman login
