package main;

import model.Motor;
import service.MotorService;
import java.util.List;

/**
 * MainApp adalah class untuk menjalankan program Motor Management.
 *
 * <p><b>Contoh penggunaan:</b></p>
 * <pre>
 * // Membuat instance service
 * MotorService service = new MotorService();
 * 
 * // Menambahkan beberapa data motor
 * service.addMotor(new Motor("Kawasaki", "ZX 636", 636, 350_000_000));
 * service.addMotor(new Motor("Yamaha", "R6", 600, 380_000_000));
 * service.addMotor(new Motor("Honda", "CBR600RR", 600, 370_000_000));
 * service.addMotor(new Motor("Suzuki", "GSX-R750", 750, 365_000_000));
 *
 * // Menampilkan daftar semua motor
 * for (Motor m : service.getAllMotors()) {
 *     System.out.println(m);
 * }
 *
 * // Mencari motor berdasarkan merek
 * List&lt;Motor&gt; yamahaMotors = service.findByBrand("Yamaha");
 * for (Motor m : yamahaMotors) {
 *     System.out.println(m);
 * }
 * </pre>
 *
 * @author Randi
 * @version 1.0
 * @since 2025-11-09
 */
public class MainApp {
    /**
     * Method utama untuk menjalankan program.
     *
     * @param args argumen baris perintah (tidak digunakan)
     */
    public static void main(String[] args) {
        MotorService service = new MotorService();

        // Tambahkan beberapa data motor
        service.addMotor(new Motor("Kawasaki", "ZX 636", 636, 350_000_000));
        service.addMotor(new Motor("Yamaha", "R6", 600, 380_000_000));
        service.addMotor(new Motor("Honda", "CBR600RR", 600, 370_000_000));
        service.addMotor(new Motor("Suzuki", "GSX-R750", 750, 365_000_000));

        // Menampilkan semua motor
        System.out.println("=== Daftar Motor Sport ===");
        for (Motor m : service.getAllMotors()) {
            System.out.println(m);
        }

        // Menampilkan hasil pencarian motor merek Yamaha
        System.out.println("\n=== Hasil Pencarian Merek: Yamaha ===");
        for (Motor m : service.findByBrand("Yamaha")) {
            System.out.println(m);
        }
    }
}
