public class Segitiga {
    private double alas, tinggi, miring;

    public Segitiga(double alas, double tinggi, double miring) {
        this.alas = alas;
        this.tinggi = tinggi;
        this.miring = miring;
    }

    public double getAlas() { return alas; }
    public double getTinggi() { return tinggi; }
    public double getSisiMiring() { return miring; }

    public double getLuas() { return 0.5 * alas * tinggi; }
    public double getKeliling() { return alas + tinggi + miring; }
}
