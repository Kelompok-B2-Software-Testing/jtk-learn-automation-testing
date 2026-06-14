# JTK Learn – Web Automation Testing

Proyek otomasi pengujian web untuk platform **JTKLearn** menggunakan framework **Cucumber (BDD) + Selenium + JUnit** dengan arsitektur **Page Object Model (Page Factory)**.

> **SUT (System Under Test):** [https://polban-space.cloudias79.com/jtk-learn/](https://polban-space.cloudias79.com/jtk-learn/)

---

## Prerequisites

Pastikan perangkat kamu sudah memiliki:

| Software | Versi Minimum |
|---|---|
| Java JDK | 11+ |
| Apache Maven | 3.6+ |
| Google Chrome | Latest |
| Git | Latest |

---

## Clone & Setup

```bash
git clone <repo-url>
cd jtk-learn-automation-testing
cp .env.example .env
# Edit .env dan isi dengan akun JTKLearn milikmu
mvn clean install -DskipTests
```

---

## Setup Kredensial (Wajib Sebelum Run Test)

Setiap anggota tim harus mengatur kredensial **secara lokal** sebelum menjalankan test.

### Opsi 1: Linux / Mac

```bash
export $(cat .env | xargs) && mvn test
```

### Opsi 2: Windows CMD

```cmd
set JTKLEARN_USERNAME=email_kamu@gmail.com && set JTKLEARN_PASSWORD=password_kamu && mvn test
```

### Opsi 3: Windows PowerShell

```powershell
$env:JTKLEARN_USERNAME="email_kamu@gmail.com"; $env:JTKLEARN_PASSWORD="password_kamu"; mvn test
```

> ⚠️ **PENTING:** Jangan pernah commit file `.env` yang berisi kredensial asli ke GitHub!

---

## Run All Tests

```bash
mvn test
```

Atau menggunakan profile `automation`:

```bash
mvn test -Pautomation
```

---

## View Reports

Setelah test selesai, buka file laporan berikut:

| Laporan | Lokasi |
|---|---|
| Cucumber HTML Report | `target/cucumber-reports/cucumber.html` |
| Cucumber JSON Report | `target/cucumber-reports/cucumber.json` |
| Extent Report | `test-output/ExtentReport.html` |

---

## Project Structure

```
jtk-learn-automation-testing/
├── pom.xml                          # Maven dependencies & build config
├── README.md                        # Dokumentasi proyek (file ini)
├── CONTRIBUTING.md                  # Panduan kontribusi & workflow Git
├── .env.example                     # Template environment variables
├── .gitignore                       # File yang diabaikan Git
└── src/
    └── test/
        ├── java/
        │   └── com/
        │       └── jtklearn/
        │           ├── pages/               # Page Object classes
        │           │   ├── LoginPage.java
        │           │   ├── DashboardPage.java
        │           │   ├── QuizHistoryPage.java
        │           │   └── QuizHistoryDetailPage.java
        │           ├── steps/               # Step definitions (per anggota)
        │           │   ├── ais/
        │           │   │   ├── LoginPositiveSteps.java
        │           │   │   └── README.md
│               │   ├── krisna/
│               │   │   ├── LoginNegativeSteps.java
│               │   │   ├── QuizHistorySteps.java
│               │   │   └── README.md
        │           │   └── bimo/
        │           │       ├── LogoutSteps.java
        │           │       └── QuizHistorySteps.java
        │           ├── hooks/
        │           │   └── Hooks.java       # Setup/teardown & credential mgmt
        │           └── runner/
        │               └── TestRunner.java  # Cucumber runner configuration
        └── resources/
            ├── extent.properties            # ExtentReports config
            └── features/                    # Gherkin feature files
                ├── ais/
                │   ├── login_positive.feature
                │   └── README.md
                ├── krisna/
                │   ├── login_negative.feature
                │   ├── quiz_history.feature
                │   └── README.md
                └── bimo/
                    ├── logout.feature
                    └── quiz_history.feature
```

---

## Test Cases Covered

| TC ID | Anggota | Feature | Deskripsi | Status |
|---|---|---|---|---|---|
| TC 0.0.1 | Ais | Login Positive | Login berhasil dengan kredensial valid | ✅ Implemented |
| TC 0.0.2 | Krisna | Login Negative | Login gagal dengan username tidak terdaftar | ✅ Implemented |
| TC 2.0.1 | Bimo | Logout | Memverifikasi fungsi logout berhasil dilakukan | ✅ Implemented |
| TC 10 | Bimo | Quiz History | Memverifikasi fungsi navigasi tombol "Lihat Detail" | ✅ Implemented |
| TC-030-05 | Krisna | Quiz History | Memverifikasi kebenaran data agregasi pada halaman inisialisasi | ✅ Implemented |
| TBD | Ais | Fungsional (TBD) | Test case fungsional belum ditentukan | ⏳ Placeholder |

---

## Branch Strategy

```
main               → stable, hanya merge ketika semua test pass
├── feature/ais    → branch kerja Ais
├── feature/krisna → branch kerja Krisna
└── feature/bimo   → branch kerja Bimo
```

Lihat [CONTRIBUTING.md](CONTRIBUTING.md) untuk panduan lengkap workflow Git dan aturan kontribusi.

---

## Tim

| Anggota | Tanggung Jawab |
|---|---|
| Ais | TC Login (positive) + 1 TC Fungsional |
| Krisna | TC Login (negative) + 1 TC Fungsional |
| Bimo | TC Logout + TC Quiz Results History |
