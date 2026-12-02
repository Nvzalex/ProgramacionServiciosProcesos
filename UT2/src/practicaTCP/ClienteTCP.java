package practicaTCP;

import java.io.IOException;
import java.net.*;

public class ClienteTCP extends ServerTCP {
	public static void main(String[] args) {

		int puerto = 6000;
		String lh = "localhost";
				
		try {
			Socket s = new Socket(lh, puerto);
		} catch (UnknownHostException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
