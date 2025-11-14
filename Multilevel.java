class Person {
    void displayPerson() {
        System.out.println("I am a Person");
    }
}
class Student extends Person {
    void displayStudent() {
        System.out.println("I am a Student");
    }
}
class GraduateStudent extends Student {
    void displayGraduateStudent() {
        System.out.println("I am a Graduate Student");
    }
}
public class Multilevel {
    public static void main(String[] args) {
        GraduateStudent gs = new GraduateStudent();

        gs.displayPerson();         
        gs.displayStudent();         
        gs.displayGraduateStudent(); 
    }
}
