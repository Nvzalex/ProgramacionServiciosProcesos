package multiClientes;

import java.io.*;
import java.net.*;

public class Hilo extends Thread {
	private Socket cliente;
	DataInputStream dataInputStream = null;
	InputStream inputStream = null;
	DataOutputStream dataOutputStream = null;
	OutputStream outputStream = null;

	public Hilo (Socket cliente) {
		this.cliente = cliente;
		}
		
	public void run() {
		
	
		String mensaje = "Indica que quieres: Añadir fecha, hora o salir";
		try {
			outputStream = cliente.getOutputStream();
			dataOutputStream = new DataOutputStream(outputStream);
			dataOutputStream.writeUTF(mensaje);
			
			inputStream = cliente.getInputStream();
			dataInputStream = new DataInputStream(inputStream);
			System.out.println("Mensaje servidor: " + dataInputStream.readUTF());

		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
