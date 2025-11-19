import java.lang.reflect.Array;
import java.util.Arrays;

public class palindrome {
    public static void main(String args[]){
        String str="radheyyehdar";

      String arr[]= str.split("");// split string by each character
      String array2[]=new String[arr.length];
      
    
       for (int i=arr.length-1;i>=0;i--) {
       
        array2[arr.length-1-i]=arr[i];
    
        
       }

    //    for (String new_array : array2) {
        
       
    //    }
          if (Arrays.equals(array2,arr)) {
        System.out.print("string is palindrome");
       }else{
        System.out.print("string is not palindrome");
       }

    }
}
