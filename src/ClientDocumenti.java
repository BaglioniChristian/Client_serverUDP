import java.io.FileOutputStream;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class ClientDocumenti {

    public static void main(String[] args) {
        String hostname = "localhost";
        int port = 5000; // stessa porta del server

        try (DatagramSocket socket = new DatagramSocket()) {
            // Timeout opzionale: se il server non risponde in 5 secondi, il client lancia un'eccezione
            socket.setSoTimeout(5000);

            // Nome del documento da richiedere
            String nomeDocumento = "reti";
            byte[] sendBuffer = nomeDocumento.getBytes();
            InetAddress address = InetAddress.getByName(hostname);

            // 1. Invio richiesta
            DatagramPacket packetToSend = new DatagramPacket(
                    sendBuffer, sendBuffer.length, address, port);
            socket.send(packetToSend);
            System.out.println("Richiesta inviata: " + nomeDocumento);

            // 2. Attesa risposta
            byte[] receiveBuffer = new byte[65535]; // buffer grande per il documento
            DatagramPacket packetReceived = new DatagramPacket(receiveBuffer, receiveBuffer.length);

            socket.receive(packetReceived); // Bloccante

            // 3. Salvataggio documento ricevuto
            try (FileOutputStream fos = new FileOutputStream("ricevuto.txt")) {
                fos.write(packetReceived.getData(), 0, packetReceived.getLength());
            }

            System.out.println("Documento ricevuto e salvato come 'ricevuto.txt'");

        } catch (IOException e) {
            System.err.println("Errore o Timeout: " + e.getMessage());
        }
    }
}
