

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan nama tugas: ");
        String nama = scanner.nextLine();

        System.out.print("Masukkan tenggat waktu: ");
        String deadline = scanner.nextLine();

        System.out.print("Masukkan sisa hari: ");
        int sisa = scanner.nextInt();

        PencatatTugas.SISA_HARI = sisa;

        PencatatTugas tugas= new PencatatTugas(nama,deadline,sisa);
        tugas.tampilkanDetail();

        System.out.println("\n=== Data Tugas ===");
        tugas.tampilkanDetail();
    }
}