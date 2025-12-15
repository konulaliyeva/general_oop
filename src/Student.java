public abstract class Student {
    String name;
    protected double grade;
    public Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }
    public double getInitialGrade() {
        return grade;
    }
    public abstract double getFinalGrade();

}
