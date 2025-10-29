
/**
 * Kelas PencatatTugas digunakan untuk mencatat informasi tugas,
 * tenggat waktunya, dan sisa hari sebelum deadline.
 */
public class PencatatTugas {

    /** Jumlah sisa hari default sebelum deadline */
    public static int SISA_HARI = 3;

    /** Nama tugas */
    private String namaTugas;

    /** Tenggat waktu tugas */
    private String tenggat;

    /** Sisa hari sebelum tenggat */
    private int sisa;

    /**
     * Constructor untuk membuat objek PencatatTugas.
     *
     * @param namaTugas Nama tugas
     * @param tenggat Tenggat waktu tugas
     * @param sisa Sisa hari sebelum tenggat
     */
    public PencatatTugas(String namaTugas, String tenggat, int sisa) {
        this.namaTugas = namaTugas;
        this.tenggat = tenggat;
        this.sisa = sisa;
    }

    /**
     * Menampilkan detail tugas beserta pengingat.
     */
    public void tampilkanDetail() {
        tampilkanInfo("Segera dikerjakan sebelum deadline");
    }

    /**
     * Menampilkan informasi tugas dengan pesan pengingat.
     *
     * @param pengingat Pesan pengingat untuk tugas
     */
    private void tampilkanInfo(String pengingat) {
        System.out.println("Tugas: " + getNamaTugas() + ", Tenggat: " + getTenggat());
        System.out.println("Sisa waktu: " + SISA_HARI + " hari");
        System.out.println("Pengingat: " + pengingat);
        System.out.println("Pengingat Waktu " );
    }

    /**
     * Mendapatkan nama tugas.
     *
     * @return Nama tugas
     */
    public String getNamaTugas() {
        return namaTugas;
    }

    /**
     * Mendapatkan tenggat tugas.
     *
     * @return Tenggat tugas
     */
    public String getTenggat() {
        return tenggat;
    }

    /**
     * Mendapatkan sisa hari sebelum tenggat.
     *
     * @return Sisa hari
     */
    public int getSisa() {
        return sisa;
    }
}
