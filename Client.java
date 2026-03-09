import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) throws Exception {

        Socket socket = new Socket("localhost",5000);

        File file = new File("send.txt");

        FileInputStream fis = new FileInputStream(file);

        OutputStream os = socket.getOutputStream();

        byte[] buffer = new byte[4096];
        int read;

        while((read = fis.read(buffer)) > 0){
            os.write(buffer,0,read);
        }

        fis.close();
        os.close();
        socket.close();

        System.out.println("File sent successfully");
    }
}