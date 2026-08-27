import java.net.*;
import java.io.*;
import java.time.LocalTime;
import java.util.*;

class Client{
    public static void main(String[] args){
        Socket socket;
        InputStream input;
        InputStreamReader in;
        BufferedReader buf;
        OutputStream output;
        PrintWriter out;
        try{
            socket = new Socket("127.0.0.1",5678);
            input = socket.getInputStream();
            in = new InputStreamReader(input);
            buf = new BufferedReader(in);
            output = socket.getOutputStream();
            out = new PrintWriter(output, true);
            Scanner sc = new Scanner(System.in);
            String message = "";
            while(!message.equals("bye")){
                message = sc.nextLine();
                out.println(message);
                String response = buf.readLine();
                System.out.println("Server Responded : " + response);
            }
            System.out.println("Connection Terminated");
            buf.close();
            out.close();
            socket.close();                
        }
        catch (Exception e){
            log("Exception occured bitch");
        }
    }
    public static void log(String l){
        System.out.println("["+LocalTime.now()+"] Client Log : "+l);
    }
}