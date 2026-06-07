Feature: Login – Positive Case
  Sebagai pengguna terdaftar JTKLearn,
  saya ingin dapat login dengan kredensial yang valid
  agar dapat mengakses fitur pembelajaran.

  Background:
    Given User telah membuka browser dan mengakses halaman login JTKLearn

  Scenario: TC 0.0.1 – Login berhasil dengan kredensial valid
    When User memasukkan username dan password yang valid
    And User mengklik tombol Login
    Then User berhasil diarahkan ke halaman Dashboard
    And User dapat melihat navigasi dashboard
