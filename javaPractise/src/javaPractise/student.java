package javaPractise;

//Use this editor to write, compile and run your Java code online
class Student {
 String name;
 int age;

 // Constructor 1
 Student(String name, int age) {
     //this("Unknown", 0);  // calls Constructor 2
     System.out.println("Default constructor called");
 }

 // Constructor 2
 /*Student(String name, int age) {
     this.name = name;
     this.age = age;
     System.out.println("Parameterized constructor called: " + name + ", " + age);
 }*/
}

