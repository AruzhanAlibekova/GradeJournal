public class GradeService {
    static double average(double[] grades) {
        double sum = 0;
        for (double g : grades) sum += g;
        return grades.length == 0 ? 0 : sum / grades.length;
    }

    static double max(double[] g) { double m = 0; for (double x : g) if (x > m) m = x; return m; }

    static boolean isPassed(double s) { return s >= 50; }
}
