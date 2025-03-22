package io.nirahtech.fragments.artificialintelligence.expertsystem;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;

import io.nirahtech.fragments.artificialintelligence.expertsystem.facts.Fact;

public class ClientConnection implements ExpertSystemUserInterface {
    private final Socket clientSocket;
    private final DataOutputStream outputStream;
    private final DataInputStream inputStream;
    
    ClientConnection(Socket clientSocket, DataOutputStream outputStream, DataInputStream inputStream) {
        this.clientSocket = clientSocket;
        this.outputStream = outputStream;
        this.inputStream = inputStream;
    }
    
    @Override
    public int askIntegerValue(Question question) {
        int value = -1;
        if (clientSocket != null && clientSocket.isConnected() && outputStream != null) {
            try {
                System.out.println("[INFO] Asking integer question: " + question.text());
                outputStream.writeUTF(question.text()+"\n");
                outputStream.flush();
                String userResponse = null;
                boolean validResponse = false;
                do {
                    if (userResponse != null) {
                        outputStream.writeUTF("La réponse n'est pas valide."+"\n");
                        outputStream.flush();
                        System.out.println("[INFO] Invalid response");
                    }
                    userResponse = inputStream.readUTF().strip().toLowerCase();
                    try {
                        value = Integer.parseInt(userResponse.strip());
                        System.out.println("[INFO] Parsed integer value: " + value);
                        validResponse = true;
                    } catch (NumberFormatException exception) {
                        System.err.println("[ERROR] Invalid integer format: " + userResponse);
                    }
                } while (!validResponse);

                System.out.println("[INFO] Received response: " + userResponse);
            } catch (IOException e) {
                System.err.println("[ERROR] Error during communication: " + e.getMessage());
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
                outputStream.writeUTF(question.text()+"\n");
                outputStream.flush();
    
                String userResponse = null;
                do {
                    if (userResponse != null) {
                        outputStream.writeUTF("La réponse n'est pas valide."+"\n");
                        outputStream.flush();
                        System.out.println("[INFO] Invalid response");
                    }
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
                outputStream.writeUTF(question.text()+"\n");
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
        float value = -1;
        if (clientSocket != null && clientSocket.isConnected() && outputStream != null) {
            try {
                System.out.println("[INFO] Asking integer question: " + question.text());
                outputStream.writeUTF(question.text()+"\n");
                outputStream.flush();
                String userResponse = null;
                boolean validResponse = false;
                do {
                    if (userResponse != null) {
                        outputStream.writeUTF("La réponse n'est pas valide."+"\n");
                        outputStream.flush();
                        System.out.println("[INFO] Invalid response");
                    }
                    userResponse = inputStream.readUTF().strip().toLowerCase();
                    try {
                        value = Float.parseFloat(userResponse.strip());
                        System.out.println("[INFO] Parsed integer value: " + value);
                        validResponse = true;
                    } catch (NumberFormatException exception) {
                        System.err.println("[ERROR] Invalid integer format: " + userResponse);
                    }
                } while (!validResponse);

                System.out.println("[INFO] Received response: " + userResponse);
            } catch (IOException e) {
                System.err.println("[ERROR] Error during communication: " + e.getMessage());
            }
        }
        return value;
    }
    

    @Override
    public LocalDateTime askDateTimeValue(Question question) {
        LocalDateTime value = null;
        if (clientSocket != null && clientSocket.isConnected() && outputStream != null && inputStream != null) {
            String userResponse = null;
            boolean validResponse = false;
            try {
                System.out.println("[INFO] Asking datetime question: " + question.text());
                outputStream.writeUTF(question.text() + "\n");
                outputStream.flush();
                do {
                    if (userResponse != null) {
                        outputStream.writeUTF("La réponse n'est pas valide." + "\n");
                        outputStream.flush();
                        System.out.println("[INFO] Invalid response");
                    }
                    userResponse = inputStream.readUTF().strip();
                    try {
                        value = LocalDateTime.parse(userResponse);
                        System.out.println("[INFO] Parsed datetime value: " + value);
                        validResponse = true;
                    } catch (DateTimeParseException exception) {
                        System.err.println("[ERROR] Invalid datetime format: " + userResponse);
                    }
                } while (!validResponse);
            } catch (IOException e) {
                System.err.println("[ERROR] Error during communication: " + e.getMessage());
            }
        }
        return value;
    }
    @Override
    public LocalDate askDateValue(Question question) {
        LocalDate value = null;
        if (clientSocket != null && clientSocket.isConnected() && outputStream != null && inputStream != null) {
            String userResponse = null;
            boolean validResponse = false;
            try {
                System.out.println("[INFO] Asking date question: " + question.text());
                outputStream.writeUTF(question.text() + "\n");
                outputStream.flush();
                do {
                    if (userResponse != null) {
                        outputStream.writeUTF("La réponse n'est pas valide." + "\n");
                        outputStream.flush();
                        System.out.println("[INFO] Invalid response");
                    }
                    userResponse = inputStream.readUTF().strip();
                    try {
                        value = LocalDate.parse(userResponse);
                        System.out.println("[INFO] Parsed date value: " + value);
                        validResponse = true;
                    } catch (DateTimeParseException exception) {
                        System.err.println("[ERROR] Invalid date format: " + userResponse);
                    }
                } while (!validResponse);
            } catch (IOException e) {
                System.err.println("[ERROR] Error during communication: " + e.getMessage());
            }
        }
        return value;
    }
    @Override
    public LocalTime askTimeValue(Question question) {
        LocalTime value = null;
        if (clientSocket != null && clientSocket.isConnected() && outputStream != null && inputStream != null) {
            String userResponse = null;
            boolean validResponse = false;
            try {
                System.out.println("[INFO] Asking time question: " + question.text());
                outputStream.writeUTF(question.text() + "\n");
                outputStream.flush();
                do {
                    if (userResponse != null) {
                        outputStream.writeUTF("La réponse n'est pas valide." + "\n");
                        outputStream.flush();
                        System.out.println("[INFO] Invalid response");
                    }
                    userResponse = inputStream.readUTF().strip();
                    try {
                        value = LocalTime.parse(userResponse);
                        System.out.println("[INFO] Parsed time value: " + value);
                        validResponse = true;
                    } catch (DateTimeParseException exception) {
                        System.err.println("[ERROR] Invalid time format: " + userResponse);
                    }
                } while (!validResponse);
            } catch (IOException e) {
                System.err.println("[ERROR] Error during communication: " + e.getMessage());
            }
        }
        return value;
    }
    
    @Override
    public void displayFacts(List<Fact> facts) {
        if (clientSocket != null && clientSocket.isConnected() && outputStream != null && inputStream != null) {
            try {
                for (Fact fact : facts) {
                    outputStream.writeUTF("Fact: " + fact.toString()+"\n");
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
                    outputStream.writeUTF("Rule: " + rule.toString()+"\n");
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
