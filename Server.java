import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) throws Exception {

        ServerSocket serverSocket = new ServerSocket(5000);
        System.out.println("Server Started...");

        Socket socket = serverSocket.accept();
        System.out.println("Client Connected");

        DataInputStream dis = new DataInputStream(socket.getInputStream());

        FileOutputStream fos = new FileOutputStream("received_file.txt");

        byte[] buffer = new byte[4096];
        int read;

        while((read = dis.read(buffer)) > 0){
            fos.write(buffer,0,read);
        }

        fos.close();
        dis.close();
        socket.close();

        System.out.println("File received successfully");
    }
}