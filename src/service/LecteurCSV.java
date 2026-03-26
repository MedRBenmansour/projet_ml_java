package service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import model.DonneeEtudiant;
import exceptions.FichierDonneesException;

public class LecteurCSV {

    public List<DonneeEtudiant> lire(String chemin) throws FichierDonneesException {
        List<DonneeEtudiant> resultat = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(chemin))) {
            String ligne;
            boolean premiereLigne = true;

            while ((ligne = br.readLine()) != null) {
                if (premiereLigne) {
                    premiereLigne = false;
                    continue;
                }

                String[] parties = ligne.split(",", -1);

                // TODO
                // Vérifier le nombre de colonnes
                // Transformer les colonnes en DonneeEtudiant
                // Ajouter l'objet à la liste

                if (parties.length != 5) {
                    continue;
                }

                int id;
                try {
                    id = Integer.parseInt(parties[0].trim());
                } catch (NumberFormatException e) {
                    continue; // ligne invalide
                }

                String nom = parties[1];
                Integer age = parseAge(parties[2]);
                String ville = parties[3];
                String scoreBrut = parties[4];

                DonneeEtudiant d = new DonneeEtudiant(
                        id,
                        nom,
                        age,
                        ville,
                        scoreBrut
                );

                resultat.add(d);

            }
        } catch (IOException e) {
            throw new FichierDonneesException("Impossible de lire le fichier : " + chemin);
        }

        return resultat;
    }

    public Integer parseAge(String valeur) {
        try {
            if (valeur == null || valeur.trim().isEmpty()) {
                return null;
            }
            return Integer.parseInt(valeur.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
