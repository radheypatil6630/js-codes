import java.util.*;
import java.io.*;
class LinkedList_collection{
    public static void main(String args[])throws Exception{
        BufferedReader br=new BufferedReader(new FileReader("abc.txt"));
        LinkedList<String> l=new LinkedList<>();
        String line="";
        while ((line=br.readLine())!=null) {
            l.add(line);

        }
        Collections.reverse(l);
        Iterator<String> iterator=l.iterator();
        while (iterator.hasNext()) {
            String item=iterator.next();
            System.out.println(item);
        }
    }
}