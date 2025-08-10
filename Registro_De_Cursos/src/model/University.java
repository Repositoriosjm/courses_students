package model;

import java.util.ArrayList;

public class University {
    GestionStudent Students;

    public University(){
        Students=new GestionStudent();
    }

    public String searchStudent(int dni){
        return Students.searchStudent(dni);
    }
    public String printListOfStudents(){
       return Students.printListOfStudents(); 
    }
    public boolean verify(int id, String subject){
        return Students.verify(id, subject);
    }
    public String coursesOfStudents(int id){
        String list="";
        for (Student st : Students.students) {
        if (st.getCodeOfStudent() == id) {
            if (st.getCourses().isEmpty()) {
                list = "The course list is empty";
                break;
            }
            ArrayList<String> nombres = new ArrayList<>();
            for (Course c : st.getCourses()) {
                nombres.add(c.getName() + "\n");
            }
            nombres.sort(String::compareToIgnoreCase);
            list = String.join(", ", nombres);
            break;
        }
    }
    return list;
    }
    public  String[] list(int code){
        return Students.listAsignatures(code);
    }
    public String delete(int n,String a){
        return Students.delete(n,a);
    }
    
}
