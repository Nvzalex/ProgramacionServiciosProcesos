package practicaTCP;

import java.io.IOException;
import java.net.*;

public class ClienteTCPEjempo extends ServerTCPEjemplo {
	public static void main(String[] args) {

		int puerto = 6000;
		String localhost = "localhost";
				
		try {
			Socket clientSocket = new Socket(localhost, puerto);
		} catch (UnknownHostException e) {e.printStackTrace();
		} catch (IOException e) {e.printStackTrace();}
	}
}
