@FunctionalInterface
interface abc {
    void add();
    static void show(){
        System.out.println("show function called inside interface");
    }
    default void show1(){
        System.out.println("show1 function called inside interface");
    }
}
class interfacePratice {
   
    public static void main(String args[]){
    //      abc ob =  new interfacePratice()
        
    //    public void add(){
    //         System.out.println("add function");
    //     }
    //     ob.add();

        abc o =  new abc(){
        
       public void add(){
            System.out.println("add function");
        }};
        o.add();
       

        //lambda function

        abc ab = ()->{
            System.out.print("add function using lamba");
        };
        ab.add();

        // Default method from interface
       
    }
}