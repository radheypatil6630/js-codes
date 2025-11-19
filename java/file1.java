import java.io.FileWriter;
import java.io.IOException;
class file1
{
 public static void main(String args[])throws IOException
 {
  String str="file handling in java using "+"file writer and reader";

FileWriter f=new FileWriter("output.txt");
for(int i=0;i<str.length();i++)
f.write(str.charAt(i));
System.out.println("successfully");
f.close();
}
}
