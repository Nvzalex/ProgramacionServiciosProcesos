package multiClientes;

import java.io.*;
import java.net.*;

public class ServerTCP2 {
	public static void main(String[] args) {
		int  puerto = 6000;
		DataInputStream dataInputStream = null;
		InputStream inputStream = null;
		String mensaje = "Indica que quieres: Añadir fecha, hora o salir";
		
		
			try {
				ServerSocket serverSocket = new ServerSocket(puerto);
				while (true) {
					Socket cliente = serverSocket.accept();
					System.out.println("Conexion realizada " + cliente.getInetAddress()+ "puerto: " + cliente.getPort());
				}
				
				/*inputStream = cliente.getInputStream();
				dataInputStream = new DataInputStream(inputStream);
				System.out.println("Mensaje cliente: " + mensaje);
				
				OutputStream outputStream = cliente.getOutputStream();
				DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
				dataOutputStream.writeUTF("42");
				
				dataOutputStream.close();
				dataInputStream.close();
				inputStream.close();
				cliente.close();
				serverSocket.close();*/
			} catch (IOException e) {e.printStackTrace();}
		
		
	}
}
