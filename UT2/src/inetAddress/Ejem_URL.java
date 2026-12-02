package inetAddress;

import java.net.*;

public class Ejem_URL {
	public static void main(String[] args) {
		String[] nombre = { "simple para una URL:", "para protocolo + URL + directorio", "para protocolo + URL + directorio" };
		String[] ia = { "https://developer.android.com/reference/android/database/sqlite/SQLiteDatabase",
				"http://cifpjuandecolonia.centros.educa.jcyl.es/sitio/index.cgi?wid_secction=37", "http://docs.oracle.com:80/javase/7" };
		URL url = null;
		
		for (int i = 0; i < ia.length; i++) {
			try {
				url = new URL(ia[i]);
				String protocol = url.getProtocol();
				int defaultport = url.getDefaultPort();
				String file = url.getFile();
				String userinfo = url.getUserInfo();
				String path = url.getPath();
				String authority = url.getAuthority();
				String query = url.getQuery();
				
				System.out.println("Constructor " + nombre[i]);
				System.out.println("	URL completa: " + ia[i]);
				System.out.println("	getProtocol(): " + protocol);
				System.out.println("	getDefaultPort(): " + defaultport);
				System.out.println("	getFile(): " + file);
				System.out.println("	getUserInfo(): " + userinfo);
				System.out.println("	getPath(): " + path);
				System.out.println("	getAuthority(): " + authority);
				System.out.println("	getQuery(): " + query);

				System.out.println("===================================================================================");
			} catch (Exception e) {e.printStackTrace();}
		}
	}
}
