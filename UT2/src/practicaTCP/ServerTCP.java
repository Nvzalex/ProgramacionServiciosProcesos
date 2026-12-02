package practicaTCP;

import java.io.IOException;
import java.net.*;

public class ServerTCP {
	public static void main(String[] args) {
		 int  puerto = 6000;
		try {
			ServerSocket ss = new ServerSocket(puerto);
			
			Socket cliente = ss.accept();
			System.out.println("Conexion realizada " + cliente.getInetAddress()
			+ "puerto: " + cliente);
		} catch (IOException e) {
			e.printStackTrace();
		}

	}
}
