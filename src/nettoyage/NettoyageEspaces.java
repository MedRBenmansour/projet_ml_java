package nettoyage;

import interfaces.StrategieNettoyage;
import model.DonneeEtudiant;

public class NettoyageEspaces implements StrategieNettoyage {
    @Override
    public void appliquer(DonneeEtudiant d) {
        if (d.getNom() != null) {
            d.setNom(d.getNom().trim());
        }
        if (d.getVille() != null) {
            d.setVille(d.getVille().trim());
        }
        if (d.getScoreBrut() != null) {
            d.setScoreBrut(d.getScoreBrut().trim());
        }
    }
}
