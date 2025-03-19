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
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import io.nirahtech.fragments.artificialintelligence.expertsystem.facts.Fact;

public class Server implements UserInterface {
    private final int port;
    private ExpertSystem expertSystem;
    private ServerSocket serverSocket;
    private Socket clientSocket;
    private DataInputStream inputStream;
    private DataOutputStream outputStream;

    public Server(int port) {
        this.port = port;
        this.expertSystem = new ExpertSystem(this);
        this.expertSystem.loadAndAddRules(new File("src/test/resources/original.rules.txt"));
        System.out.println("[INFO] Server initialized with port " + port);
    }

    public void start() {
        try {
            serverSocket = new ServerSocket(port);
            System.out.println("[INFO] Server started on port " + port);
            System.out.println("[INFO] Waiting for a client...");

            clientSocket = serverSocket.accept();
            System.out.println("[INFO] Client connected: " + clientSocket.getInetAddress());

            setupStreams();
            handleClientCommunication();
        } catch (IOException e) {
            System.err.println("[ERROR] Exception while starting server: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeConnections();
        }
    }

    private void setupStreams() throws IOException {
        inputStream = new DataInputStream(new BufferedInputStream(clientSocket.getInputStream()));
        outputStream = new DataOutputStream(clientSocket.getOutputStream());
        System.out.println("[INFO] Data streams set up successfully.");
    }

    private void handleClientCommunication() {
        String message;
        try {
            String welcomeMessage = Files.readString(Paths.get("src/test/resources/welcome.txt"));
            System.out.println("[INFO] Sending welcome message to client...");
            outputStream.writeUTF(welcomeMessage);
            outputStream.flush();

            // Uncomment this block if you want to log all received messages from the client
            // while (!(message = inputStream.readUTF()).equalsIgnoreCase("Over")) {
            //     System.out.println("[CLIENT] " + message);
            // }

            System.out.println("[INFO] Starting Expert System resolution...");
            this.expertSystem.resolve();
            System.out.println("[INFO] Expert System resolution completed.");
        } catch (IOException e) {
            System.err.println("[ERROR] Communication issue: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println("[INFO] Client disconnected.");
    }

    private void closeConnections() {
        try {
            if (inputStream != null) inputStream.close();
            if (outputStream != null) outputStream.close();
            if (clientSocket != null) clientSocket.close();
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

    @Override
    public int askIntegerValue(Question question) {
        int value = -1;
        if (clientSocket != null && clientSocket.isConnected() && outputStream != null) {
            String userResponse = null;
            try {
                System.out.println("[INFO] Asking integer question: " + question.text());
                outputStream.writeUTF(question.text()+"\n");
                outputStream.flush();
                userResponse = inputStream.readUTF();
                System.out.println("[INFO] Received response: " + userResponse);
            } catch (IOException e) {
                System.err.println("[ERROR] Error during communication: " + e.getMessage());
            }
            if (userResponse != null) {
                try {
                    value = Integer.parseInt(userResponse.strip());
                    System.out.println("[INFO] Parsed integer value: " + value);
                } catch (NumberFormatException exception) {
                    System.err.println("[ERROR] Invalid integer format: " + userResponse);
                }
            } 
        }
        return value;
    }

    @Override
    public boolean askBooleanValue(Question question) {
        boolean value = false; // Default value
        List<String> trueValues = List.of("oui", "yes", "true", "vrai");
        List<String> falseValues = List.of("non", "no", "false", "faux");
    
        if (clientSocket != null && clientSocket.isConnected() && outputStream != null && inputStream != null) {
            try {
                System.out.println("[INFO] Asking boolean question: " + question.text());
                outputStream.writeUTF(question.text());
                outputStream.flush();
    
                String userResponse;
                do {
                    userResponse = inputStream.readUTF().strip().toLowerCase();
                    System.out.println("[INFO] Received boolean response: " + userResponse);
                } while (!trueValues.contains(userResponse) && !falseValues.contains(userResponse));
    
                value = trueValues.contains(userResponse);
                System.out.println("[INFO] Parsed boolean value: " + value);
            } catch (IOException e) {
                System.err.println("[ERROR] Communication error: " + e.getMessage());
                e.printStackTrace();
            }
        }
        return value;
    }
    

    @Override
    public String askStringValue(Question question) {
        String value = null;
        if (clientSocket != null && clientSocket.isConnected() && outputStream != null && inputStream != null) {
            try {
                System.out.println("[INFO] Asking string question: " + question.text());
                outputStream.writeUTF(question.text());
                outputStream.flush();
                value = inputStream.readUTF();
                System.out.println("[INFO] Received string response: " + value);
            } catch (IOException e) {
                System.err.println("[ERROR] Error during communication: " + e.getMessage());
                e.printStackTrace();
            }
        }
        return value;
    }

    @Override
    public float askFloatValue(Question question) {
        float value = -1.0f;
        if (clientSocket != null && clientSocket.isConnected() && outputStream != null && inputStream != null) {
            String userResponse = null;
            try {
                System.out.println("[INFO] Asking float question: " + question.text());
                outputStream.writeUTF(question.text());
                outputStream.flush();
                userResponse = inputStream.readUTF();
                System.out.println("[INFO] Received response: " + userResponse);
            } catch (IOException e) {
                System.err.println("[ERROR] Error during communication: " + e.getMessage());
                e.printStackTrace();
            }
            if (userResponse != null) {
                try {
                    value = Float.parseFloat(userResponse.strip());
                    System.out.println("[INFO] Parsed float value: " + value);
                } catch (NumberFormatException exception) {
                    System.err.println("[ERROR] Invalid float format: " + userResponse);
                }
            }
        }
        return value;
    }
    

    @Override
    public LocalDateTime askDateTimeValue(Question question) {
        LocalDateTime value = null;
        if (clientSocket != null && clientSocket.isConnected() && outputStream != null && inputStream != null) {
            String userResponse = null;
            try {
                System.out.println("[INFO] Asking datetime question: " + question.text());
                outputStream.writeUTF(question.text());
                outputStream.flush();
                userResponse = inputStream.readUTF();
                System.out.println("[INFO] Received datetime response: " + userResponse);
            } catch (IOException e) {
                System.err.println("[ERROR] Error during communication: " + e.getMessage());
                e.printStackTrace();
            }
            if (userResponse != null) {
                try {
                    value = LocalDateTime.parse(userResponse.strip());
                    System.out.println("[INFO] Parsed datetime value: " + value);
                } catch (Exception exception) {
                    System.err.println("[ERROR] Invalid datetime format: " + userResponse);
                }
            }
        }
        return value;
    }

    @Override
    public LocalDate askDateValue(Question question) {
        LocalDate value = null;
        if (clientSocket != null && clientSocket.isConnected() && outputStream != null && inputStream != null) {
            String userResponse = null;
            try {
                System.out.println("[INFO] Asking date question: " + question.text());
                outputStream.writeUTF(question.text());
                outputStream.flush();
                userResponse = inputStream.readUTF();
                System.out.println("[INFO] Received date response: " + userResponse);
            } catch (IOException e) {
                System.err.println("[ERROR] Error during communication: " + e.getMessage());
                e.printStackTrace();
            }
            if (userResponse != null) {
                try {
                    value = LocalDate.parse(userResponse.strip());
                    System.out.println("[INFO] Parsed date value: " + value);
                } catch (Exception exception) {
                    System.err.println("[ERROR] Invalid date format: " + userResponse);
                }
            }
        }
        return value;
    }

    @Override
    public LocalTime askTimeValue(Question question) {
        LocalTime value = null;
        if (clientSocket != null && clientSocket.isConnected() && outputStream != null && inputStream != null) {
            String userResponse = null;
            try {
                System.out.println("[INFO] Asking time question: " + question.text());
                outputStream.writeUTF(question.text());
                outputStream.flush();
                userResponse = inputStream.readUTF();
                System.out.println("[INFO] Received time response: " + userResponse);
            } catch (IOException e) {
                System.err.println("[ERROR] Error during communication: " + e.getMessage());
                e.printStackTrace();
            }
            if (userResponse != null) {
                try {
                    value = LocalTime.parse(userResponse.strip());
                    System.out.println("[INFO] Parsed time value: " + value);
                } catch (Exception exception) {
                    System.err.println("[ERROR] Invalid time format: " + userResponse);
                }
            }
        }
        return value;
    }

    @Override
    public void displayFacts(List<Fact> facts) {
        if (clientSocket != null && clientSocket.isConnected() && outputStream != null && inputStream != null) {
            try {
                for (Fact fact : facts) {
                    outputStream.writeUTF("Fact: " + fact.toString());
                    outputStream.flush();
                    System.out.println("[INFO] Sent fact: " + fact.toString());
                }
            } catch (IOException e) {
                System.err.println("[ERROR] Communication error: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    @Override
    public void displayRules(List<Rule> rules) {
        if (clientSocket != null && clientSocket.isConnected() && outputStream != null && inputStream != null) {
            try {
                for (Rule rule : rules) {
                    outputStream.writeUTF("Rule: " + rule.toString());
                    outputStream.flush();
                    System.out.println("[INFO] Sent rule: " + rule.toString());
                }
            } catch (IOException e) {
                System.err.println("[ERROR] Communication error: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
}
