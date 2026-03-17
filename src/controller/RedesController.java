package controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class RedesController {

	private String nomeSistemaOperacional() {
		return System.getProperty("os.name");
	}

	public void configuracaoIp() {

		String nomeSistemaOperacional = nomeSistemaOperacional();

		if (nomeSistemaOperacional.toLowerCase().contains("windows")) {
			try {
				BufferedReader leitura = bufferLeitura("ipconfig");

				String ler = leitura.readLine();

				while (ler != null) {
					if (ler.contains("IPv4")) {
						System.out.println(ler.trim());
						break;
					} else if (ler.toLowerCase().contains("adaptador")) {
						System.out.println(ler);
					}
					ler = leitura.readLine();
				}

				leitura.close();
			} catch (Exception e) {
				System.out.println("Ocorreu um erro");
			}

		} else if (nomeSistemaOperacional.toLowerCase().contains("linux")) {
			try {
				BufferedReader leitura = bufferLeitura("ip addr");

				String ler = leitura.readLine();

				while (ler != null) {
					if (ler.contains("inet ") || ler.contains("link/ether")) {
						System.out.println(ler.trim());
					}
					ler = leitura.readLine();
				}

				leitura.close();
			} catch (Exception e) {
				System.out.println("Ocorreu um erro");
			}
		}
	}

	public void tempoPing() {
		String nomeSistemaOperacional = nomeSistemaOperacional();
		if (nomeSistemaOperacional.toLowerCase().contains("windows")) {
			try {

				BufferedReader leitura = bufferLeitura("ping -4 -n 10 www.google.com.br");

				String ler = leitura.readLine();
				while (ler != null) {
					if (ler.contains("dia =")) {
						System.out.println(ler.split(",")[2].trim());
					}
					ler = leitura.readLine();
				}
				leitura.close();
			} catch (Exception e) {
				System.out.println("Ocorreu um erro");
			}

		} else if (nomeSistemaOperacional.toLowerCase().contains("linux")) {
			try {

				BufferedReader leitura = bufferLeitura("ping -4 -c 10 www.google.com.br");

				String ler = leitura.readLine();
				while (ler != null) {
					if (ler.contains("avg")) {
						System.out.println(ler.split("/")[5].trim() + "ms");
					}
					ler = leitura.readLine();
				}
				leitura.close();
			} catch (Exception e) {
				System.out.println("Ocorreu um erro");
			}
		}
	}

	private BufferedReader bufferLeitura(String comando) throws IOException {
		Process processo = Runtime.getRuntime().exec(comando);
		InputStreamReader iS = new InputStreamReader(processo.getInputStream());

		BufferedReader leitura = new BufferedReader(iS);
		return leitura;
	}
}
