package multiClientes;

import java.io.*;
import java.net.*;

public class ServerTCP2 {
	public static void main(String[] args) {
		int puerto = 6000;
		String mensaje = "";

		try {
			ServerSocket serverSocket = new ServerSocket(puerto);
			while (true) {
				Socket cliente = serverSocket.accept();
				System.out.println("Conexion realizada " + cliente.getInetAddress() + "puerto: " + cliente.getPort());
				new Hilo(cliente);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
