import java.io.BufferedReader;
import java.io.*;
import java.net.*;

class server{
    publi main(String[] args)throws Exception {
        ServerSocket ss = new ServerSocket(666);
      //ServerSocket ss = new ServerSocket(666);
        Socket s=ss.accept();
        DataOutputStream dataOutputStream=new DataOutputStream(s.getOutputStream());
        DataInputStream  dataInputStream =new DataInputStream (s.getInputStream());
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        String str="";
        String response="";
        while (!str.equals("bye")) {
            str=dataInputStream.readUTF();
            System.out.println("Client: "+str);
            if (str.equals("bye")) {
                System.out.println("end!!!");
                break;
            }         
            System.err.println("Server: ");
            response=br.readLine();
            dataOutputStream.writeUTF(response);
            dataOutputStream.flush();   
        }
    }
}