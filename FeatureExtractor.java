
package feature;

public class FeatureExtractor {

    // Simple FFT-like energy feature (approximation)
    public static double computeEnergy(double[] signal) {
        double energy = 0;
        for (double v : signal) {
            energy += v * v;
        }
        return energy;
    }

    // HRV (standard deviation)
    public static double computeHRV(double[] signal) {
        double mean = 0;
        for (double v : signal) {
            mean += v;
        }
        mean /= signal.length;

        double variance = 0;
        for (double v : signal) {
            variance += Math.pow(v - mean, 2);
        }

        return Math.sqrt(variance / signal.length);
    }

    // Combine features
    public static double[] extractFeatures(double[] signal) {
        double energy = computeEnergy(signal);
        double hrv = computeHRV(signal);

        return new double[]{energy, hrv};
    }
}