package visualization;

public class PlotGraph {

    // Simple console visualization
    public static void printSignal(double[] signal, String title) {
        System.out.println("\n" + title);
        for (int i = 0; i < Math.min(signal.length, 20); i++) {
            System.out.print(String.format("%.2f ", signal[i]));
        }
        System.out.println("\n...");
    }
}