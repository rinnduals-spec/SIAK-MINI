package siak;

public class Mahasiswa {
    private String nama;
    private String nim;
    private Dosen pembimbing;

    public Mahasiswa(String nama, String nim) {
        this.nama = nama;
        this.nim = nim;
    }

    public String getNama() {
        return nama;
    }

    public String getNim() {
        return nim;
    }

    public void setPembimbing(Dosen dosen) {
        this.pembimbing = dosen;
    }

    public void lihatDosenPembimbing() {
        if (this.pembimbing != null) {
            System.out.println("INFO: Dosen pembimbing " + this.nama + " adalah " + this.pembimbing.getNama());
        } else {
            System.out.println("INFO: " + this.nama + " belum memiliki dosen pembimbing.");
        }
    }
}

