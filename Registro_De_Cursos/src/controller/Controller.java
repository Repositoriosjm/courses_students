package controller;
import model.*;

public class Controller {
    University u;

    public  Controller(){
        u=new University();
    }

    public String printListOfStudents(){
        return "codes of students registered in the system:"+ "\n" + u.printListOfStudents();
    }
    
    public String searchstudent(int dni){
        return u.searchStudent(dni);
    }
    public boolean verify(int id, String subject){
        return u.verify(id, subject);
    }
    public String coursesOfStudents(int id){
        return u.coursesOfStudents(id);
    }
    public  String[] list(int code){
        return u.list(code);
    }
    public String delete(int n,String a){
        return u.delete(n,a);
    }

}
