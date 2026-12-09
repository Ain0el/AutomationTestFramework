# Automation Test Framework (Web UI + API)

![Automation Test](https://github.com/Ain0el/AutomationTestFramework/actions/workflows/automation-test.yml/badge.svg)

Final project automation testing yang menggabungkan **Web UI testing** (Demoblaze) dan **API testing** (DummyAPI) dalam satu repository. Semua test case ditulis dalam format **Gherkin** dan dijalankan dengan **Cucumber**.

## Tools & Library

| Kebutuhan | Tool / Library |
|---|---|
| Bahasa | Java 17 |
| Build tool | Gradle |
| BDD | Cucumber JVM 7 (Gherkin, PicoContainer) |
| Web UI | Selenium WebDriver 4 + Chrome |
| API | Rest Assured 5 + JSON Schema Validator |
| Assertion | AssertJ |
| CI | GitHub Actions |

## Target Test

- **Web UI:** [Demoblaze](https://www.demoblaze.com/)
- **API:** [DummyAPI](https://dummyapi.io/docs) (User: get by ID, create, update, delete, dan Tag: get list)

## Struktur Project

```
.
├── .github/workflows/automation-test.yml   # GitHub Actions
├── build.gradle                            # dependency + task apiTest & webTest
└── src/test
    ├── java/com/ainyl/automation
    │   ├── api
    │   │   ├── client/                     # Endpoints, BaseApiClient, UserApiClient, TagApiClient
    │   │   └── model/                      # UserPayload (request body)
    │   ├── web
    │   │   ├── driver/                     # DriverFactory
    │   │   ├── pages/                      # BasePage, HomePage, ProductPage, CartPage
    │   │   └── components/                 # NavigationBar, LoginModal, SignUpModal, PlaceOrderModal
    │   ├── stepdefinitions
    │   │   ├── api/                        # step + hooks + context untuk API
    │   │   └── web/                        # step + hooks + context untuk Web
    │   └── support/                        # ConfigReader, TestDataGenerator
    └── resources
        ├── features
        │   ├── api/                        # user.feature, tag.feature
        │   └── web/                        # authentication, product, cart, checkout
        ├── schemas/                        # JSON schema untuk validasi response API
        ├── config.properties
        └── cucumber.properties
```

Code, step definitions, dan feature untuk **API** dan **Web** dipisah dalam package/folder masing-masing.

## Cara Menjalankan

### Prasyarat

- **JDK 17** (JDK 25 belum didukung oleh Gradle versi yang dipakai)
- Google Chrome (driver diunduh otomatis oleh Selenium Manager)
- Gradle tidak perlu diinstal, project sudah memakai Gradle Wrapper

### Perintah

Windows (cmd atau PowerShell):

```bash
gradlew.bat apiTest
gradlew.bat webTest
gradlew.bat webTest -Pheadless=true
gradlew.bat allTests --continue
```

Linux / macOS / Git Bash:

```bash
./gradlew apiTest
./gradlew webTest
./gradlew webTest -Pheadless=true
./gradlew allTests --continue
```

| Perintah | Fungsi |
|---|---|
| `apiTest` | Semua scenario ber-tag `@api` |
| `webTest` | Semua scenario ber-tag `@web` (browser tampil) |
| `-Pheadless=true` | Menjalankan `webTest` tanpa membuka jendela browser |
| `allTests --continue` | Menjalankan keduanya, walau salah satu gagal |

### Perintah

```bash
# Semua scenario ber-tag @api
gradle apiTest

# Semua scenario ber-tag @web (browser tampil)
gradle webTest

# @web tanpa membuka jendela browser (headless)
gradle webTest -Pheadless=true

# Keduanya sekaligus
gradle allTests --continue
```

Kalau pakai wrapper, ganti `gradle` dengan `./gradlew` (Windows: `gradlew.bat`).

### Konfigurasi

Nilai default ada di `src/test/resources/config.properties` dan bisa di-override lewat environment variable:

| Key | Env variable | Default |
|---|---|---|
| `web.base.url` | `WEB_BASE_URL` | https://www.demoblaze.com |
| `web.headless` | `WEB_HEADLESS` | false |
| `web.timeout.seconds` | `WEB_TIMEOUT_SECONDS` | 15 |
| `api.base.url` | `API_BASE_URL` | https://dummyapi.io/data/v1 |
| `api.app.id` | `API_APP_ID` | app-id dari tugas |

Contoh (PowerShell):

```powershell
$env:API_APP_ID = "app-id-kamu"
gradle apiTest
```

## Report

Setiap task menghasilkan report HTML dan JSON:

| Task | HTML | JSON |
|---|---|---|
| `apiTest` | `build/reports/cucumber/api/cucumber.html` | `build/reports/cucumber/api/cucumber.json` |
| `webTest` | `build/reports/cucumber/web/cucumber.html` | `build/reports/cucumber/web/cucumber.json` |

Kalau scenario Web gagal, screenshot otomatis ditempel di report.

## Skenario Test

### API (`@api`)

| Fitur | Skenario |
|---|---|
| User | Create user (valid) · Get user by ID · Update nama · Delete user lalu pastikan 404 |
| User (negatif) | Create tanpa `firstName` / `lastName` / `email` · Email sudah dipakai · ID tidak valid / tidak ditemukan · Tanpa `app-id` · `app-id` salah |
| Tag | Get list of tags · Tanpa `app-id` |

**Validasi response API** dilakukan berlapis:

1. Status code
2. Struktur response dengan **JSON Schema** (`src/test/resources/schemas`)
3. Isi field (id, nama, email sesuai request)
4. Kode error pada kasus negatif (contoh: `BODY_NOT_VALID`, `RESOURCE_NOT_FOUND`)
5. Response time

User yang dibuat selama test otomatis dihapus lagi oleh hook `@After`.

### Web (`@web`)

| Fitur | Skenario |
|---|---|
| Authentication | Sign up · Sign up username sudah ada · Login valid · Login password salah · Login input tidak valid (outline) · Logout |
| Product | Filter kategori Phones / Laptops / Monitors · Detail produk |
| Cart | Tambah produk · Tambah beberapa produk dan cek total · Hapus produk |
| Checkout | Place order lengkap · Place order dengan form kosong |

Akun untuk test login dibuat baru setiap scenario (username acak), jadi test tidak bergantung pada akun tertentu.

## Desain Framework

- **Page Object Model:** setiap halaman/komponen punya class sendiri berisi locator dan aksi. Step definition hanya memanggil method page, tidak menyentuh locator langsung.
- **Locator:** mengutamakan `id` dan atribut yang stabil (contoh `#loginusername`, `button[onclick='logIn()']`), XPath hanya untuk elemen dinamis seperti produk dan baris cart.
- **Explicit wait:** semua interaksi lewat helper di `BasePage` (tidak ada `Thread.sleep`).
- **Shared state:** `ApiContext` dan `WebContext` dibagikan antar step lewat PicoContainer, dibuat baru untuk setiap scenario.

## GitHub Actions

Workflow: `.github/workflows/automation-test.yml`

- **Manual trigger** (`workflow_dispatch`): pilih jenis test `all`, `api`, atau `web` dari tab *Actions → Run workflow*.
- **Pull Request:** API test dan Web test berjalan otomatis.
- Report Cucumber (HTML + JSON) diunggah sebagai artifact `api-test-report` dan `web-test-report`, juga saat test gagal.

## Catatan

- Demoblaze dan DummyAPI adalah layanan publik, jadi kadang lambat atau datanya berubah. Kalau ada test yang gagal tanpa perubahan kode, jalankan ulang dan cek report.
- Data tag di DummyAPI diisi banyak orang dan berisi nilai kotor (misalnya `null` dan string kosong). Karena itu validasi tag hanya mengecek bentuk response dan memastikan daftarnya tidak kosong, bukan memaksa semua tag bersih.
- Isi keranjang Demoblaze dimuat lewat AJAX. Test checkout menunggu total keranjang sesuai sebelum order, supaya tidak ada order dengan Amount 0 di lingkungan yang lebih lambat seperti GitHub Actions.
- Kalau Demoblaze tidak bisa diakses, `web.base.url` bisa diarahkan ke target lain, tetapi locator dan skenario perlu disesuaikan.