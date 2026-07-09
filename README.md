TP Atelier 5 – La console JShell Java, Process API, HTTP2 API

Objectifs pédagogiques

À l’issue de cet atelier, les participants seront capables de :
•	Utiliser la console JShell Java pour tester du code à la volée 
•	Utiliser la classe ProcessBuilder pour exécuter un script externe simulant un calcul d’intérêt
•	Utiliser l’API HTTP2 pour effectuer une simulation d’appel d’un service REST via HttpClient

Prérequis

•	Eclipse installé
•	Projet M2iBank créé

Contexte pédagogique

Toujours dans le cadre de M2iBank, vous travaillez sur la robustesse et l’automatisation du module de gestion des comptes. L’objectif est d’intégrer un traitement externe pour simuler le calcul d’intérêts sur les comptes d’épargne. Les classes Client, Compte et Transaction sont réutilisées depuis les ateliers précédents. On suppose que les comptes peuvent être recherchés par identifiant, mais qu’ils ne sont pas toujours présents. Vous êtes chargé d’intégrer ces nouveautés dans le projet existant.


Fichiers de données
•	📄 clients.csv — 50 clients
•	📄 accounts.csv — Plus de 200 comptes (COURANT ou EPARGNE), chaque client ayant entre 1 et 4 comptes
📄 transactions.csv — Plus de 500 transactions (DEBIT ou CREDIT), entre 1 et 5 par compte

Tâches à réaliser

Tâche 1 : Utilisation de la console JShell
Objectif : Exécuter du code Java de manière interactive, sans avoir besoin de créer un fichier .java avec la console JShell de Java
Actions :
•	Lancer l’invite de commande et exécuter la commande jshell pour démarrer la console
•	Exécuter les bouts de codes java suivant :
int x = 5; 
x + 3
String nom = "Alice";
System.out.println("Bonjour " + nom); 
int carre(int n) { return n * n; }
carre(4)
import java.time.LocalDate;
LocalDate aujourdHui = LocalDate.now();
aujourdHui.getDayOfWeek()
•	Enregistrer la session Jshell dans un fichier nommé sample_code.jsh
•	Relancer Jshell à partir du fichier sample_code.jsh

Tâche 2 : Simulation d’un calcul d’intérêt avec ProcessBuilder (CalculInteretProcess.java)
Objectif : Simuler un calcul d’intérêt via un script externe.
Actions :
•	Créer un script externe (calcul_interet.sh) qui prend un solde en paramètre et retourne un montant d’intérêt.
•	Utiliser ProcessBuilder pour exécuter ce script depuis Java.
•	Lire la sortie du processus (out et err) et afficher le résultat dans la console. Uiliser les threads pour paralléliser les lectures (OutputReaderThread.java)

Tâche 3 : Intégration du script externe dans le système M2iBank (SimulationInteret.java)
Objectif : Appliquer le calcul d’intérêt uniquement aux comptes d’épargne existants.
Actions :
•	Parcourir les comptes
•	Si présent, appeler le script de calcul d’intérêt via ProcessBuilder
•	Afficher le résultat avec le nom du client et le montant d’intérêt

Tâche 4 : Simulation d’un appel API REST avec HttpClient 
•	Utilise HttpClient pour simuler la consommation d’une API REST (ex : https://api.restcountries.com/countries/v5/codes.alpha_2/ca?pretty=1 )
•	Afficher la réponse de cette requête avec System.out
