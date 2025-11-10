public class main {
    public static void main(String[] args) {
        System.out.println("=== Perhitungan Bangun Datar ===");

        Segitiga s1 = new Segitiga(6, 7, 8);
        System.out.println("\n[Segitiga]");
        System.out.println("Alas: " + s1.getAlas());
        System.out.println("Tinggi: " + s1.getTinggi());
        System.out.println("Sisi Miring: " + s1.getSisiMiring());
        System.out.println("Luas: " + s1.getLuas());
        System.out.println("Keliling: " + s1.getKeliling());

        Persegi p1 = new Persegi(12);
        System.out.println("\n[Persegi]");
        System.out.println("Sisi: " + p1.getSisi());
        System.out.println("Luas: " + p1.getLuas());
        System.out.println("Keliling: " + p1.getKeliling());

        lingkaran l1 = new lingkaran(5.5);
        System.out.println("\n[Lingkaran]");
        System.out.println("Jari-jari: " + l1.getJari());
        System.out.println("Luas: " + l1.getLuas());
        System.out.println("Keliling: " + l1.getKeliling());
    }
}
