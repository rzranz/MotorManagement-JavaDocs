package service;

import model.Motor;
import java.util.ArrayList;
import java.util.List;

/**
 * Service untuk mengelola daftar Motor.
 *
 * <p><b>Contoh penggunaan:</b></p>
 * <pre>
 * MotorService service = new MotorService();
 * service.addMotor(new Motor("Kawasaki", "ZX 636", 636, 350_000_000));
 * service.addMotor(new Motor("Yamaha", "R6", 600, 380_000_000));
 * service.addMotor(new Motor("Honda", "CBR600RR", 600, 370_000_000));
 *
 * List&lt;Motor&gt; allMotors = service.getAllMotors();
 * for (Motor m : allMotors) {
 *     System.out.println(m);
 * }
 * </pre>
 * @author Randi
 * @version 1.0
 * @since 2025-11-09
 */

public class MotorService {
    private List<Motor> motors;

    /** Constructor */
    public MotorService() {
        motors = new ArrayList<>();
    }

    /**
     * Menambahkan motor baru ke daftar.
     * 
     * @param motor Motor yang akan ditambahkan
     */
    public void addMotor(Motor motor) {
        motors.add(motor);
    }

    /**
     * Mengembalikan daftar semua motor
     * 
     * @return List semua motor
     */
    public List<Motor> getAllMotors() {
        return motors;
    }

    /**
     * Mencari motor berdasarkan merek
     * 
     * @param brand Merek motor
     * @return List motor sesuai merek
     */
    public List<Motor> findByBrand(String brand) {
        List<Motor> result = new ArrayList<>();
        for (Motor m : motors) {
            if (m.getBrand().equalsIgnoreCase(brand)) {
                result.add(m);
            }
        }
        return result;
    }
}
