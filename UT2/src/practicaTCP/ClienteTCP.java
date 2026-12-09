package practicaTCP;

import java.io.*;
import java.net.*;

public class ClienteTCP {
	public static void main(String[] args) {
		int puerto = 9000;
		String localhost = "localhost";

		try {
			Socket serverSocket = new Socket(localhost, puerto);
		} catch (UnknownHostException e) {e.printStackTrace();
		} catch (IOException e) {e.printStackTrace();}
	}
}