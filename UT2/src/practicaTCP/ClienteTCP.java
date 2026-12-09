package practicaTCP;

import java.io.IOException;
import java.net.*;

public class ClienteTCP extends ServerTCP {
	public static void main(String[] args) {

		int puerto = 6000;
		String lh = "localhost";
				
		try {
			Socket sc = new Socket(lh, puerto);
		} catch (UnknownHostException e) {e.printStackTrace();
		} catch (IOException e) {e.printStackTrace();}
	}
}
