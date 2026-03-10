public class polimorphism {// polymorphism stand for many+ form, same fuction different behavior , 
    // it is many tow type of polymorphism 1->compile time polimorphism (static)method Overloading,2-> Run time polymorphism (Dynamic ) method Overriding
    public static void main(String[] args) {
        // claculator c=new claculator();
        // System.out.println( c.sum(3, 4));
        // System.out.println(c.sum((float)3.3, (float)4.7));
        // System.out.println( c.sum(3, 4,5));
        // Girl g1=new Girl();
        // g1.bihav();
        Boy b1 =new Boy();
        b1.name();
    }
}
class claculator{
    // method overloading
    int sum(int a ,int b){
        return a+b;
    }
    int sum(float a ,float  b){
        return (int)(a+b);
    }
    int sum(int a ,int b,int c){
        return a+b+c;
    }
}

//method overriding  ----> isme jiska ham object banayenge usii ka method call hoga override karne ke bad
class Boy{
    void bihav(){
        System.out.println("this is good boy");
    }
    void name(){
        System.out.println( "shashi");
    }

}
class Girl extends Boy{//
    void bihav(){
        System.out.println("this is good girl");
    }
    void name(){
        System.out.println( "shaskhi");
    }
}
