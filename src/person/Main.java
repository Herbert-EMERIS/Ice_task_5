/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package person;

public class Main {
    public static void main(String[] args) {
        
        Student student = new Student("Herbert", "Titus", "ST10488458");
        
        System.out.println("Name: " +
                student.getFullName());
        System.out.println("Student Number: " + 
                student.getStudentNumber());
    }
    
}
