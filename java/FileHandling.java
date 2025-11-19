import java.io.*;
import java.nio.BufferUnderflowException;

class FileHandling{
    public static void main(String[] args) {
        if(args.length==0){
            System.out.println("user data");
            System.exit(1);
        }
try{
        String file=args[0];
        BufferedReader reader=new BufferedReader(new FileReader(file));
        System.out.println("contents of file: ");
String line;
        while ((line=reader.readLine())!=null) {
System.out.println(line);            
        }
reader.close();
        System.out.println("do you want to add: ");
        BufferedReader usBufferedReader=new BufferedReader(new InputStreamReader(System.in));
        String userResponse=usBufferedReader.readLine();
        if (userResponse.equalsIgnoreCase("yes")) {
            BufferedWriter  writer=new BufferedWriter(new FileWriter(file,true));
            System.out.println("enter data: ");
            while (true) {
                String newData=usBufferedReader.readLine();
            if (newData.equalsIgnoreCase("exit")) {
                break;
            }
            writer.write(newData);
            writer.newLine();
     
            }
            writer.close();
            System.out.println("successfully added");
          
            }
            usBufferedReader.close();
}catch(IOException e){
    e.printStackTrace();
}
    }
}