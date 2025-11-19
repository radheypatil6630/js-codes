import java.util.HashSet;
import java.util.Set;

import javax.print.attribute.HashAttributeSet;

class Union_demo{
    public static void main(String[] args) {
        Set<Integer> set1=new HashSet<>();
        set1.add(1);
        set1.add(2);
        set1.add(3);

        Set<Integer> set2=new HashSet<>();
        set2.add(1);
        set2.add(2);
        set2.add(4);

        Set<Integer> unionset=new HashSet<>(set1);
        unionset.addAll(set2);

        System.out.println(unionset);
    }
}