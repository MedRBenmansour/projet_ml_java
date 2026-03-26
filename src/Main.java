import java.util.ArrayList;
import java.util.List;

import model.DonneeEtudiant;
import interfaces.StrategieNettoyage;
import nettoyage.NettoyageEspaces;
import nettoyage.NettoyageValeursManquantes;
import nettoyage.NettoyageScore;
import service.GestionnaireDonnees;
import service.LecteurCSV;
import exceptions.FichierDonneesException;

public class Main {
    public static void main(String[] args) {
        String chemin = "data/donnees.csv";

        try {
            LecteurCSV lecteur = new LecteurCSV();
            List<DonneeEtudiant> donnees = lecteur.lire(chemin);

            List<StrategieNettoyage> strategies = new ArrayList<>();
            strategies.add(new NettoyageEspaces());
            strategies.add(new NettoyageValeursManquantes());
            strategies.add(new NettoyageScore());

            GestionnaireDonnees gestionnaire = new GestionnaireDonnees();
            gestionnaire.setStrategies(strategies);

            // TODO
            // 1. Valider les données
            // 2. Appliquer les stratégies de nettoyage
            // 3. Supprimer les doublons
            // 4. Afficher le rapport final
            gestionnaire.appliquerNettoyage(donnees);
            List<DonneeEtudiant> valides = gestionnaire.conserverValides(donnees);
            List<DonneeEtudiant> finales = gestionnaire.supprimerDoublons(valides);
            gestionnaire.afficherRapport(donnees, valides, finales);

            //System.out.println("Nombre de lignes lues : " + donnees.size());
            //System.out.println("TODO : compléter le traitement dans Main / GestionnaireDonnees");
        } catch (FichierDonneesException e) {
            System.out.println("Erreur fichier : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erreur générale : " + e.getMessage());
        } finally {
            System.out.println("Fin du programme.");
        }
    }
}
