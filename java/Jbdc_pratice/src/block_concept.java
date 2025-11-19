public class block_concept {
    public static void main(String args[]) throws ClassNotFoundException {

        System.out.println("print only static block ");
        Class.forName("abc"); //load class

        System.out.println("\n  print static and instance block ");
        abc obj=new abc();
    }
}

class abc{
    static{
        System.out.println("static block");
    }

    {
        System.out.println("instance block");
    }
}
