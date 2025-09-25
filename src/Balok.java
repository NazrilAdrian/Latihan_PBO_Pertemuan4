class Balok extends BangunRuang {
    double panjang, lebar, tinggi;

    Balok(double p, double l, double t) {
        panjang = p;
        lebar = l;
        tinggi = t;
    }

    double volume() {
        return panjang * lebar * tinggi;
    }

    double luasPermukaan() {
        return 2 * (panjang*lebar + panjang*tinggi + lebar*tinggi);
    }
}

