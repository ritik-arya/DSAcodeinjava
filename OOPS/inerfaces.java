public class inerfaces {
    public static void main(String[] args) {
        
    }
    
}
interface classA{
    void show();
}
interface classB{
   void show();
          
}

class CC implements classA,classB{

 public void show() {
        System.out.println("This is show method from CC");
    }
    
      
}
