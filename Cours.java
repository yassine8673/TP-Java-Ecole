package ecole;

import java.util.ArrayList;

public class Cours {

    private String intitule;
    private Enseignant enseignant;
    private ArrayList<Etudiant> etudiants;

    public Cours(String intitule, Enseignant enseignant) {
        this.intitule = intitule;
        this.enseignant = enseignant;
        this.etudiants = new ArrayList<Etudiant>();
    }

    public void ajouterEtudiant(Etudiant etudiant) {
        etudiants.add(etudiant);
    }
    public void afficherCours() {
        System.out.println("Cours : " + intitule);
        System.out.println("Enseignant : "
                + enseignant.getNom() + " "
                + enseignant.getPrenom());
    }

    public void afficherMeilleurEtudiant() {

        if (etudiants.isEmpty()) {
            System.out.println("Aucun etudiant inscrit.");
            return;
        }

        Etudiant meilleur = etudiants.get(0);

        for (int i = 1; i < etudiants.size(); i++) {

            if (etudiants.get(i).calculerMoyenne()
                    > meilleur.calculerMoyenne()) {

                meilleur = etudiants.get(i);
            }
        }

        System.out.println("Meilleur etudiant : "
                + meilleur.getNom() + " " + meilleur.getPrenom());

        System.out.println("Moyenne : "
                + meilleur.calculerMoyenne());
    }
}