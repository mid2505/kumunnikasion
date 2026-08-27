import java.net.*;
import java.io.*;
import java.time.LocalTime;

class Server{
    public static void main(String[] args){
        ServerSocket server;
        Socket socket;
        InputStream input;
        InputStreamReader in;
        BufferedReader buf;
        OutputStream output;
        PrintWriter out;
        try{
            server = new ServerSocket(5678);
            socket = server.accept();
            input = socket.getInputStream();
            in = new InputStreamReader(input);
            buf = new BufferedReader(in);
            output = socket.getOutputStream();
            out = new PrintWriter(output, true);
            String message = "";
            while(!message.equals("bye")){
                message = buf.readLine();
                log("Server received the message : "+message);
                out.println("I'm Server : you have sent -> "+message);   
            }
            System.out.println("Connection Terminated");
            buf.close();
            out.close();
            socket.close();
            server.close();
        }
        catch (Exception e){
            log("Exception occured bitch");
        }
    }
    public static void log(String l){
        System.out.println("["+LocalTime.now()+"] Server Log : "+l);
    }
}