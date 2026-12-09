package practicaTCP;

import java.io.*;
import java.net.*;

public class ServerTCPObjeto {
	public static void main(String[] args) {
		int  puerto = 6000;
		OutputStream outputStream = null;
		InputStream inputStream = null;
		String mensaje = "";
		Persona persona = "null";
		
		try {
			ServerSocket serverSocket = new ServerSocket(puerto);
			Socket cliente = serverSocket.accept();
			System.out.println("Conexion realizada " + cliente.getInetAddress()+ "puerto: " + cliente);
			
			/*inputStream = cliente.getInputStream();
			dataInputStream = new DataInputStream(inputStream);
			mensaje = dataInputStream.readUTF();
			System.out.println("Mensaje cliente: " + mensaje);*/
			
			outputStream = cliente.getOutputStream();
			
			ObjectOutputStream outObjeto = new ObjectOutputStream(outputStream); 
			
			
			
			ObjectOutputStream(serverSocket.getOutputStream());
			

			inputStream.close();
			cliente.close();
			serverSocket.close();
			} catch (IOException e) {e.printStackTrace();}

	}
}