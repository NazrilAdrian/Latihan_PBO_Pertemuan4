public class Kubus extends Balok {
    public Kubus(double sisi) {
        // panggil konstruktor balok dengan tiga sisi sama
        super(sisi, sisi, sisi);
    }

    @Override
    public String nama() {
        return "Kubus";
    }

    // tidak perlu override volume/luasPermukaan karena sudah benar dari Balok
}
