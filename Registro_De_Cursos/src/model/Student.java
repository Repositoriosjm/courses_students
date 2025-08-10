package model;
import java.util.ArrayList;

public class Student {
    private String name;
    private int codeOfStudent;
    private ArrayList<Course> courses = new ArrayList<Course>();
    private String universityProgram;

    public Student(String name, int codeOfStudent, String universityProgram){
        this.name=name;
        this.codeOfStudent=codeOfStudent;
        this.courses=new ArrayList<Course>();
        this.universityProgram=universityProgram;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCodeOfStudent() {
        return codeOfStudent;
    }

    public void setCodeOfStudent(int codeOfStudent) {
        this.codeOfStudent = codeOfStudent;
    }

    public ArrayList<Course> getCourses() {
        return courses;
    }

    public void setCourses(ArrayList<Course> courses) {
        this.courses = courses;
    }
    public void addCourse(String n){
        courses.add(new Course(n));
    }

    public String getUniversityProgram() {
        return universityProgram;
    }

    public void setUniversityProgram(String universityProgram) {
        this.universityProgram = universityProgram;
    }
    
    @Override
    public String toString() {
        return "Student:" + "\n" + " name = " + name + "\n" + "code Of Student = " + codeOfStudent + "\n" +"University program = " + universityProgram ;
    }
    
}
