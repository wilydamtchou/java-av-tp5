package com.m2i.utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.m2i.model.Compte;
import com.m2i.model.TypeCompte;

public class CompteLoader {

    private final String filePath;
    private List<Compte> comptes;

    public CompteLoader(String filePath) {
        this.filePath = filePath;
        comptes = new ArrayList<Compte>();
        
        try {
			loadComptes();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.err.println("Erreur lors du chargement des comptes : " + e.getMessage());
		}
    }

    public void loadComptes() throws IOException {
        comptes = Files.lines(Paths.get(filePath))
                .skip(1) // Ignorer l'en-tête
                .map(line -> {
                	String[] parts = line.split(",");
                    String id = parts[0];
                    String clientId = parts[1];
                    TypeCompte type = TypeCompte.valueOf(parts[2]);
                    double balance = Double.parseDouble(parts[3]);
                    LocalDate dateOuverture = LocalDate.parse(parts[4]);
                    return new Compte(id, clientId, type, balance, dateOuverture);
                })
                .collect(Collectors.toList());
    }

    public void afficherComptesInactifs() {
        System.out.println("Comptes inactifs ou à découvert :");
        comptes.stream()
               .filter(c -> c.getBalance() <= 0)
               .forEach(System.out::println);
        
    }

	public List<Compte> getComptes() {
		return comptes;
	}
}

