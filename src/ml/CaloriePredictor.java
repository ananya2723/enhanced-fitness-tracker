package ml;

public class CaloriePredictor {

    public static double predict(int steps, double distance) {
        return (0.045 * steps) + (60 * distance);
    }
}
