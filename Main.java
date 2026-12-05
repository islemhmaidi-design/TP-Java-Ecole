package ecole;

public class Main {
    public static void main(String[] args) {
        Etudiant e1 = new Etudiant("Ben Ali", "Ahmed", "ahmed@mail.com", "E001");
        e1.ajouterNote(14);
        e1.ajouterNote(16);

        Etudiant e2 = new Etudiant("Trabelsi", "Sara", "sara@mail.com", "E002");
        e2.ajouterNote(12);
        e2.ajouterNote(18);

        Enseignant p1 = new Enseignant("Fathallah", "Karim", "karim@mail.com", "Java", 40);
        Enseignant p2 = new Enseignant("Gharbi", "Mouna", "mouna@mail.com", "Bases de données", 35);

        Personne[] personnes = { e1, e2, p1, p2 };

        for (Personne p : personnes) {
            p.afficherInfos();
            System.out.println("----------------------");
        }
    }
}
