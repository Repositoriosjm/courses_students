package view;
import javax.swing.JOptionPane;
import controller.*;
public class App {
    public static void main(String[] args) throws Exception {

        /*los estudiantes ya estan guardados sin embargo no tienen ningun curso inscrito*/

        JOptionPane.showMessageDialog(null, "welcome to register of courses", "Register of courses", JOptionPane.INFORMATION_MESSAGE);
        Controller control=new Controller();
        boolean condition=true;
        do{
            String menu="""
                    1:show students registered
                    2:search student by code
                    3:add course to student
                    4:remove course of student
                    5:search courses of student
                    6:get out
                    """;
            int option=0;
            option =Integer.parseInt(JOptionPane.showInputDialog(menu));
            switch (option) {
                case 1:
                    String students = control.printListOfStudents();
                    JOptionPane.showMessageDialog(null, students, "Register of courses", JOptionPane.INFORMATION_MESSAGE);
                    break;
                case 2:
                     int busqueda = 0;
                    boolean validobuscar = false;

                    do {
                        try {
                            String input = JOptionPane.showInputDialog("Enter the student code number:");

                            if (input == null)
                            break;

                            busqueda = Integer.parseInt(input);

                            if (busqueda < 0) {
                                throw new NumberFormatException("The number cannot be negative.");
                            }

                            validobuscar = true;

                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null, "You must enter a non-negative integer.", "input error", JOptionPane.ERROR_MESSAGE);
                        }
                    } while (!validobuscar);
                    JOptionPane.showMessageDialog(null, control.searchstudent(busqueda), "Register of courses", JOptionPane.INFORMATION_MESSAGE);
                    break;
                case 3:
                    int dni = 0;
                    boolean validoid = false;

                    do {
                        try {
                            String input = JOptionPane.showInputDialog("Enter the student code:");

                            if (input == null) 
                            break; 

                            if (!input.matches("\\d+")) {
                                throw new NumberFormatException("The student code can only be numbers");
                            }

                            dni = Integer.parseInt(input);

                            if (dni <= 0) {
                                throw new NumberFormatException("The student code cannot be zero or negative.");
                            }
                            String resultado = control.searchstudent(dni);
                            if ("student not found".equals(resultado)) {
                            JOptionPane.showMessageDialog(null, "No student was found with that code.", "Student not found", JOptionPane.WARNING_MESSAGE);
                            break;
                        }

                            validoid = true;

                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null, e.getMessage(), "code invalid", JOptionPane.ERROR_MESSAGE);
                        }
                        } while (!validoid);
                        if (!validoid) 
                        break;

                        String[] opciones = {"calculus", "World History", "english", "Ethics", "statistics and probability", "Marketing Principles", "Management Principles", "Thermodynamics", "Fluid Mechanics", "Electrical Circuits","Linear Algebra"};
                        String eleccion = (String) JOptionPane.showInputDialog(null, "choose the subject you want to register", "Register of courses", JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);
                        boolean verify=control.verify(dni,eleccion);
                        if(verify){
                            JOptionPane.showMessageDialog(null, "the student already has this course.", "registered courses", JOptionPane.INFORMATION_MESSAGE);
                        }else{
                            JOptionPane.showMessageDialog(null, "course added successfully");
                        }

                    break;
                case 4:
                    int id = 0;
                    boolean validoidd = false;

                    do {
                        try {
                            String input = JOptionPane.showInputDialog("Enter the student code:");

                            if (input == null) 
                            break; 

                            if (!input.matches("\\d+")) {
                                throw new NumberFormatException("The student code can only be numbers");
                            }

                            id = Integer.parseInt(input);

                            if (id <= 0) {
                                throw new NumberFormatException("The student code cannot be zero or negative.");
                            }
                            String resultadoo = control.searchstudent(id);
                            if ("student not found".equals(resultadoo)) {
                            JOptionPane.showMessageDialog(null, "No student was found with that code", "Student not found", JOptionPane.WARNING_MESSAGE);
                            break;
                        }

                            validoidd = true;

                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null, e.getMessage(), "code invalid", JOptionPane.ERROR_MESSAGE);
                        }
                        } while (!validoidd);
                        if (!validoidd) 
                        break;

                        String[] opcioness = control.list(id);
                        if (opcioness.length == 1 && opcioness[0].equals("")) {
                            JOptionPane.showMessageDialog(null, "The student has no courses enrolled.", "without courses", JOptionPane.INFORMATION_MESSAGE);
                            break;   
                        }else{
                            String eleccionn= (String) JOptionPane.showInputDialog(null, "choose a course to delete", "delete", JOptionPane.QUESTION_MESSAGE, null, opcioness, opcioness[0]);
                            String delete = control.delete(id,eleccionn);
                            JOptionPane.showMessageDialog(null, delete, "without courses", JOptionPane.INFORMATION_MESSAGE);
                        }
                    break;
                case 5:
                    int i = 0;
                    boolean valid= false;

                    do {
                        try {
                            String input = JOptionPane.showInputDialog("Enter the student code:");

                            if (input == null) 
                            break;

                            if (!input.matches("\\d+")) {
                                throw new NumberFormatException("The student code can only be numbers.");
                            }

                            i = Integer.parseInt(input);

                            if (i <= 0) {
                                throw new NumberFormatException("The student code cannot be zero or negative..");
                            }
                            String resultaoo = control.searchstudent(i);
                            if ("student not found".equals(resultaoo)) {
                            JOptionPane.showMessageDialog(null, "No student was found with that code", "student not found", JOptionPane.WARNING_MESSAGE);
                            break; 
                        }

                            valid = true;

                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null, e.getMessage(), "code invalid", JOptionPane.ERROR_MESSAGE);
                        }
                        } while (!valid);
                        if (valid) {
                            String courses=control.coursesOfStudents(i);
                            JOptionPane.showMessageDialog(null, courses, "register of courses", JOptionPane.INFORMATION_MESSAGE);

                        }
                    break;
                case 6:
                     JOptionPane.showMessageDialog(null, "Thank you for using our services, goodbye and have a nice day.", "register of courses", JOptionPane.INFORMATION_MESSAGE);
                    condition=false;
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "option invalid","register of courses" , JOptionPane.ERROR_MESSAGE);
                    break;
            }
                    

        }while(condition==true);
    
    }
}
