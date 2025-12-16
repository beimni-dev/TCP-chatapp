package client;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;
import java.util.Scanner;

public class ChatClient {

    public static void main(String[] args) {
        String server = "localhost";
        int port = 5000;

        try {
            Socket socket = new Socket(server, port);

            DataInputStream input = new DataInputStream(socket.getInputStream());
            DataOutputStream output = new DataOutputStream(socket.getOutputStream());

            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter your client ID: ");
            String clientId = scanner.nextLine();
            output.writeUTF(clientId);

            Thread readThread = new Thread(() -> {
                try {
                    while (true) {
                        String msg = input.readUTF();
                        System.out.println(msg);
                    }
                } catch (Exception e) {
                }
            });
            readThread.start();

            while (true) {
                String msg = scanner.nextLine();
                output.writeUTF(msg);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
