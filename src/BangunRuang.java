public abstract class BangunRuang {
    // abstract methods
    public abstract double volume();
    public abstract double luasPermukaan();

    // optional: nama bentuk untuk tampilan
    public String nama() {
        return "BangunRuang";
    }

    // helper untuk menampilkan hasil
    public void cetakHasil() {
        System.out.printf("Bentuk         : %s%n", nama());
        System.out.printf("Volume         : %.2f%n", volume());
        System.out.printf("Luas Permukaan : %.2f%n", luasPermukaan());
    }
}

