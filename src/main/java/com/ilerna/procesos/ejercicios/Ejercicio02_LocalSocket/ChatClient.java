package com.ilerna.procesos.ejercicios.Ejercicio02_LocalSocket;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.net.Socket;

public class ChatClient {
    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost", 1234);
        System.out.println("Conectado al servidor.");

        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
        
        // Enviar automáticamente 10 mensajes cada 5 segundos
        for (int i = 1; i <= 10; i++) {
            String mensaje = "Mensaje automático #" + i;
            System.out.println("Enviando: " + mensaje);
            
            writer.write(mensaje);
            writer.newLine();
            writer.flush();
            
            // Esperar 5 segundos antes del siguiente mensaje (excepto después del último)
            if (i < 10) {
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    System.out.println("Interrupción en el envío de mensajes.");
                    break;
                }
            }
        }
        
        System.out.println("Enviados todos los mensajes. Cerrando conexión.");
        socket.close();
    }
}