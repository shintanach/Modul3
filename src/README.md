# Pencatat Tugas

Program ini digunakan untuk mencatat informasi tugas, tenggat waktunya, dan sisa hari sebelum deadline.

## Kelas

### PencatatTugas
- **Deskripsi:** Menyimpan informasi tugas, tenggat waktu, dan sisa hari.
- **Field:**
    - `public static int SISA_HARI` : Jumlah sisa hari default sebelum deadline.
    - `private String namaTugas` : Nama tugas.
    - `private String tenggat` : Tenggat tugas.
    - `private int sisa` : Sisa hari sebelum tenggat.
- **Method:**
    - `PencatatTugas(String namaTugas, String tenggat, int sisa)` : Constructor.
    - `void tampilkanDetail()` : Menampilkan detail tugas.
    - `private void tampilkanInfo(String pengingat)` : Menampilkan info tugas dengan pesan pengingat.
    - `String getNamaTugas()` : Mendapatkan nama tugas.
    - `String getTenggat()` : Mendapatkan tenggat tugas.
    - `int getSisa()` : Mendapatkan sisa hari.

### Main
- **Deskripsi:** Kelas utama untuk menjalankan program.
- **Method:**
    - `main(String[] args)` : Method utama program, meminta input user dan menampilkan detail tugas.

## Cara Menjalankan
1. Jalankan `Main.java`.
2. Masukkan input sesuai permintaan: nama tugas, tenggat, dan sisa hari.
3. Program akan menampilkan detail tugas lengkap dengan pengingat.

