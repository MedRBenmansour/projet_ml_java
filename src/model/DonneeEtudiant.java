package model;

import interfaces.Nettoyable;

import static java.lang.Double.isNaN;

public class DonneeEtudiant extends Donnee implements Nettoyable {
    private Integer age;
    private String ville;
    private String scoreBrut;
    private Double score;

    public DonneeEtudiant(int id, String nom, Integer age, String ville, String scoreBrut) {
        super(id, nom);
        this.age = age;
        this.ville = ville;
        this.scoreBrut = scoreBrut;
    }

    @Override
    public boolean valider() {
        // TODO
        // Retourner false si :
        // - age est négatif ou null
        if (age == null || age < 0) {
            return false;
        }
        // - score n'est pas numérique
        if (score == null || Double.isNaN(score)) {
            return false;
        }
        // - nom est vide
        if (nom == null || nom.trim().isEmpty()) {
            return false;
        }
        return true;
    }

    @Override
    public void nettoyer() {
        // TODO
        // Nettoyer les espaces, uniformiser le nom et la ville, etc.

        if (nom != null) {
            nom = nom.trim().toLowerCase();
        }

        if (ville != null) {
            ville = ville.trim().toLowerCase();
            if (ville.isEmpty()) {
                ville = null;
            }
        }

        try {
            score = Double.parseDouble(scoreBrut.trim());
        } catch (Exception e) {
            score = null;
        }


    }

    @Override
    public void afficher() {
        System.out.println(id + " | " + nom + " | " + age + " | " + ville + " | " + score);
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public String getScoreBrut() {
        return scoreBrut;
    }

    public void setScoreBrut(String scoreBrut) {
        this.scoreBrut = scoreBrut;
    }

    public Double getScore() {
        return score;
    }

    public void setScore(Double score) {
        this.score = score;
    }

    public String cleDedoublonnage() {
        return (nom == null ? "" : nom.toLowerCase().trim()) + "|" +
               (age == null ? "" : age) + "|" +
               (ville == null ? "" : ville.toLowerCase().trim()) + "|" +
               (score == null ? "" : score);
    }
}
