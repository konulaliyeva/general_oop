public class GraduateStudent extends Student{
    private final double bonus;
    GraduateStudent(String name,double grade, double bonus){
        super(name, grade);
        this.bonus = bonus;
    }
    @Override
    public double getFinalGrade(){
        return grade + bonus;
    }

}
