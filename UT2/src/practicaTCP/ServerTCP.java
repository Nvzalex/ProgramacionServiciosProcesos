package practicaTCP;

import java.io.*;
import java.net.*;

public class ServerTCP {
	public static void main(String[] args) {
		int puerto = 9000;
		try {
			ServerSocket serverSocket = new ServerSocket(puerto);
			Socket cliente = serverSocket.accept();

			BufferedReader entrada = new BufferedReader(
					new InputStreamReader(cliente.getInputStream()));
			PrintWriter salida = new PrintWriter(cliente.getOutputStream(), true);

			System.out.println(entrada.readLine());
			salida.println("Hasta pronto");

			cliente.close();
			serverSocket.close();
		} catch (IOException e) {e.printStackTrace();}
	}
}