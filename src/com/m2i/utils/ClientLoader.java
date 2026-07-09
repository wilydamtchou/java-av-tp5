package com.m2i.utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.m2i.model.Client;

public class ClientLoader {
    private final String filePath;
    private List<Client> clients;

    public ClientLoader(String filePath) {
        this.filePath = filePath;
        clients = new ArrayList<Client>();
        
        try {
			loadClients();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.err.println("Erreur lors du chargement des clients : " + e.getMessage());
		}
    }

    public void loadClients() throws IOException {
    	clients = Files.lines(Paths.get(filePath))
                .skip(1) // Ignorer l'en-tête
                .map(line -> {
                    String[] parts = line.split(",");
                    return new Client(parts[0], parts[1]);
                })
                .collect(Collectors.toList());
    }

    public void displayClients() {
    	clients.stream()
                   .forEach(System.out::println); 
    }

	public List<Client> getClients() {
		return clients;
	}
}

