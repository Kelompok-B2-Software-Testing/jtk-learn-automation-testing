# Krisna – Functional Test Case

Folder ini dipersiapkan untuk test case fungsional Krisna.

## Yang perlu ditambahkan:
1. Buat file `functional_krisna.feature` di folder ini
2. Buat file `FunctionalKrisnaSteps.java` di `src/test/java/com/jtklearn/steps/krisna/`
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
