# Lost And Found Campus

Aplikasi desktop Java Swing untuk melaporkan dan mencari barang hilang / temuan di kampus.
Tanpa database: data disimpan otomatis ke file `items.csv`. Latar belakangnya sebenarnya cukup dekat dengan keseharian kita, karena selama ini informasi barang hilang di kampus biasanya hanya disebarkan lewat grup chat sehingga mudah tenggelam oleh pesan lain, dan di sisi lain siapa pun juga bisa dengan mudah mengaku sebagai pemilik sebuah barang. Dari situ kami ingin membuat sistem yang datanya lebih rapi, dilengkapi peta kampus, dan punya proses serah terima yang diverifikasi langsung oleh admin.


## Cara menjalankan di Editor
1. **File → Open** → pilih folder `CampusLostFound`.
2. Klik kanan folder `src` → **Mark Directory as → Sources Root** (jika belum biru).
3. **File → Project Structure → Project** → pilih SDK minimal **Java 11** (disarankan 17 atau 21).
4. Buka `src/Main.java` → klik tombol ▶ hijau di samping `main`.

File `items.csv` dibuat otomatis di folder project saat pertama kali dijalankan,
berisi 11 data contoh. Hapus file itu jika ingin mengulang dari data contoh.

## Akun demo
| Peran     | Username   | Password  |
|-----------|------------|-----------|
| Admin     | `admin1`   | `admin123`|
| Admin     | `admin2`   | `admin123`|
| Admin     | `admin2`   | `admin123`|
| Mahasiswa | `L0125117` | `123456`  |
| Mahasiswa | `L0125137` | `123456`  |
| Mahasiswa | `L0125096` | `123456`  |

## Keamanan data laporan
- **Tampilan publik dibatasi** sehingga tamu dan mahasiswa lain hanya melihat **nama barang, kategori, lokasi ditemukan, lokasi pengambilan, dan tanggal** (di tabel maupun panel detail). Kode, status, NIM pelapor, dan ciri-ciri hanya terlihat oleh admin dan oleh pelapornya sendiri di halaman Laporan Saya (di halaman Cari tetap versi publik), supaya orang lain tidak bisa menyalin ciri-ciri lalu mengaku sebagai pemilik.
- **Dua jenis lokasi dipisah:** *lokasi ditemukan* (tempat barang ditemukan) dan *lokasi pengambilan* (pos tempat barang disimpan dan diambil pemilik).
- **Pencarian publik hanya menampilkan barang temuan yang belum kembali**, dengan filter nama, lokasi (gedung), kategori, dan urutan. Filter jenis dan status hanya ada di halaman admin.
- **Serah terima tercatat:** admin mengisi NIM penerima, tanggal, dan wajib mencentang bahwa KTM serta ciri-ciri sudah dicek.
- **Peringatan di form lapor:** jangan menulis nama orang, NIM, atau nomor kartu di nama barang.

## Struktur
```
src/
├── Main.java                 titik awal aplikasi
├── model/                    class data (OOP inti)
│   ├── Account.java          abstract: akun
│   ├── Student.java          extends Account
│   ├── Admin.java            extends Account
│   ├── Item.java             abstract: barang
│   ├── LostItem.java         extends Item (barang hilang)
│   ├── FoundItem.java        extends Item (barang temuan)
│   ├── Location.java         gedung, ruang, detail
│   ├── Category.java         enum kategori
│   └── ItemStatus.java       enum status (OPEN / RETURNED)
├── data/
│   ├── Searchable.java       interface pencarian
│   └── LostFoundData.java    ArrayList + simpan/baca CSV + akun + data contoh
└── view/                     tampilan Swing
    ├── MainFrame.java        jendela utama (CardLayout)
    ├── HomePanel.java        halaman awal 2 kotak
    ├── BigCard.java          kotak besar yang bisa diklik
    ├── LoginDialog.java      dialog login
    ├── Dashboard.java        abstract: header + sidebar + halaman
    ├── StudentDashboard.java extends Dashboard
    ├── AdminDashboard.java   extends Dashboard
    ├── ReportPanel.java      form lapor hilang / ditemukan
    ├── SearchPanel.java      cari + filter + tabel
    ├── AdminPanel.java       extends SearchPanel: tandai kembali + hapus
    ├── MyReportsPanel.java   laporan milik mahasiswa
    ├── ItemTable.java        tabel + panel detail (dipakai ulang)
    ├── Refreshable.java      interface muat ulang halaman
    └── Theme.java            warna, font, gaya komponen
```

## Penerapan OOP
| Pilar | Contoh |
|---|---|
| Encapsulation | Atribut `private` + getter/setter di semua class model |
| Inheritance | `Student`/`Admin` → `Account`; `LostItem`/`FoundItem` → `Item`; `StudentDashboard`/`AdminDashboard` → `Dashboard`; `AdminPanel` → `SearchPanel` |
| Polymorphism | `item.getPickupLocation()` (FoundItem: pos penyimpanan, LostItem: tidak ada); `account.createDashboard()` membuat dashboard sesuai peran; `account.canSeeFullDetail()` (admin: semua, mahasiswa: laporan sendiri); `getPublicNote()` memberi petunjuk publik yang berbeda untuk barang hilang dan temuan; `getTypeLabel()`, `getCode()` berbeda untuk hilang/temuan |
| Abstraction | Abstract class `Account`, `Item`, `Dashboard`; interface `Searchable`, `Refreshable` |
<img width="1204" height="718" alt="Screenshot 2026-11-30 at 21 29 24" src="https://github.com/user-attachments/assets/f3de7dff-5761-4a1e-a50d-ac9dd7062280" />
