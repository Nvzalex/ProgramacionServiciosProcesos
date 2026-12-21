package multiClientes;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ClienteTCP2 {
	public static void main(String[] args) {

		int puerto = 6000;
		String localhost = "localhost", mensaje = "";
		DataOutputStream dataOutputStream = null;
		DataInputStream dataInputStream = null;
		InputStream inputStream = null;

				
		try {
			Socket clientSocket = new Socket(localhost, puerto);
			
			OutputStream outputStream = clientSocket.getOutputStream();
			dataOutputStream = new DataOutputStream(outputStream);
			
			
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
