package io.nirahtech.fragments.artificialintelligence.expertsystem;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

public class MessagesBroker {
    private final Socket socket;
    private final PrintWriter writer;
    private final InputStreamReader inputStreamReader;
    private final Consumer<String> onMessageReceivedHandler;
    private ExecutorService executorService;

    public MessagesBroker(final Socket socket, final PrintWriter writer,
            final InputStreamReader inputStreamReader, final Consumer<String> onMessageReceivedHandler)
            throws IOException {
        this.socket = socket;
        this.onMessageReceivedHandler = onMessageReceivedHandler;
        this.inputStreamReader = inputStreamReader;
        this.writer = writer;
    }

    public final void startListening() throws IOException {
        this.executorService = Executors.newSingleThreadExecutor();
        this.executorService.execute(() -> {
            try {
                StringBuilder data = new StringBuilder();
                int byteRead;
                
                while (this.socket.isConnected()) {
                    while ((byteRead = this.inputStreamReader.read()) != -1) {
                        data.append((char) byteRead);
                    }
                    if (onMessageReceivedHandler != null) {
                        onMessageReceivedHandler.accept(data.toString());
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
    
        });
    }

    public void sendMessage(final String message) throws IOException {
        if (socket.isConnected() && this.writer != null) {
            if (Objects.nonNull(message) && !message.isBlank()) {
                this.writer.write(message+"\n");
                this.writer.flush();
            }
        }
    }

    public void close() throws IOException {
        if (this.executorService != null) {
            this.executorService.shutdown(); // Arrêt en douceur
            try {
                this.executorService.awaitTermination(1, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        if (this.inputStreamReader != null)
        this.inputStreamReader.close();
        if (this.writer != null)
        this.writer.close();
        if (socket != null && !socket.isClosed())
            socket.close();
    }

}
