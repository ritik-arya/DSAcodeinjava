public class inheritance {
    public static void main(String[] args) {
        //  Car car= new Car();
        //  car.speed();
        // Swift s1=new Swift();
        // s1.color();
        model m1 =new model();
        m1.color();
    }
}
class Car{
    void speed(){
        System.out.println("100Km/h");
    }
    void  color(){
           System.out.println("black");
    }
}
// class Swift extends Car{// single level 
//     void milage(){
//         System.out.println("1l->30Km/h");
//     }
// }
// class Toyota extends Swift{// multi level
//     void size(){
//            System.out.println("big ");
//     }
// }

//  hierarchial level
// class Swift extends Car{
//     void milage(){
//         System.out.println("1l->30Km/h");
//     }
// }
// class Toyota extends Car{
//     void size(){
//            System.out.println("big ");
//     }
// }

//hybrid level inharitance

class Swift extends Car{
    void milage(){
        System.out.println("1l->30Km/h");
    }
}
class Toyota extends Car{
    void size(){
           System.out.println("big ");
    }
}

class model extends  Swift{
    void  model(){
        System.out.println("swift310");
    }
}

