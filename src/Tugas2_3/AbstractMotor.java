package Tugas2_3;

/**
 * Kelas abstrak {@code AbstractMotor} berfungsi sebagai blueprint
 * untuk kelas turunan yang merepresentasikan data motor.
 *
 * Kelas ini menyimpan atribut umum seperti nama motor, plat nomor,
 * dan harga sewa per hari. Setiap kelas turunan wajib mengimplementasikan
 * method {@link #tampilkanInfo()} untuk menampilkan detail motor.
 *
 * @author NamaKamu
 * @version 1.0
 */
public abstract class AbstractMotor {
    /** Nama motor. */
    public String nama;

    /** Plat nomor kendaraan. */
    public String platNomor;

    /** Harga sewa motor per hari. */
    public double hargaSewaPerHari;

    /**
     * Konstruktor untuk menginisialisasi atribut dasar motor.
     *
     * @param nama nama motor
     * @param platNomor plat nomor kendaraan
     * @param hargaSewaPerHari harga sewa per hari
     */
    public AbstractMotor(String nama, String platNomor, double hargaSewaPerHari) {
        this.nama = nama;
        this.platNomor = platNomor;
        this.hargaSewaPerHari = hargaSewaPerHari;
    }

    /**
     * Method abstrak untuk menampilkan informasi motor.
     * Harus diimplementasikan oleh kelas turunan.
     */
    public abstract void tampilkanInfo();
}
