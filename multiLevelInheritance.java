class Animal{
String type;

Animal(String type){
    this.type = type;
}

    void eat(){
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal{

    String name;

    Dog(String type,String name) {
        super(type);
        this.name=name;
    }
    void bark() {
        System.out.println("Dog is barking");
    }
}


class Puppy extends Dog  {
    String color;

    Puppy(String type,String name,String color){
        super(type, name);
        this.color=color;
    }

    void weep() {
        System.out.println("Puppy is weeping");
    }

    void display() {
        System.out.println("Type of Mammal: " + type);
        System.out.println("Name of Dog: " + name);
        System.out.println("Color of Puppy: " + color);


    }

    
}

public class multiLevelInheritance {

public static void main(String[] args) {
        Puppy obj = new Puppy("Mammal","Tommy","Brown");

        obj.eat();   
        obj.bark();  
        obj.weep();

        obj.display();
    }
    
}

