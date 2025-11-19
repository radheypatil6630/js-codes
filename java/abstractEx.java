





public class abstractEx {
    public static void main(String[] args) {
       Circle c = new Circle();
       c.calculateArea();
       c.displayArea();

       Rectangle r = new Rectangle();
      r.calculateArea();
      r.displayArea();
      
       Triangle t = new Triangle();
         t.calculateArea();
         t.displayArea();
    }
    
}

abstract class Shape{
    
    public abstract  double calculateArea();
    public void displayArea(){
        System.out.println("result of area is :"+calculateArea());
    }
}

class  Circle extends Shape{
    private double radius = 3;
    public  double calculateArea(){
        return 3.14*radius*radius;
    }
    public void displayArea(){
        System.out.println("result of area is :"+calculateArea());
    }
}

class  Rectangle extends Shape{
    private double length = 4;
    private double breadth = 5;
    public  double calculateArea(){
        return length*breadth;
    }
    public void displayArea(){
        System.out.println("result of area is :"+calculateArea());
    }
}

class  Triangle extends Shape{
    private double base = 2;
    private double height = 4;
    public  double calculateArea(){
        return 0.5*base*height;
    }
    public void displayArea(){
        System.out.println("result of area is :"+calculateArea());
    }
}

