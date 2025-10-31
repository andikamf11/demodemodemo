package Tugas2_3;

/**
 * Kelas {@code Motor} merupakan turunan dari {@link AbstractMotor}
 * dan mengimplementasikan interface {@code displayMotor}.
 *
 * Kelas ini digunakan untuk merepresentasikan data motor yang disewa,
 * termasuk nama motor, plat nomor, dan harga sewa per hari.
 *
 * @author NamaKamu
 * @version 1.0
 */
class Motor extends AbstractMotor implements displayMotor {

    /**
     * Konstruktor untuk membuat objek motor baru.
     *
     * @param nama nama motor
     * @param platNomor plat nomor kendaraan
     * @param hargaSewaPerHari harga sewa motor per hari
     */
    public Motor(String nama, String platNomor, double hargaSewaPerHari) {
        super(nama, platNomor, hargaSewaPerHari);
    }

    /**
     * Menampilkan informasi lengkap tentang motor,
     * meliputi nama, plat nomor, dan harga sewa per hari.
     * Method ini mengoverride method dari interface {@code displayMotor}.
     */
    @Override
    public void tampilkanInfo() {
        System.out.println("Nama Motor     : " + nama);
        System.out.println("Plat Nomor     : " + platNomor);
        System.out.println("Harga per Hari : Rp " + hargaSewaPerHari);
        System.out.println("Tampilkan Info");
        System.out.println("hai");
    }
}
