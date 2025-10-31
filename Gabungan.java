import java.net.SocketTimeoutException;

public class Gabungan {
    public static void main(String[] args) {
        Dosen pakHaryono = new Dosen("Dr. Haryono", "15372");
        Mahasiswa Toni = new Mahasiswa("Toni", "20252722");
        System.out.println("====DEMO SPRINT 1====");
        System.out.println("\n**Skenario 1: Dosen Menambah Bimbingan**");
        pakHaryono.tambahMahasiswaBimbingan(Toni);

        System.out.println("\nSkenario 2: Mahasiswa Mencatat & Melihat Pembimbing**");
        Toni.setPembimbing(pakHaryono);

        System.out.println("\n--- HASIL AKHIR ---");
        pakHaryono.lihatDaftarBimbingan();
        Toni.lihatDosenPembimbing();
    }
}
