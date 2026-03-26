package service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import interfaces.StrategieNettoyage;
import model.DonneeEtudiant;

public class GestionnaireDonnees {
    private List<StrategieNettoyage> strategies = new ArrayList<>();

    public void setStrategies(List<StrategieNettoyage> strategies) {
        this.strategies = strategies;
    }

    public void appliquerNettoyage(List<DonneeEtudiant> donnees) {
        for (DonneeEtudiant d : donnees) {
            d.nettoyer();
            for (StrategieNettoyage s : strategies) {
                s.appliquer(d);
            }
        }
    }

    public List<DonneeEtudiant> conserverValides(List<DonneeEtudiant> donnees) {
        List<DonneeEtudiant> valides = new ArrayList<>();
        for (DonneeEtudiant d : donnees) {
            if (d.valider()) {
                valides.add(d);
            }
        }
        return valides;
    }

    public List<DonneeEtudiant> supprimerDoublons(List<DonneeEtudiant> donnees) {
        List<DonneeEtudiant> uniques = new ArrayList<>();
        Set<String> cles = new HashSet<>();

        for (DonneeEtudiant d : donnees) {
            String cle = d.cleDedoublonnage();
            if (!cles.contains(cle)) {
                cles.add(cle);
                uniques.add(d);
            }
        }
        return uniques;
    }

    public void afficherRapport(List<DonneeEtudiant> original, List<DonneeEtudiant> valides, List<DonneeEtudiant> finales) {
        int invalides = original.size() - valides.size();
        int doublonsSupprimes = valides.size() - finales.size();

        System.out.println("Nombre de lignes lues : " + original.size());
        System.out.println("Lignes invalides : " + invalides);
        System.out.println("Doublons supprimés : " + doublonsSupprimes);
        System.out.println("Lignes finales : " + finales.size());
        System.out.println();
        System.out.println("Données nettoyées :");
        for (DonneeEtudiant d : finales) {
            d.afficher();
        }
    }
}
