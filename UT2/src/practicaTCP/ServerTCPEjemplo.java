package practicaTCP;

import java.io.IOException;
import java.net.*;

public class ServerTCPEjemplo {
	public static void main(String[] args) {
		int  puerto = 9000;
		try {
			ServerSocket serverSocket = new ServerSocket(puerto);
			
			Socket cliente = serverSocket.accept();
			System.out.println("Conexion realizada " + cliente.getInetAddress()
			+ "puerto: " + cliente);
		} catch (IOException e) {e.printStackTrace();}

	}
}
