public class constructor {
    public static void main(String[] args) {
      Student s1=new Student();
      s1.name="ritik";
      s1.age=20;
      s1.roll=38;
      s1.passwords="wert";
      s1.marks[0]=50;
      s1.marks[1]=60;
      s1.marks[2]=70;

      Student s2=new Student(s1);
      s2.passwords="asdf";
      System.out.println(s2.passwords);
      s1.marks[1]=80;
      for (int i = 0; i < s2.marks.length; i++) {
        System.out.println(s2.marks[i]);
        
      }
     


        
    }
    
}
class Student{
    String name;
    int age;
    int roll;
    String passwords;
    int marks[];


    // public Student(Student s1) {
    //     marks=new  int[3];// shallow copy
    //     this.name = s1.name;
    //     this.age = s1.age;
    //     this.roll = s1.roll;
    //     marks=s1.marks;
    // }
    public Student(Student s1) {
        marks=new  int[3];// deep copy
        this.name = s1.name;
        this.age = s1.age;
        this.roll = s1.roll;
        this.passwords=s1.passwords;
        for (int i = 0; i < marks.length; i++) {
            this.marks[i]=s1.marks[i];
        
      }
        
    }
         
    // constructor
    public Student( ) {
         marks=new  int[3];
        System.out.println(" constructor is called");
    }
    public Student(int a) {
         marks=new  int[3];
        System.out.println(" constructor is called void");
    }
    
}
