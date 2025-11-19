import java.io.*;
public class file
{
public static void main(String args[])throws IOException
{
file1 f1=new file1("input.txt");
int count=0;
FileReader fr=new FileReader(f1);
int c=0;
try
{
while(c!=-1)
{
c=fr.read();
if(c==(char)'')
count++;
}
System.out.println("no of words:"+(count+1));
}
finally
{
if(fr!=null)
fr.close();
}
}
}