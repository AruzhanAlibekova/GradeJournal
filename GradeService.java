public class GradeService {
    static double average(double[] grades) {
        double sum = 0;
        for (double g : grades) sum += g;
        return grades.length == 0 ? 0 : sum / grades.length;
    }

    // max

    // limit
}
