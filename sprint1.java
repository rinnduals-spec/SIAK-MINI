package siak;

public class sprint1 {
    public static void main(String[] args) {
        // Membuat objek dosen dan mahasiswa
        Dosen paksantoso = new Dosen("Dr. santoso", "2451653");
        Mahasiswa putri = new Mahasiswa("putri", "202136");
        Mahasiswa bagus= new Mahasiswa("bagus", "152619");

        System.out.println("=== DEMO SPRINT ===");

        // Skenario 1: Dosen menambah bimbingan
        System.out.println("\n**Skenario 1: Dosen Menambah Bimbingan**");
        paksantoso.tambahMahasiswaBimbingan(putri);
        paksantoso.tambahMahasiswaBimbingan(bagus);

        // Skenario 2: Mahasiswa mencatat dan melihat pembimbing
        System.out.println("\n**Skenario 2: Mahasiswa Mencatat dan Melihat Pembimbing**");
        putri.setPembimbing(paksantoso);
        bagus.setPembimbing(paksantoso);

        // Hasil akhir
        System.out.println("\n--- HASIL AKHIR ---");
        paksantoso.lihatDaftarBimbingan();
        putri.lihatDosenPembimbing();
        bagus.lihatDosenPembimbing();
    }
}
