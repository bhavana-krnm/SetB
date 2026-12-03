class Student1{
    int studentId;
    String studentName;
    void displayDetails(){
        System.out.println("Student ID: "+studentId);
        System.out.println("Student Name: "+studentName);
    }
}
class ScholarshipStudent extends Student1{
    double scholarshipAmount;
    @Override
    void displayDetails(){
        System.out.println("Student ID: "+studentId);
        System.out.println("Student Name: "+studentName);
        System.out.println("Scholarship Amount: "+scholarshipAmount);
    }
    public static void main(String[] args){
        ScholarshipStudent s=new ScholarshipStudent();
        s.studentId=101;
        s.studentName="Bhanaa";
        s.scholarshipAmount=985000;
        s.displayDetails();
    }
}