import java.io.*;
import java.net.*;

public class client {
    public static void main(String[] args) {
        String serverHost ="localhost";
        int serverPortNumber= 5000;
        String localFilePath = "new.pdf";

        try (Socket fileSocket=new Socket(serverHost, serverPortNumber)) {
            File fileToSend=new File(localFilePath);
            FileInputStream fileInput=new FileInputStream(fileToSend);
            DataOutputStream outputStream=new DataOutputStream(fileSocket.getOutputStream());

            outputStream.writeUTF(fileToSend.getName());

            byte[] buffer=new byte[4096];
            int bytesRead;
            while ((bytesRead=fileInput.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }

            fileInput.close();
            outputStream.close();
            fileSocket.close();

            System.out.println("Upload Done: Sent"+fileToSend.getName()+"from local client folder");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
