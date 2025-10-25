package ClientPackage;

import java.io.*;
import java.net.Socket;


public class Client extends Thread {
    private Socket clientSocket;
    private int clientNumber;


    public Client(Socket socket, int clientNumber) {
        this.clientSocket = socket;
        this.clientNumber = clientNumber;
    }


    public void run() {
        try {

            BufferedReader reader = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter writer = new PrintWriter(clientSocket.getOutputStream(), true);
            writer.println("Bienvenue, vous êtes le client n°" + clientNumber);
            System.out.println("Client n " + clientNumber + " connecté depuis " + clientSocket.getRemoteSocketAddress());
            String message;
            while ((message = reader.readLine()) != null) {
                System.out.println("Client " + clientNumber + " : " + message);
                writer.println("Message reçu : " + message);
            }
            reader.close();
            writer.close();
            clientSocket.close();

        } catch (IOException e) {
            System.out.println("Erreur avec le client n°" + clientNumber + " : " + e.getMessage());
        }
    }
}
