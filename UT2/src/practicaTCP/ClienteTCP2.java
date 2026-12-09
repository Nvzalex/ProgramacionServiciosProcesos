package practicaTCP;

import java.io.*;
import java.net.*;

public class ClienteTCP2 {
	public static void main(String[] args) {

		int puerto = 6000;
		String localhost = "localhost", mensaje = "¿Cual es el sentido de la vida, del universo y todo lo demas?";
		DataOutputStream dataOutputStream = null;
		DataInputStream dataInputStream = null;
		InputStream inputStream = null;

				
		try {
			Socket clientSocket = new Socket(localhost, puerto);
			System.out.println("Procedemos ha enviar la informacion: " + mensaje);
			
			OutputStream outputStream = clientSocket.getOutputStream();
			dataOutputStream = new DataOutputStream(outputStream);
			dataOutputStream.writeUTF(mensaje);
			
			inputStream = clientSocket.getInputStream();
			dataInputStream = new DataInputStream(inputStream);
			System.out.println("Mensaje servidor: " + dataInputStream.readUTF());

			dataInputStream.close();
			dataOutputStream.close();
			clientSocket.close();
		} catch (UnknownHostException e) {e.printStackTrace();
		} catch (IOException e) {e.printStackTrace();}
	}
}
