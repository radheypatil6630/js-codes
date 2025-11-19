public class str
{
public static void main(String args[])
 {
  String str1="Radhey";
  String str2="java";
  String str3="samu";
int l1=str1.length();
System.out.println("Length of string :"+l1);
 char ch1=str1.charAt(2);
System.out.println("char at second index :"+ch1);
boolean eql=str1.equals("welcome");
System.out.println("String is equal or not "+eql);
int cmp=str1.compareTo(str2);
System.out.println(cmp);
 }
}
