package serverPackage;

import ClientPackage.Client;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;


public class Server {
    public static void main(String[] args) {
        int port = 8080;
        int clientCount = 0;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Serveur démarré sur le port " + port);
            System.out.println("En attente de connexions...");


            while (true) {
                Socket clientSocket = serverSocket.accept();
                clientCount++;

                Client cli = new Client(clientSocket, clientCount);
                cli.start();
            }

        } catch (IOException e) {
            System.out.println("Erreur du serveur : " + e.getMessage());
        }
    }
}
