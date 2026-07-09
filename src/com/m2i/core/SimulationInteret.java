package com.m2i.core;

import java.util.List;
import java.util.Optional;

import com.m2i.model.Client;
import com.m2i.model.Compte;
import com.m2i.model.TypeCompte;

public class SimulationInteret {
	public static void simulateInterest(List<Compte> comptes, List<Client> clients) {
		for (Compte compte : comptes) {
			if (compte.getType() == TypeCompte.EPARGNE) {
				double interet = CalculInteretProcess.calculInteret(compte.getBalance());
				String clientName = clients.stream().filter(cl -> cl.getId().equals(compte.getClientId()))
						.map(Client::getName).findFirst().orElse("Inconnu");
				System.out.println("Client: " + clientName + ", Montant d'intérêt: " + interet);
			}
		}
	}
}
