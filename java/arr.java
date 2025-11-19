import java.util.Arrays;

public class arr {
    public static void main(String[] args) {
        int a[]=new int[4];
        a[0]=122;
        a[2]=112;
        a[3]=2;
        // a[4]=12;

        Arrays.sort(a);
       
        for(int i=0;i<a.length;i++)
        {
            System.out.print(a[i]+"\n");
        }
    }

    private static int reverse(int[] a) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'reverse'");
    }
    
}
