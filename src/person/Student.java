/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package person;
import javax.swing.*;

public class Student extends Person {
    private final String studentNumber;
    
    public Student(String firstName, String lastName, String studentNumber) {
        super(firstName, lastName);
        this.studentNumber = studentNumber;
    }
    public String getStudentNumber() {
        return studentNumber; 
}}
