package com.m2i.core;

import com.m2i.app.Main;

public class CalculInteretProcess {

	public static double executerCalculInteret(String scriptPath, double solde) {
		StringBuilder resultat = new StringBuilder();
		StringBuilder erreurs = new StringBuilder();
		Double interets = 0.0;

		try {
			boolean isWindows = System.getProperty("os.name").toLowerCase().contains("win");
			ProcessBuilder pb;

			if (isWindows) {
				pb = new ProcessBuilder("cmd.exe", "/c", scriptPath, String.valueOf((int)(solde * 100)));
			} else {
				pb = new ProcessBuilder("sh", scriptPath, String.valueOf((int)(solde * 100)));
			}

			Process process = pb.start();

			Thread outputThread = new OutputReaderThread(process.getInputStream(), resultat);
			Thread errorThread = new OutputReaderThread(process.getErrorStream(), erreurs);

			outputThread.start();
			errorThread.start();

			outputThread.join();
			errorThread.join();

			int exitCode = process.waitFor();

			String temp = resultat.toString();
			if (temp.contains("L'intérêt est :")) {
				interets = Double.parseDouble(temp.substring(temp.indexOf(":") + 2, temp.length()).trim());
				interets /= 100D;
				resultat.replace(temp.indexOf(":") + 2, (temp.indexOf(":") + interets.toString().length() + 1), interets.toString());
			}
			resultat.append("Code de sortie du processus : ").append(exitCode).append("\n");

			if (erreurs.length() > 0) {
				resultat.append("Erreurs :\n").append(erreurs);
			}

			suivreProcessus(process);

		} catch (Exception e) {
			resultat.append("Exception lors de l'exécution du script : ").append(e.getMessage());
		}

		System.out.println(resultat.toString().trim());
		return interets;
	}

	public static void suivreProcessus(Process process) {
		ProcessHandle handle = process.toHandle();
		System.out.println("PID : " + handle.pid());
		handle.info().user().ifPresent(user -> System.out.println("Utilisateur : " + user));
		handle.info().startInstant().ifPresent(start -> System.out.println("Démarré à : " + start));
		handle.info().totalCpuDuration().ifPresent(duration -> System.out.println("Durée CPU : " + duration));
	}

	public static double calculInteret(Double balance) {
		System.out.println("\n---------------");
		return executerCalculInteret(Main.SCRIPT_PATH_WINDOWS, balance);
		//return balance * 0.02;
	}
}
