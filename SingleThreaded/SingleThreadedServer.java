import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;

public class SingleThreadedServer {
    
    public void run() throws IOException, UnknownHostException{
        int port = 8010;
        try (ServerSocket socket = new ServerSocket(port)) {
            socket.setSoTimeout(20000);
            while(true){
                System.out.println("Server is listening on port: "+port);
                try (Socket acceptedConnection = socket.accept();
                     PrintWriter toClient = new PrintWriter(acceptedConnection.getOutputStream(), true)) {
                    System.out.println("Connected to "+acceptedConnection.getRemoteSocketAddress());
                    toClient.println("Hello World from the server");
                }
            }
        }
    }

    public static void main(String[] args){
        SingleThreadedServer server = new SingleThreadedServer();
        try{
            server.run();
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }

}
