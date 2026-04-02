package preprocessing;

public class SignalFilter {

    // Simple smoothing filter (moving average)
    public static double[] smoothSignal(double[] signal) {
        double[] filtered = new double[signal.length];

        for (int i = 1; i < signal.length - 1; i++) {
            filtered[i] = (signal[i - 1] + signal[i] + signal[i + 1]) / 3.0;
        }

        // Edge handling
        filtered[0] = signal[0];
        filtered[signal.length - 1] = signal[signal.length - 1];

        return filtered;
    }
}