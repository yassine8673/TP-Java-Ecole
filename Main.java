package ecole;

public class Main {

    public static void main(String[] args) {

        Etudiant e1 = new Etudiant("Melki", "Yassine", "yassine@gmail.com", "E001");
        e1.ajouterNote(15);
        e1.ajouterNote(17);

        Etudiant e2 = new Etudiant("Allela", "Jihed", "sami@gmail.com", "E002");
        e2.ajouterNote(12);
        e2.ajouterNote(14);

        Enseignant ens1 = new Enseignant("Karim", "Fathallah", "Karim@gmail.com", "Informatique", 20);

        Enseignant ens2 = new Enseignant("Mohamed", "Haji", "mohamed@gmail.com", "Mathematiques", 18);

        Personne[] personnes = {e1, e2, ens1, ens2};
        Cours c1 = new Cours("Java", ens1);

        c1.ajouterEtudiant(e1);
        c1.ajouterEtudiant(e2);
        c1.afficherCours();

        c1.afficherMeilleurEtudiant();

        for (int i = 0; i < personnes.length; i++) {
            personnes[i].afficherInfos();
            System.out.println("--------------------");
        }
    }
}