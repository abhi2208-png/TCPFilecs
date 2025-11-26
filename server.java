import java.io.*;
import java.net.*;

public class server {
    public static void main(String[] args) {
        int serverPortNumber = 5000;
        String saveDirectory = "new";

        try (ServerSocket serverSocket = new ServerSocket(serverPortNumber)) {
            System.out.println("Server ready. Waiting for incoming file");

            Socket clientSocket = serverSocket.accept();
            System.out.println("Client connected: " + clientSocket.getInetAddress());

            DataInputStream inputStream = new DataInputStream(clientSocket.getInputStream());
            String fileName = inputStream.readUTF();
            System.out.println("Receiving: " + fileName);

            try (FileOutputStream fileOutput = new FileOutputStream(saveDirectory + fileName)) {
                byte[] buffer = new byte[4096];
                int bytesRead;
                while ((bytesRead = inputStream.read(buffer)) != -1) {
                    fileOutput.write(buffer, 0, bytesRead);
                }
            }

            inputStream.close();
            clientSocket.close();
            System.out.println("Saved to: " + saveDirectory + fileName);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
} 
