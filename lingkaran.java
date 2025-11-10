public class lingkaran {
    private double jari;

    public lingkaran(double jari) {
        this.jari = jari;
    }

    public double getJari() { return jari; }
    public double getLuas() { return Math.PI * jari * jari; }
    public double getKeliling() { return 2 * Math.PI * jari; }
}
