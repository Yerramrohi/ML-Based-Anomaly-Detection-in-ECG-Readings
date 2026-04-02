import preprocessing.SignalFilter;
import feature.FeatureExtractor;
import model.ECGClassifier;
import visualization.PlotGraph;

import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {

        List<double[]> signals = new ArrayList<>();
        List<Integer> labels = new ArrayList<>();

        // Load CSV
        BufferedReader br = new BufferedReader(new FileReader("ecg.csv"));
        String line;

        while ((line = br.readLine()) != null) {
            String[] values = line.split(",");

            double[] signal = new double[values.length - 1];
            for (int i = 0; i < values.length - 1; i++) {
                signal[i] = Double.parseDouble(values[i]);
            }

            int label = Integer.parseInt(values[values.length - 1]);

            signals.add(signal);
            labels.add(label);
        }
        br.close();

        // Preprocess + feature extraction
        double[][] features = new double[signals.size()][];
        int[] y = new int[labels.size()];

        for (int i = 0; i < signals.size(); i++) {
            double[] filtered = SignalFilter.smoothSignal(signals.get(i));
            features[i] = FeatureExtractor.extractFeatures(filtered);
            y[i] = labels.get(i);

            if (i == 0) {
                PlotGraph.printSignal(signals.get(i), "Raw ECG");
                PlotGraph.printSignal(filtered, "Filtered ECG");
            }
        }

        // Train model
        ECGClassifier model = new ECGClassifier();
        model.train(features, y);

        // Evaluate
        double accuracy = model.evaluate(features, y);
        System.out.println("\nModel Accuracy: " + accuracy);

        // Predict sample
        int prediction = model.predict(features[0]);
        System.out.println("Prediction for first sample: " +
                (prediction == 1 ? "Abnormal" : "Normal"));
    }
}