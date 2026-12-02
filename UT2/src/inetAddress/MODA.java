package inetAddress;

import java.io.*;
import java.net.*;

public class MODA {
	public static void main(String[] args) {
		String linea = "";
		URI url = null;

		try {
			url = new URI("https://www.lamaravillosaorquestadelalcohol.com/");
			InputStream flujoInformacion = url.toURL().openStream();
			InputStreamReader st = new InputStreamReader(flujoInformacion);

			BufferedReader buffer = new BufferedReader(st);
			linea = buffer.readLine();
			while (linea != null) {
				System.out.println(linea);
				linea = buffer.readLine();
			}
			buffer.close();
			st.close();
		} catch (URISyntaxException e) {
			e.printStackTrace();
		} catch (MalformedURLException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
