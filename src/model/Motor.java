package model;

/**
 * Class Motor merepresentasikan sebuah motor dengan
 * merek, model, kapasitas mesin, dan harga.
 *
 * <p><b>Contoh penggunaan:</b></p>
 * <pre>
 * // Membuat objek motor
 * Motor kawasaki = new Motor("Kawasaki", "ZX 636", 636, 350_000_000);
 * Motor yamaha = new Motor("Yamaha", "R6", 600, 380_000_000);
 *
 * // Mengambil informasi motor
 * System.out.println(kawasaki.getBrand()); // Kawasaki
 * System.out.println(yamaha.getEngineCapacity()); // 600
 *
 * // Menampilkan info lengkap
 * System.out.println(kawasaki); // Kawasaki ZX 636 - 636cc (Rp350000000.0)
 * </pre>
 *
 * @author Randi
 * @version 1.0
 * @since 2025-11-09
 */
public class Motor {
    private String brand;
    private String model;
    private int engineCapacity;
    private double price;

    public Motor(String brand, String model, int engineCapacity, double price) {
        this.brand = brand;
        this.model = model;
        this.engineCapacity = engineCapacity;
        this.price = price;
    }

    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public int getEngineCapacity() { return engineCapacity; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return brand + " " + model + " - " + engineCapacity + "cc (Rp" + price + ")";
    }
}
