/* class Example1{
    private static Example1 instance;
    public static Example1 getInstance(){
        if(instance==null)
            instance=new Example1();
        return instance;
    }
    private Example1(){

    }
    public static void main(String args[]){
        Example1 s1=Example1.getInstance();
        System.out.println(s1);
        Example1 s2=Example1.getInstance();
        System.out.println(s2);
        System.out.println(s1==s2);
    }
}                         */

