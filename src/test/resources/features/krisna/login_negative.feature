Feature: Login – Negative Case
  Sebagai sistem JTKLearn,
  saya harus menolak login dengan kredensial yang tidak valid
  agar keamanan akun terjaga.

  Background:
    Given User telah membuka browser dan mengakses halaman login JTKLearn

  Scenario: TC 0.0.2 – Login gagal dengan username tidak terdaftar
    When User memasukkan username "user_tidak_ada@gmail.com" dan password "wrongpassword"
    And User mengklik tombol Login
    Then Sistem menampilkan pesan notifikasi login gagal
    And User tetap berada di halaman login
