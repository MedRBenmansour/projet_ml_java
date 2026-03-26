package nettoyage;

import interfaces.StrategieNettoyage;
import model.DonneeEtudiant;

public class NettoyageValeursManquantes implements StrategieNettoyage {
    @Override
    public void appliquer(DonneeEtudiant d) {
        // TODO
        // Exemples :
        // - si age est null -> mettre 0
        // - si ville est vide -> mettre "Inconnue"
        // - si nom est vide -> mettre "SansNom"

        if (d.getAge() == null) {
            d.setAge(0);
        }

        if (d.getVille() == null || d.getVille().trim().isEmpty()) {
            d.setVille("Inconnue");
        }

        if (d.getNom() == null || d.getNom().trim().isEmpty()) {
            d.setNom("SansNom");
        }

    }
}
