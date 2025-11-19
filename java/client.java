import java.io.*;
import java.net.*;

class client{
    public static void main(String[] args)throws Exception {
        Socket s=new Socket("localhost",666);
        DataOutputStream dataOutputStream=new DataOutputStream(s.getOutputStream());
        DataInputStream dataInputStream=new DataInputStream(s.getInputStream());
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        String str="";
        String respose="";
        while (!str.equals("bye")) {
            System.out.println("client: ");
            str=br.readLine();
            dataOutputStream.writeUTF(str);
        dataOutputStream.flush();
        if (str.equals("bye")) {
            break;
        }
respose=dataInputStream.readUTF();
System.out.println("serever: "+respose);

        }
    }
} 