import java.util.Scanner;

class person{
    private String name;
    private int age;

    // Getter method for 'name'
    public String getName() {
        return name;
    }

    // Setter method for 'name'
    public void setName(String name) {
        this.name = name;
    }

    public int getAge(){
        return age;
    }

    public void setAge(int age){
        if (age > 18){
            this.age = age;
            System.out.println("access granted");
        } else{
            throw new ArithmeticException("Access denied - You must be at least 18 years old.");
        }
    }

    static void showOutput(person p){
        System.out.println("Your name is" + p.getName());
        System.out.println("Your age is " + p.getAge());
    }
}
class Main {
    public static void main(String [] args){
        person persons = new person();
        Scanner scanner = new Scanner(System.in);


        System.out.println("What is your name:");
        String userName = scanner.nextLine();
        persons.setName(userName);

        System.out.println("What is your age");
        int userAge = scanner.nextInt();
        scanner.nextLine();
        persons.setAge(userAge);

        person.showOutput(persons);
    }
}
