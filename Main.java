public class Main {
    public static void main(String[] args) {
        double[] grades = {90, 85, 95};
        System.out.println("GPA: " + new Student().gpa());
        System.out.println("Average: " + GradeService.average(grades));
        System.out.println("Max: " + GradeService.max(grades));
        System.out.println("Passed: " + GradeService.isPassed(90));
    }
}
