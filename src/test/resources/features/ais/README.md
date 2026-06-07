# Ais – Functional Test Case

Folder ini dipersiapkan untuk test case fungsional Ais.

## Yang perlu ditambahkan:
1. Buat file `functional_ais.feature` di folder ini
2. Buat file `FunctionalAisSteps.java` di `src/test/java/com/jtklearn/steps/ais/`
3. Tambahkan Page Object baru di `src/test/java/com/jtklearn/pages/` jika dibutuhkan

## Template feature file:
```gherkin
Feature: [Nama Fitur]

  Background:
    Given User telah membuka browser dan mengakses halaman login JTKLearn

  Scenario: TC [ID] – [Nama Skenario]
    Given User telah login dengan akun yang valid
    When [action]
    Then [expected result]
```
