package practicaTCP;

import java.io.*;
import java.net.*;

public class ClienteTCPObjeto {
	public static void main(String[] args) {

		int puerto = 6000;
		String localhost = "localhost", mensaje = "¿Cual es el sentido de la vida, del universo y todo lo demas?";
		DataOutputStream dataOutputStream = null;
		DataInputStream dataInputStream = null;
		InputStream inputStream = null;

				
		try {
			Socket clienteSocket = new Socket(localhost, puerto);
			System.out.println("Procedemos ha eviar la informacion: " + mensaje);
			
			/*OutputStream outputStream = clientSocket.getOutputStream();
			dataOutputStream = new DataOutputStream(outputStream);
			dataOutputStream.writeUTF(mensaje);*/
			
			inputStream = clienteSocket.getInputStream();
			ObjectInputStream inObjeto = new ObjectInputStream(inputStream);
			ObjectInputStream(clienteSocket.getInputStream());
			
			dataOutputStream.close();
			clienteSocket.close();
		} catch (UnknownHostException e) {e.printStackTrace();
		} catch (IOException e) {e.printStackTrace();}
	}
}
