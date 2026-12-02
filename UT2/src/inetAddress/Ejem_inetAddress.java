package inetAddress;

import java.net.InetAddress;

public class Ejem_inetAddress {
	public static void main(String[] args) {
		String[] nombre = { "LOCALHOST:", "PARA UNA URL:" };
		String[] ia = { "ED09012096X046", "www.google.es" };
		System.out.println("===================================================================================");

		for (int i = 0; i < ia.length; i++) {
			try {
				String hostname = InetAddress.getByName(ia[i]).getHostName();
				String hostaddress = InetAddress.getByName(ia[i]).getHostAddress();
				String hostcanonname = InetAddress.getByName(ia[i]).getCanonicalHostName();
				InetAddress[] todas = InetAddress.getAllByName(ia[i]);
				
				System.out.println("SALIDA " + nombre[i]);
				System.out.println("	Metodo getByName: " + ia[i]);
				System.out.println("	Metodo getLocalHost: " + InetAddress.getLocalHost());
				System.out.println("	Metodo getHostName: " + hostname);
				System.out.println("	Metodo getHostAddress: " + hostaddress);
				System.out.println("	Metodo getCanonicalHostName: " + hostcanonname);
				System.out.println("	DIRECCIONES IP PARA:" + ia[i]);
				for (InetAddress a : todas) {System.out.println("		"+a);}
				System.out.println("===================================================================================");
			} catch (Exception e) {e.printStackTrace();}
		}
	}
}
