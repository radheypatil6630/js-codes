import java.util.*;
import java.util.function.Consumer;

public class myConsumer{

    public static void main(String[] args) {
        List<Integer> mylist = new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            mylist.add(i);
        }
    
        Iterator<Integer> it = mylist.iterator();
        while(it.hasNext()){
            Integer i = it.next();
            System.err.println("iterator value : "+i);
        }

        mylist.forEach(new Consumer<Integer>(){
            public void accept(Integer t){
                System.out.println("using for each : "+t);
            }
            
        });


        
    }
}