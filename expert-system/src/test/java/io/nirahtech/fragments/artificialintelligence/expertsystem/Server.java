package io.nirahtech.fragments.artificialintelligence.expertsystem;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Server {
    private final int port;
    private ExpertSystem expertSystem;
    private ServerSocket serverSocket;

    public Server(int port) {
        this.port = port;
        this.expertSystem = ExpertSystem.newInstance();
        this.expertSystem.loadAndAddRules(new File("src/test/resources/assistance-rules/account-assistance-scenario.rules.txt"));
        this.expertSystem.displayMermaidGraphOfRules();
        System.out.println("[INFO] Server initialized with port " + port);
    }

    public void start() {
        try {
            serverSocket = new ServerSocket(port);
            System.out.println("[INFO] Server started on port " + port);
            while (!serverSocket.isClosed()) {
                System.out.println("[INFO] Waiting for a client...");
                Socket clientSocket = serverSocket.accept();
                System.out.println("[INFO] Client connected: " + clientSocket.getInetAddress());
                handleClientCommunication(clientSocket);
            }
        } catch (IOException e) {
            System.err.println("[ERROR] Exception while starting server: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeConnections();
        }
    }


    private void handleClientCommunication(Socket clientSocket) throws IOException {
        final DataInputStream inputStream = new DataInputStream(new BufferedInputStream(clientSocket.getInputStream()));
        final DataOutputStream outputStream = new DataOutputStream(clientSocket.getOutputStream());
        final ClientConnection clientConnection = new ClientConnection(clientSocket, outputStream, inputStream);
        // session.loadAndAddRules(new File("src/test/resources/assistance-rules/account-assistance-scenario.rules.txt"));
        try {
            String welcomeMessage = Files.readString(Paths.get("src/test/resources/welcome.txt"));
            System.out.println("[INFO] Sending welcome message to client...");
            outputStream.writeUTF(welcomeMessage);
            outputStream.flush();

            System.out.println("[INFO] Starting Expert System resolution...");
            this.expertSystem.resolve(clientConnection);
            System.out.println("[INFO] Expert System resolution completed.");
        } catch (IOException e) {
            System.err.println("[ERROR] Communication issue: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println("[INFO] Client disconnected.");
    }

    private void closeConnections() {
        try {
            if (serverSocket != null) serverSocket.close();
            System.out.println("[INFO] Connections closed.");
        } catch (IOException e) {
            System.err.println("[ERROR] Error closing connections: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Server server = new Server(8888);
        server.start();
    }
}
