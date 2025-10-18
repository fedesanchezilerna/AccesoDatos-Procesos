package com.ilerna.procesos.ejercicios.Ejercicio02_LocalSocket;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class ChatServer {
    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(1234);
        System.out.println("Servidor esperando conexión...");

        Socket socket = serverSocket.accept(); // Solo acepta una conexión
        System.out.println("Cliente conectado.");

        BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        String message;

        while ((message = reader.readLine()) != null) { // Bloquea esperando datos del cliente. ¿Cuando termina?
            System.out.println("Cliente dice: " + message);
        }
        socket.close();
        serverSocket.close();
    }
}