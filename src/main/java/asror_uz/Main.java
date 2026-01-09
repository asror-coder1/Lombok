package asror_uz;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        Person nomli clasddan obj olindi

        Person person = new Person();
        person.setGender("Erkak");
        person.setAge(15);
        person.setName("Umar");

        System.out.println(person.getName() + "\n" + person.getGender());

        System.out.println("\n");


        Animal animal = new Animal();
        animal.setName("Lion");
        animal.setGender("female");
        animal.setAge(12);

        System.out.println(animal.getName() + "\n" + animal.getGender() + "\n" + animal.getAge());
    }
}