interface abc {
    void add();
    static void show(){
        System.out.println("show function called inside interface");
    }
    default void show1(){
        System.out.println("show1 function called inside interface");
    }
}
class test1 implements abc{
    public void add(){
        System.out.println("add function called inside xyz class");
    }
    public static void main(String args[]){
        test1 o = new test1();
        abc.show();

        // Default method from interface
        o.show1();
    }
}