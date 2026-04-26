package dataperkebunan;

public class Main {
    public static void main(String[] args) {

        // Object 1
        DataPerkebunan kebun1 = new DataPerkebunan();

        // Object 2
        DataPerkebunan kebun2 = new DataPerkebunan(
                "Apel Hijau",
                "Perkebunan Besar",
                10,
                2.5
        );

        // menampilkan data object 1
        System.out.println("=== Data Perkebunan 1 ===");
        kebun1.tampilData();
        System.out.println("Total Panen : " + kebun1.hitungTotalPanen() + " ton");

        System.out.println();

        // menampilkan data object 2
        System.out.println("=== Data Perkebunan 2 ===");
        kebun2.tampilData();
        System.out.println("Total Panen : " + kebun2.hitungTotalPanen() + " ton");
    }
}