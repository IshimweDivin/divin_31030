package person;

//Person class for Object-Oriented Programming Assignment

public class Person {

 // Instance variables
 String name;
 int age;
 String city;
 double height;

 // Static variable
 static int totalPeople = 0;

 // Method to display person information
 void displayInfo() {
     System.out.println("=== Person Information ===");
     System.out.println("Name: " + name);
     System.out.println("Age: " + age);
     System.out.println("City: " + city);
     System.out.println("Height: " + height + " m");
     System.out.println();
 }

 // Method to set height
 void setHeight(double h) {

     // Local variable to store old height
     double oldHeight = height;

     // Change height
     height = h;

     // Display height change
     System.out.println("Height changed from " +
             oldHeight + " to " + height + " m");
 }

 // Method to celebrate birthday
 void haveBirthday() {

     // Increase age by 1
     age++;

     // Birthday message
     System.out.println(name +
             " had a birthday! Now " +
             age + " years old.");
 }

 // Static method to display total people
 static void showTotalPeople() {
     System.out.println("Total people created: " + totalPeople);
 }
}
