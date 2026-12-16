package practicaTCP;

import java.io.*;
import java.net.*;

public class ServerTCPObjeto {
	public static void main(String[] args) {
		int  puerto = 6000;
		OutputStream outputStream = null;
		InputStream inputStream = null;
		String mensaje = "";
		Persona persona = null;
		
		try {
			ServerSocket serverSocket = new ServerSocket(puerto);
			Socket cliente = serverSocket.accept();
			System.out.println("Conexion realizada " + cliente.getInetAddress()+ "puerto: " + cliente);
			
			outputStream = cliente.getOutputStream();
			ObjectOutputStream outObjeto = new ObjectOutputStream(outputStream); 
			
			persona = new Persona ("Alex",67);
			outObjeto.writeObject(persona);
			
			inputStream.close();
			cliente.close();
			serverSocket.close();
		} catch (IOException e) {e.printStackTrace();}
	}
}