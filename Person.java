/* import java.util.Scanner;
class Person1{
    private int age;

    public void setAge(int a){
        if(a<0)
        age=a;
    }
    public int getAge(){
        return age;

    }
}
class Person{
    public static void main(String args[]){
        Person1 ob=new Person1();
        ob.setAge(1);
        ob.setAge(0);
        System.out.println(ob.getAge());
    }
}                     */

//SUPER AND THIS
import java.util.Scanner;
class A{
}
class B extends A{
    B(){
        this(10);
    }
    B(int i){
        super();
        System.out.println("B");
    }
}
class Person{
    public static void main(String[] args){
        B OB=new B();
    }
}

