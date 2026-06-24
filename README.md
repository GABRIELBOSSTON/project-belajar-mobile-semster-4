# Android Fragment Checkout

![Android](https://img.shields.io/badge/Platform-Android-3DDC84?logo=android&logoColor=white)
![Java](https://img.shields.io/badge/Language-Java-ED8B00?logo=openjdk&logoColor=white)
![Gradle](https://img.shields.io/badge/Build-Gradle-02303A?logo=gradle&logoColor=white)
![Status](https://img.shields.io/badge/Status-Learning%20Project-blue)

Android Fragment Checkout adalah proyek latihan aplikasi Android sederhana untuk mempelajari perpindahan data dan navigasi antarmuka menggunakan Fragment.

Proyek ini saya buat ketika menempuh semester 4, saat mulai mempelajari pengembangan aplikasi mobile dengan Android Studio. Fokus utama proyek adalah memahami struktur aplikasi Android, penggunaan Java dan XML, serta komunikasi data antar-Fragment.

## Tujuan Pembelajaran

Melalui proyek ini, saya mempelajari:

- Struktur dasar proyek Android
- Pembuatan antarmuka menggunakan XML Layout
- Penggunaan Activity dan Fragment
- Pengambilan data dari komponen input
- Pengiriman data menggunakan `Bundle`
- Navigasi dan transaksi antar-Fragment
- Konfigurasi proyek menggunakan Gradle

## Alur Aplikasi

1. Pengguna memasukkan nama produk.
2. Pengguna memasukkan jumlah produk.
3. Pengguna menekan tombol **Checkout**.
4. Data dikirim ke halaman detail.
5. Aplikasi menampilkan nama produk dan jumlah pembelian.

## Fitur

- Form input nama produk
- Form input jumlah produk
- Tombol checkout
- Halaman detail pembelian
- Pengiriman data antar-Fragment
- Tampilan sederhana menggunakan XML Layout

## Teknologi

| Bagian | Teknologi |
| --- | --- |
| Platform | Android |
| Bahasa | Java |
| Antarmuka | XML Layout |
| Komponen | AndroidX Activity dan Fragment |
| Layout | ConstraintLayout dan LinearLayout |
| Build system | Gradle Kotlin DSL |

## Struktur Proyek

```text
app/src/main/
|-- java/com/example/projectab3/
|   |-- MainActivity.java
|   |-- InputFragment.java
|   `-- DetailFragment.java
|-- res/layout/
|   |-- activity_main.xml
|   |-- fragment_input.xml
|   `-- fragment_detail.xml
`-- AndroidManifest.xml
```

## Komponen Utama

### `MainActivity`

Activity utama yang menjadi container untuk menampilkan Fragment.

### `InputFragment`

Menampilkan form nama produk dan jumlah pembelian. Ketika tombol checkout ditekan, data input disiapkan untuk dikirim ke halaman detail.

### `DetailFragment`

Menerima nama produk dan jumlah melalui `Bundle`, lalu menampilkan ringkasan pembelian.

## Menjalankan Proyek

### Melalui Android Studio

1. Clone repository:

   ```bash
   git clone https://github.com/USERNAME/android-fragment-checkout.git
   ```

2. Buka folder proyek menggunakan Android Studio.
3. Tunggu proses Gradle Sync selesai.
4. Jalankan emulator atau hubungkan perangkat Android.
5. Klik tombol **Run**.

### Membuat APK Debug

Jalankan perintah berikut melalui PowerShell:

```powershell
.\gradlew.bat assembleDebug
```

APK akan tersedia di:

```text
app\build\outputs\apk\debug\app-debug.apk
```

## Konfigurasi Android

- Application ID: `com.example.projectab3`
- Minimum SDK: 24
- Target SDK: 36
- Compile SDK: 36
- Java compatibility: Java 11

## Status Proyek

Proyek ini merupakan arsip pembelajaran semester 4 dan masih dalam tahap pengembangan. Struktur `InputFragment` dan `DetailFragment` telah dibuat, tetapi integrasi Fragment pada `MainActivity` serta fungsi navigasi `showDetail()` masih perlu diselesaikan.

Bagian yang dapat dikembangkan:

- Memasang `InputFragment` sebagai tampilan awal
- Menambahkan transaksi menuju `DetailFragment`
- Membuat fungsi `showDetail()`
- Menambahkan validasi input
- Menambahkan tombol kembali
- Memperbaiki desain antarmuka
- Menambahkan unit dan UI test

## Catatan

Repository ini saya simpan sebagai dokumentasi perjalanan belajar pengembangan aplikasi mobile. Walaupun aplikasinya masih sederhana, proyek ini menjadi salah satu dasar pemahaman saya mengenai Activity, Fragment, XML Layout, dan alur data pada Android.

## Lisensi

Proyek ini dibuat untuk tujuan pembelajaran dan dokumentasi portofolio.
