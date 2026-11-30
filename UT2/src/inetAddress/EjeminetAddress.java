package inetAddress;

import java.net.InetAddress;

public class EjeminetAddress {
	public static void main(String[] args) {
		String[] nombre = { "LOCALHOST:", "PARA UNA URL:" };
		String[] ia = { "ED09012096X046", "www.google.es" };

		for (int i = 0; i < ia.length; i++) {
			try {
				System.out.println("===================================================================================");
				System.out.println("SALIDA " + nombre[i]);
				System.out.println("	Metodo getByName: " + ia[i]);
				System.out.println("	Metodo getLocalHost: " + InetAddress.getLocalHost());
				String hostname = InetAddress.getByName(ia[i]).getHostName();
				String hostaddress = InetAddress.getByName(ia[i]).getHostAddress();
				String hostcanonname = InetAddress.getByName(ia[i]).getCanonicalHostName();

				System.out.println("	Metodo getHostName: " + hostname);
				System.out.println("	Metodo getHostAddress: " + hostaddress);
				System.out.println("	Metodo getCanonicalHostName: " + hostcanonname);

				System.out.println("	DIRECCIONES IP PARA:" + ia[i]);
				InetAddress[] todas = InetAddress.getAllByName(ia[i]);
				for (InetAddress a : todas) {
					System.out.println("		"+a);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		System.out.println("===================================================================================");

	}
}
