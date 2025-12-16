package server;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;
import java.util.ArrayList;

public class ClientHandler extends Thread {

    private static ArrayList<ClientHandler> clients = new ArrayList<>();

    private Socket socket;
    private DataOutputStream output;
    private String clientId;

    public ClientHandler(Socket socket) {
        this.socket = socket;
        clients.add(this);
    }

    public void run() {
        try {
            DataInputStream input = new DataInputStream(socket.getInputStream());
            output = new DataOutputStream(socket.getOutputStream());

            clientId = input.readUTF();
            broadcast(clientId + " joined the chat");

            while (true) {
                String msg = input.readUTF();
                broadcast(clientId + ": " + msg);
            }
        } catch (Exception e) {
            clients.remove(this);
            broadcast(clientId + " left the chat");
        }
    }

    private void broadcast(String msg) {
        for (ClientHandler client : clients) {
            try {
                client.output.writeUTF(msg);
            } catch (Exception e) {
            }
        }
    }
}
