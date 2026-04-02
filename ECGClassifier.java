package model;

public class ECGClassifier {

    private double threshold;

    // Train model (simple threshold-based classifier)
    public void train(double[][] features, int[] labels) {
        double normalSum = 0;
        int normalCount = 0;

        double abnormalSum = 0;
        int abnormalCount = 0;

        for (int i = 0; i < features.length; i++) {
            double value = features[i][0]; // using energy feature

            if (labels[i] == 0) {
                normalSum += value;
                normalCount++;
            } else {
                abnormalSum += value;
                abnormalCount++;
            }
        }

        double normalAvg = normalSum / normalCount;
        double abnormalAvg = abnormalSum / abnormalCount;

        threshold = (normalAvg + abnormalAvg) / 2;
    }

    // Predict
    public int predict(double[] feature) {
        return feature[0] > threshold ? 1 : 0;
    }

    // Evaluate accuracy
    public double evaluate(double[][] features, int[] labels) {
        int correct = 0;

        for (int i = 0; i < features.length; i++) {
            int pred = predict(features[i]);
            if (pred == labels[i]) {
                correct++;
            }
        }

        return (double) correct / labels.length;
    }
}