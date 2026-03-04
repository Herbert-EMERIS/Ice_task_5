/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package person;

public class Person {
    String firstName;
    String lastName;
    
    public Person(String firstName, String lastName){
            this.firstName = firstName;
            this.lastName = lastName;
    }
    public String getFullName() {
        return firstName + " " + lastName;
    }
}
