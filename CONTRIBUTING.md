# Contributing – JTK Learn Automation Testing

Panduan kontribusi untuk proyek Web Automation Testing JTKLearn.

---

## Branch Strategy

```
main               → stable, hanya merge ketika semua test pass
├── feature/ais    → branch kerja Ais
├── feature/krisna → branch kerja Krisna
└── feature/bimo   → branch kerja Bimo
```

---

## Workflow per Anggota

### 1. Clone Repository

```bash
git clone <repo-url>
cd jtk-learn-automation-testing
```

### 2. Pindah ke Branch Sendiri

```bash
git checkout -b feature/<nama>
```

Contoh:
```bash
git checkout -b feature/ais
git checkout -b feature/krisna
git checkout -b feature/bimo
```

### 3. Setup Kredensial Lokal

```bash
cp .env.example .env
# Buka .env dan isi dengan akun JTKLearn milikmu
```

> ⚠️ **PENTING:** File `.env` sudah termasuk di `.gitignore`. JANGAN pernah commit file ini!

### 4. Kerjakan File Milikmu

Lihat tabel **File Ownership** di bawah. Kerjakan **hanya** file yang menjadi tanggung jawabmu.

### 5. Commit Perubahan

```bash
git add .
git commit -m "feat(<nama>): deskripsi perubahan"
```

Contoh:
```bash
git commit -m "feat(ais): implement login positive step definitions"
git commit -m "feat(krisna): add login negative test scenario"
git commit -m "feat(bimo): implement logout and quiz history steps"
```

### 6. Push ke Remote

```bash
git push origin feature/<nama>
```

### 7. Buat Pull Request

Setelah test lokal berhasil, buat Pull Request (PR) ke branch `main` melalui GitHub.

---

## File Ownership (Hindari Konflik)

| Anggota | File yang Dikerjakan |
|---|---|
| Ais | `steps/ais/*`, `features/ais/*`, `pages/LoginPage.java` |
| Krisna | `steps/krisna/*`, `features/krisna/*` |
| Bimo | `steps/bimo/*`, `features/bimo/*`, `pages/DashboardPage.java`, `pages/QuizHistoryPage.java`, `pages/QuizHistoryDetailPage.java` |
| **Semua** | ⚠️ **JANGAN** edit `Hooks.java`, `TestRunner.java`, `pom.xml` tanpa diskusi kelompok terlebih dahulu |

---

## Menambahkan Test Case Fungsional Baru

### Untuk Ais:

1. Buat file `functional_ais.feature` di `src/test/resources/features/ais/`
2. Buat file `FunctionalAisSteps.java` di `src/test/java/com/jtklearn/steps/ais/`
3. Tambahkan Page Object baru di `src/test/java/com/jtklearn/pages/` jika dibutuhkan

### Untuk Krisna:

1. Buat file `functional_krisna.feature` di `src/test/resources/features/krisna/`
2. Buat file `FunctionalKrisnaSteps.java` di `src/test/java/com/jtklearn/steps/krisna/`
3. Tambahkan Page Object baru di `src/test/java/com/jtklearn/pages/` jika dibutuhkan

### Template Feature File:

```gherkin
Feature: [Nama Fitur]

  Background:
    Given User telah membuka browser dan mengakses halaman login JTKLearn

  Scenario: TC [ID] – [Nama Skenario]
    Given User telah login dengan akun yang valid
    When [action]
    Then [expected result]
```

---

## Aturan Keamanan Kredensial

| Status | Aturan |
|---|---|
| ✅ Boleh | Menyimpan akun di file `.env` lokal |
| ✅ Boleh | Commit file `.env.example` (tanpa nilai asli) |
| ❌ **DILARANG** | Commit file `.env` ke GitHub |
| ❌ **DILARANG** | Menulis username/password langsung di file `.java` atau `.feature` |

---

## Menjalankan Test Secara Lokal

### Linux / Mac

```bash
export $(cat .env | xargs) && mvn test
```

### Windows CMD

```cmd
set JTKLEARN_USERNAME=xxx && set JTKLEARN_PASSWORD=xxx && mvn test
```

### Windows PowerShell

```powershell
$env:JTKLEARN_USERNAME="xxx"; $env:JTKLEARN_PASSWORD="xxx"; mvn test
```

---

## Konvensi Commit Message

Format: `feat(<nama>): deskripsi perubahan`

Contoh:
- `feat(ais): implement login positive test case`
- `feat(krisna): add negative login scenario with invalid username`
- `feat(bimo): implement logout verification steps`
- `fix(bimo): update quiz history page locator`
- `docs: update README with new test cases`
