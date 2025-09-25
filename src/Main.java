class Main {
    public static void main(String[] args) {
        // langsung isi nilai (tanpa Scanner)
        BangunRuang br1 = new Balok(8, 6, 3);
        BangunRuang br2 = new Kubus(9);

        System.out.println("=====Balok=====");
        System.out.println("Volume        : " + br1.volume());
        System.out.println("Luas Permukaan: " + br1.luasPermukaan());

        System.out.println();

        System.out.println("=====Kubus=====");
        System.out.println("Volume        : " + br2.volume());
        System.out.println("Luas Permukaan: " + br2.luasPermukaan());
    }
}

