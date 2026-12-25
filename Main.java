public class Main {
    public static void main(String[] args) {
        System.out.println("GPA: " + new Student().gpa());
        System.out.println("Average: " + GradeService.average(new double[]{90, 85, 95}));
    }
}
