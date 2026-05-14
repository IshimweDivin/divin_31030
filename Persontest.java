package person;

//Main class to test the Person class

public class Persontest {

 public static void main(String[] args) {

     // Creating first person
     Person person1 = new Person();
     person1.name = "Divin";
     person1.age = 33;
     person1.city = "nyarutarama";
     person1.height = 1.85;

     Person.totalPeople++;

     // Creating second person
     Person person2 = new Person();
     person2.name = "Kenny";
     person2.age = 60;
     person2.city = "kacyiru";
     person2.height = 1.75;

     Person.totalPeople++;

     // Creating third person
     Person person3 = new Person();
     person3.name = "Ganza";
     person3.age = 62;
     person3.city = "Gatenga";
     person3.height = 1.87;

     Person.totalPeople++;

     // Display information
     person1.displayInfo();
     person2.displayInfo();
     person3.displayInfo();

     // Testing setHeight method
     System.out.println("--- Setting Heights ---");

     person1.setHeight(1.68);
     person2.setHeight(1.82);

     System.out.println();

     // Testing haveBirthday method
     System.out.println("--- Birthday Time! ---");

     person1.haveBirthday();

     System.out.println();

     // Creating 5 more people using a loop
     System.out.println("--- Creating 5 more people ---");

     for (int i = 1; i <= 5; i++) {

         Person p = new Person();

         p.name = "Person" + i;
         p.age = 20 + i;
         p.city = "City" + i;
         p.height = 1.70 + (i * 0.01);

         Person.totalPeople++;

         p.displayInfo();
     }

     // Display total people
     Person.showTotalPeople();
 }
}
