class Kubus extends BangunRuang {
    double sisi;

    Kubus(double s) {
        sisi = s;
    }

    double volume() {
        return sisi * sisi * sisi;
    }

    double luasPermukaan() {
        return 6 * sisi * sisi;
    }
}
