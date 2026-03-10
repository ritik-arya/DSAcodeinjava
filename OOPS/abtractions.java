public class abtractions {
    public static void main(String[] args) {
        Dog d= new Dog();
        
        d.legs();
        d.eat();
    }
    
}

abstract  class Animal{

    //abstract class
    public Animal() {//constructor call
              System.out.println("Animal constuctor");
    }
    
       void eat(){
        System.out.println("eatings");
       }
       abstract  void legs();//yaha implement(like eski body nahi ho sakti hai) nahi, becouse abtract methed only give idea
       // jo ki ham Animal class ko kisi subclass me extends karenge to usme es method ko define karenge 
}

class Dog extends Animal{

    public Dog() {// jab mai dog ka object bana ke call karunga to ye apne parent ke constructo ko call karega 
        System.out.println("Dog constructor");
    }

    
    int leg=4;
    void bark(){
        System.out.println("Barkig");
    }
    void legs(){
        System.out.println(leg);
    }

}
