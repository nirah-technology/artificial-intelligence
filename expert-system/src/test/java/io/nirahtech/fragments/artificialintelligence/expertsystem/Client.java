package io.nirahtech.fragments.artificialintelligence.expertsystem;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Client {
    
    private Socket socket;
    private DataInputStream inputStream;
    private DataOutputStream outputStream;
    private Scanner scanner;

    public Client(String address, int port) {
        if (!connectToServer(address, port)) {
            System.err.println("[CLIENT] Échec de la connexion au serveur.");
            return;
        }
        handleUserInput();
        closeConnections();
    }

    private boolean connectToServer(String address, int port) {
        try {
            socket = new Socket(address, port);
            System.out.println("[CLIENT] Connecté au serveur: " + address + ":" + port);
            outputStream = new DataOutputStream(socket.getOutputStream());
            inputStream = new DataInputStream(new BufferedInputStream(socket.getInputStream()));
            scanner = new Scanner(System.in);
            return true;
        } catch (UnknownHostException e) {
            System.err.println("[CLIENT] Hôte inconnu: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("[CLIENT] Erreur d'entrée/sortie: " + e.getMessage());
        }
        return false;
    }

    private void handleUserInput() {
        String userMessage = "";
        String welcomeMessage;
        try {
            welcomeMessage = inputStream.readUTF();
            System.out.println("Support: " + welcomeMessage);
        } catch (IOException e) {
            e.printStackTrace();
        }
        while (!userMessage.equalsIgnoreCase("Over")) {
            try {
                String messageFromSupport = inputStream.readUTF();
                System.out.println("Support: " + messageFromSupport);
                System.out.print("Me: ");
                userMessage = scanner.nextLine();
                outputStream.writeUTF(userMessage);
            } catch (IOException e) {
                System.err.println("[CLIENT] Erreur lors de l'envoi du message: " + e.getMessage());
            }
        }
    }

    private void closeConnections() {
        try {
            if (scanner != null) scanner.close();
            if (outputStream != null) outputStream.close();
            if (socket != null) socket.close();
            System.out.println("[CLIENT] Connexion fermée.");
        } catch (IOException e) {
            System.err.println("[CLIENT] Erreur lors de la fermeture des connexions: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new Client("127.0.0.1", 8888);
    }
}