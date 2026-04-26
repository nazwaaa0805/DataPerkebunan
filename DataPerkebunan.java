package dataperkebunan;

public class DataPerkebunan {
    // atribut
    String namaTanaman;
    String jenisTanaman;
    double luasLahan;
    double hasilPanenPerHektar;

    // Constructor 1
    public DataPerkebunan() {
        this.namaTanaman = "Belum diisi";
        this.jenisTanaman = "Belum diisi";
        this.luasLahan = 0;
        this.hasilPanenPerHektar = 0;
    }

    // Constructor 2 
    public DataPerkebunan(String namaTanaman, String jenisTanaman, double luasLahan, double hasilPanenPerHektar) {
        this.namaTanaman = namaTanaman;
        this.jenisTanaman = jenisTanaman;
        this.luasLahan = luasLahan;
        this.hasilPanenPerHektar = hasilPanenPerHektar;
    }

    // method tanpa nilai balik (void)
    public void tampilData() {
        System.out.println("Nama Tanaman           : " + namaTanaman);
        System.out.println("Jenis Tanaman          : " + jenisTanaman);
        System.out.println("Luas Lahan             : " + luasLahan + " hektar");
        System.out.println("Hasil Panen per Hektar : " + hasilPanenPerHektar + " ton");
    }

    // method dengan nilai balik (return)
    public double hitungTotalPanen() {
        return luasLahan * hasilPanenPerHektar;
    }
}