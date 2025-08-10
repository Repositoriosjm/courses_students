package model;
import java.util.ArrayList;

public class GestionStudent {
    ArrayList<Student> students;

    public GestionStudent(){
        this.students=new ArrayList<Student>();
        students.add(new Student("student 1", 20251, "Electrical Engineering"));
        students.add(new Student("student 2", 20252, "Psychology"));
        students.add(new Student("student 3", 20253, "Anthropology"));
        students.add(new Student("student 4", 20254, "Software Engineering"));
        students.add(new Student("student 5", 20255, "Sociology"));
    }


    public String searchStudent(int id){
        for (Student st: this.students) {
            if (st.getCodeOfStudent() == id) {
                return st.toString();
            }
        }

       
        return "student not found";

    }
    public String printListOfStudents(){
        String s= "";
        for (Student st : this.students) {
            s += st.getCodeOfStudent() + "\n";
        }
        if (!s.equals("")) {
            return s;
        } else {
            return "there aren´t students restered";
        }
    }
   public boolean verify(int id, String n){
    boolean found = false;
    for (Student st : this.students) {
        if (st.getCodeOfStudent() == id) {
            for (Course c : st.getCourses()) {
                if (c.getName().equals(n)) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                st.addCourse(n);
            }
        }
    }
    return found;
   }
   public String[] listAsignatures(int id){
    for (Student st : this.students) {
        if (st.getCodeOfStudent() == id) {
            if (st.getCourses().isEmpty()) {
                return new String[]{""};
            }
            String[] asignaturas = new String[st.getCourses().size()];
            for (int i = 0; i < st.getCourses().size(); i++) {
                asignaturas[i] = st.getCourses().get(i).getName();
            }
            return asignaturas;
        }
    }
    return new String[]{""};
   }

   public String delete(int n, String a){
        for (Student st : this.students) {
        if (st.getCodeOfStudent() == n) {
            for (Course c : st.getCourses()) {
                if (c.getName().equals(a)) {
                    st.getCourses().remove(c);
                    return "course successfully deleted.";
                }
            }
            return "The subject does not exist for this student.";
        }
    }
    return "student not found";
        
   }
}
