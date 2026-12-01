# Dompet Deadline

**Aplikasi Desktop Pengelola Keuangan dan Deadline Tugas Kuliah**

Dompet Deadline adalah aplikasi desktop berbasis Java yang membantu mahasiswa mengelola pemasukan, pengeluaran, kategori keuangan, dan deadline tugas kuliah dalam satu aplikasi.

Aplikasi ini juga memungkinkan transaksi pengeluaran dihubungkan dengan tugas tertentu sehingga mahasiswa dapat mengetahui biaya yang dikeluarkan untuk menyelesaikan setiap tugas.

## Tampilan Aplikasi

Dompet Deadline menggunakan desain pastel modern dengan sidebar di sebelah kiri untuk memudahkan navigasi antarhalaman. Dashboard dilengkapi kartu ringkasan keuangan agar informasi penting mudah dilihat.

## Identitas Mahasiswa

- **Nama:** Raisa Fahira
- **NPM:** 250810701100093
- **Mata Kuliah:** Praktikum Pemrograman Berorientasi Objek A

## Fitur Aplikasi

| Fitur | Deskripsi |
|---|---|
| Dashboard | Menampilkan saldo, total pemasukan, total pengeluaran, biaya tugas aktif, dan tiga deadline terdekat. |
| Manajemen Transaksi | Menambah, mengubah, menghapus, dan melihat transaksi pemasukan maupun pengeluaran. |
| Manajemen Kategori | Mengelola kategori pemasukan dan pengeluaran. |
| Manajemen Tugas | Mengelola tugas kuliah, mata kuliah, deadline, prioritas, dan status penyelesaian. |
| Penghubung Transaksi dan Tugas | Menghubungkan transaksi pengeluaran dengan tugas tertentu untuk menghitung biaya tugas. |
| Grafik Pengeluaran | Menampilkan grafik pengeluaran berdasarkan kategori. |
| Pengingat Deadline | Memberikan notifikasi untuk tugas yang belum selesai dan memiliki deadline hari ini atau besok. |
| Ekspor CSV | Mengekspor data transaksi ke file CSV. |

## Teknologi yang Digunakan

- Java JDK 21
- Java Swing
- JDBC
- SQLite
- Maven
- JUnit 5
- Visual Studio Code

## Persyaratan

Sebelum menjalankan aplikasi, pastikan perangkat sudah memiliki:

- JDK 11 atau lebih baru.
- Maven 3.9 atau lebih baru.

## Cara Menjalankan Aplikasi

### 1. Clone Repository

```bash
git clone https://github.com/raisafahira/DompetDeadline_2593.git
```

### 2. Masuk ke Folder Proyek

```bash
cd DompetDeadline_2593
```

### 3. Build Aplikasi

```bash
mvn clean package
```

### 4. Jalankan Aplikasi

```bash
java -jar target/dompet-deadline-1.0-SNAPSHOT.jar
```

## Penyimpanan Database

Aplikasi menggunakan SQLite untuk menyimpan data secara lokal.

Database dibuat secara otomatis ketika aplikasi pertama kali dijalankan.

Lokasi database pada Windows:

```text
%USERPROFILE%\.dompetdeadline\dompetdeadline.db
```

Database tidak disimpan di dalam folder source code proyek.

## Struktur Proyek

```text

DompetDeadline/
│
├── img/
│   ├── dashboard.png
│   ├── transaksi.png
│   ├── tugas.png
│   └── kategori.png
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── dompetdeadline/
│   │               ├── Main.java
│   │               │
│   │               ├── model/
│   │               │   ├── Kategori.java
│   │               │   ├── Transaksi.java
│   │               │   └── Tugas.java
│   │               │
│   │               ├── repository/
│   │               │   ├── Database.java
│   │               │   ├── KategoriRepository.java
│   │               │   ├── TransaksiRepository.java
│   │               │   └── TugasRepository.java
│   │               │
│   │               ├── service/
│   │               │   ├── EksporCsvService.java
│   │               │   ├── KategoriService.java
│   │               │   ├── PengingatDeadline.java
│   │               │   ├── TransaksiService.java
│   │               │   └── TugasService.java
│   │               │
│   │               └── view/
│   │                   ├── DashboardPanel.java
│   │                   ├── GrafikPengeluaranPanel.java
│   │                   ├── KategoriPanel.java
│   │                   ├── TransaksiPanel.java
│   │                   └── TugasPanel.java
│   │
│   └── test/
│       └── java/
│           └── com/
│               └── dompetdeadline/
│                   └── service/
│                       ├── KategoriServiceTest.java
│                       ├── TransaksiServiceTest.java
│                       └── TugasServiceTest.java
│
├── .gitignore
├── LICENSE
├── pom.xml
└── README.md
```

## Pengujian

Pengujian dilakukan menggunakan JUnit 5 untuk memeriksa validasi pada:

- KategoriService
- TugasService
- TransaksiService

Total terdapat **14 unit test** yang berhasil dijalankan tanpa kegagalan.

## Screenshot Aplikasi

### 1. Dashboard
![Dashboard](img/dashboard.png)

### 2. Transaksi
![Halaman Transaksi](img/transaksi.png)

### 3. Tugas
![Halaman Tugas](img/tugas.png)

### 4. Kategori
![Halaman Kategori](img/kategori.png)

## Lisensi

MIT License

Copyright (c) 2026 Raisa Fahira

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
