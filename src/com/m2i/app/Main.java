package com.m2i.app;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.List;

import com.m2i.core.CalculInteretProcess;
import com.m2i.core.SimulationInteret;
import com.m2i.model.Client;
import com.m2i.model.Compte;
import com.m2i.utils.ClientLoader;
import com.m2i.utils.CompteLoader;

public class Main {
	public static String CLIENTS_FILE = "clients.csv";
	public static String ACCOUNTS_FILE = "accounts.csv";
	public static String TRANSACTIONS_FILE = "transactions.csv";
	public static String SCRIPT_PATH_LINUX = "calcul_interet.sh";
	public static String SCRIPT_PATH_WINDOWS = "calcul_interet.bat";

	public static void main(String[] args) {
		
		try {
			// Chargement des données
			List<Client> clients = (new ClientLoader(CLIENTS_FILE)).getClients();
			List<Compte> comptes = (new CompteLoader(ACCOUNTS_FILE)).getComptes();

			// Tâche 2 : Simulation d’un calcul d’intérêt avec ProcessBuilder
			System.out.println("\nTâche 2 : Simulation d’un calcul d’intérêt avec ProcessBuilder");
			CalculInteretProcess.executerCalculInteret(SCRIPT_PATH_WINDOWS, 1000.0);

			// Tâche 3 : Intégration du script externe dans le système M2iBank
			System.out.println("\nTâche 3 : Intégration du script externe  dans le système M2iBank");
			//SimulationInteret.simulateInterest(comptes, clients);

			// Tâche 4 : Simulation d’un appel API REST avec HttpClient
			System.out.println("\nTâche 4 : Simulation d’un appel API REST avec HttpClient");
			HttpClient client = HttpClient.newHttpClient();
			HttpRequest request = HttpRequest.newBuilder().uri(URI.create("https://api.restcountries.com/countries/v5/codes.alpha_2/ca?pretty=1")).build();
			HttpResponse<?> response = client.send(request, BodyHandlers.ofString());
			System.out.println("response : " + response.body());
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
