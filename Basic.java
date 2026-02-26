import java.util.Scanner;
class Basic{
    // void display(Basic t){
    //     System.out.println("dip");
    //     System.out.println(t);

    // }
    // Basic print(Basic Z){
    //     System.out.println("print");
    //     return new Basic();

    // }
    // public static void main(String[] args) {
    //     Scanner sc=new Scanner(System.in);
    //     Basic ob=new Basic();
    //     Basic obj=new Basic();
    //     ob.display(obj);
    //       System.out.println(obj);
    //       Basic copyob=ob.print(obj);
    //         System.out.println(copyob);
        
    // }

    //Copy constructor
int laptop;
Basic(){

}
Basic(int value){
    //this();
    //this(value+20.4);
    System.out.println("int parameter");
}
Basic(double num){
    //this();
    //this((int)num);
    System.out.println("double Parameter");
}
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    Basic obj =new Basic(50.6);


}
}

   