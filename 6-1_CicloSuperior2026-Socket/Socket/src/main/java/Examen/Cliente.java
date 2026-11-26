package Examen;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.Socket;

public class Cliente {

	public static void main(String[] args) {
		
		try {
			int puerto = 5000;
			String ip = "130.10.2.254";
			System.out.println("Conectando al servidor.");
			
			Socket socket = new Socket(ip, puerto);
			
			BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
			PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
			
			BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
			
			Thread escucharServidor = new Thread(new Runnable() {
				@Override
				public void run() {
					try {
						boolean die = true;
						String linea = "";
						while ((linea = entrada.readLine()) != null) {
							System.out.println(linea);
							if (linea.startsWith("/logout"))
								break;
						}
						while (die) {
							while ((linea = entrada.readLine()) != null) {

								System.out.println(Cifrado.decriptar("ClaveSecreta2026", linea));
							}
							die = false;
						}
					} catch (Exception e) {
						System.out.println("Hubo un error" + e);
					}
					
				}
			});
			
			Thread escrituraServidor = new Thread(new Runnable() {
				@Override
				public void run() {
					try {
						boolean die = true;
						String linea = "";
						while (die) {
							
							
								
							while ((linea = br.readLine()) != null) {
								
								salida.println(Cifrado.encriptar("ClaveSecreta2026", linea));
								
								if ((Cifrado.decriptar("ClaveSecreta2026", (entrada.readLine()))) == "/PING_CHECK") {
									System.out.println( Cifrado.decriptar("ClaveSecreta2026", (entrada.readLine()) ) ) ;
									salida.println(Cifrado.encriptar("ClaveSecreta2026","/PONG_ALIVE"));
									continue;
									}
							}
							
							die = false;
							
							
						}
					} catch (Exception e) {
						System.out.println("Hubo un error." + e);
					}
				}
			});
			
			
			
			escucharServidor.start();
			escrituraServidor.start();
			
		} catch (Exception e) {
			System.out.println("Hubo un error." + e);
		}

	}

}
