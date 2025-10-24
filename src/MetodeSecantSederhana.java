public class MetodeSecantSederhana {

    // Fungsi f(x) = x^2 - 2
    static double f(double x) {
        return (x * x) - x - 6;
    }

    public static void main(String[] args) {
        System.out.println("=== Metode Secant ===");

        // Nilai awal (dapat diubah langsung di sini)
        double x0 = 2;    // nilai awal pertama
        double x1 = 4;    // nilai awal kedua
        double e = 0.001; // toleransi error
        int n = 3;       // jumlah iterasi maksimum

        double x2 = 0;

        System.out.println("Iterasi\t\tx0\t\tx1\t\tx2\t\tf(x2)");
        System.out.println("------------------------------------------------");

        for (int i = 1; i <= n; i++) {
            double f0 = f(x0);
            double f1 = f(x1);

            // Rumus metode Secant
            x2 = x1 - f1 * (x1 - x0) / (f1 - f0);

            System.out.printf("%d\t\t%.6f\t%.6f\t%.6f\t%.6f\n", i, x0, x1, x2, f(x2));

            if (Math.abs(f(x2)) < e) {
                System.out.println("\nAkar persamaan ditemukan: " + x2);
                break;
            }

            // Update nilai
            x0 = x1;
            x1 = x2;
        }

        System.out.println("\nPerhitungan selesai.");
    }
}
