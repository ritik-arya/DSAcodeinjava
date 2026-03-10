public class classAndObject {
    public static void main(String[] args) {
    Persion p1=new Persion();// jaha p1 ek object hai jo ek class ka intance hai taki vo class ki data aur operation ka access kar sake aur usko hold kar sake
    p1.setName("ritik");
    System.out.println(p1.name);
    p1.setage(20);
    p1.getage();// agr variable ke samne access Modifier jaise keyWord lage ho to vaha ham noramy karike se data aur variable ko store nahi kar skte to hame getter aur setter ka use karke dipplay and add karna hoga

    
   

    

    }

}

class Persion { // ye mera class hai ,jo mane ek blueprint banaya hai,aurjaha ye class shere karti hai anpi property like (name ,age)and behaviour like (sename(),setage() methed) 
      String name;
    private int age;

    void setName(String NewName) {
       this.name = NewName;
    }
      void getage(){
        System.out.println(age);
      }
    void setage(int Nage) {
        this.age = Nage;// this keyword are used to refers to current piece of code
    }

}
