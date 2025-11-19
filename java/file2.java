import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
 class file2
{
public static void main(String args[])throws IOException
{
int ch;
FileReader fr=null;
try
{
fr=new FileReader("g.txt");
}
catch(FileNotFoundException fe)
{
 System.out.println("file not found");
}
while((ch=fr.read())!=-1)
System.out.println((char)ch);
fr.close();
}
}