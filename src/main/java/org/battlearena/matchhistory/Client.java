package org.battlearena.matchhistory;

import java.net.*;
import java.nio.charset.StandardCharsets;
import java.io.*;
import java.util.List;
import java.util.ArrayList;

public class Client {

    private Socket socket;
    private PrintWriter socketWriter;
    private BufferedReader socketReader;

    public Client() {
        this.socket = null;
        this.socketWriter = null;
        this.socketReader = null;

    }

    private boolean connect() {
        if (!isConnected()) {
            try {
                socket = new Socket("localhost", 5000); 
                socketReader = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
                socketWriter = new PrintWriter(
                        new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true);
                return true; 
            } catch (IOException e) {
                System.out.println("Could not connect to server. " + e.getMessage()); 
                disconnect();
                return false; 
            }
        } else {
            return true;
        }
    }

    private boolean isConnected() {
        return socketWriter != null && socket != null && !socket.isClosed();
    }

    public boolean relayMatchSummary(String matchSummary) {
        if (connect()) {
            socketWriter.println(matchSummary);
            return true;
        } else {
            return false;
        }
    }

    public List<String> getGameHistory() throws IOException {
        if (connect()) {
        
            ArrayList<String> gameHistory = new ArrayList<>();
            String response;
            while (true) {
                response = socketReader.readLine();
                if (response == null) {
                    System.out.println("Server connection closed before end transmission");
                    return null;
                }
                response = response.trim();
                if (response.equalsIgnoreCase("END")) {
                    break;
                }
                if (response.startsWith("ERROR:")) {
                    System.out.println(response);
                    return null;
                }
                gameHistory.add(response);
            }
            return gameHistory;
        } else {
            return null;
        }
    }

    public List<String> saveMatchAndGetHistory(String matchSummary) {
        if (connect()) {
            try {
                if (!relayMatchSummary(matchSummary)){
                    System.out.println("Could not send match summary to server");
                    return null;
                }

                return getGameHistory();

            } catch (IOException e) {
                System.out.println("Error receiving match history: " + e.getMessage());
                return null;
            } finally {
                disconnect();
            }
        } else {
            return null;
        }
    }

    private void disconnect() {
        try {
            if (socket != null) {
                socket.close();
            }
        } catch (IOException e) {
            System.out.println("Error closing connection " + e.getMessage());
        }
        socket = null;
        socketWriter = null;
        socketReader = null;
    }
}

