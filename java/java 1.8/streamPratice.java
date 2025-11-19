import java.util.*;
import java.util.stream.*;

public class streamPratice{
    public static void main(String[] args) {
        List<Integer> mylist = new ArrayList<>();

        for (int i = 0; i < 100; i++) mylist.add(i);

            Stream<Integer> sqeutialStream = mylist.stream();

            Stream<Integer> parallelStream = mylist.parallelStream();

            Stream<Integer> highNums = parallelStream.filter(p-> p >90);
            highNums.forEach(p-> System.out.println("high Nums parallel = "+p));
            
            Stream<Integer> highNumsSeq = sqeutialStream.filter(p-> p >90);
            highNumsSeq.forEach(p-> System.out.println("high Nums Sequential = "+p));


       
    }
}