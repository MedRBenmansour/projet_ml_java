package nettoyage;

import interfaces.StrategieNettoyage;
import model.DonneeEtudiant;

public class NettoyageScore implements StrategieNettoyage {
    @Override
    public void appliquer(DonneeEtudiant d) {
        // TODO
        // Convertir scoreBrut en Double si possible
        // Sinon définir une valeur par défaut (ex: 0.0)

        if (d.getScoreBrut() == null || d.getScoreBrut().isBlank()) {
            d.setScore(0.0);
            return;
        }

        try {
            double val = Double.parseDouble(d.getScoreBrut().trim());
            d.setScore(val);
        } catch (NumberFormatException e) {
            d.setScore(0.0);
        }

    }
}
