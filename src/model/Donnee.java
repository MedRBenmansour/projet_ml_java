package model;

public abstract class Donnee {
    protected int id;
    protected String nom;

    public Donnee(int id, String nom) {
        this.id = id;
        this.nom = nom;
    }

    public abstract boolean valider();

    public void afficher() {
        System.out.println("ID : " + id + " | Nom : " + nom);
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }
}
