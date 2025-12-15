public class UndergraduateStudent extends Student{
    UndergraduateStudent(String name, double grade){
        super(name, grade);
    }
    @Override
    public double getFinalGrade(){
        return grade;
    }
}
