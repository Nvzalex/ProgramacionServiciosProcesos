package practicaTCP;

import java.io.*;
import java.net.*;

public class ClienteTCPObjeto {
	public static void main(String[] args) {

		int puerto = 6000;
		String localhost = "localhost", mensaje = "¿Cual es el sentido de la vida, del universo y todo lo demas?";
		InputStream inputStream = null;
		Persona persona1 = null;
				
		try {
			Socket clienteSocket = new Socket(localhost, puerto);
			System.out.println("Procedemos ha eviar la informacion: " + mensaje);

			inputStream = clienteSocket.getInputStream();
			ObjectInputStream inObjeto = new ObjectInputStream(inputStream);

			persona1 = (Persona) inObjeto.readObject();
			
			System.out.println("Persona 1 Nombre: " + persona1.getNombre() + ", Edad: " + persona1.getEdad());
			
			inObjeto.close();
			clienteSocket.close();
		} catch (UnknownHostException e) {e.printStackTrace();
		} catch (ClassNotFoundException e) {e.printStackTrace();
		} catch (IOException e) {e.printStackTrace();}
	}
}
