public class Client {
    public static void main(String[] args) {
        System.out.println("=== Exemple du cours : Composite (gestion de fichiers) ===");

        Dossier racine = new Dossier("racine");
        Dossier cours = new Dossier("cours");
        Dossier tp = new Dossier("tp");

        FichierTXT notes = new FichierTXT("notes.txt");
        FichierPDF support = new FichierPDF("support.pdf");
        FichierPDF enonce = new FichierPDF("enonce.pdf");
        FichierTXT reponses = new FichierTXT("reponses.txt");

        cours.ajouter(notes);
        cours.ajouter(support);
        tp.ajouter(enonce);
        tp.ajouter(reponses);
        racine.ajouter(cours);
        racine.ajouter(tp);

        racine.decrire();

        System.out.println("\n-- obtenir(1) sur racine --");
        System.out.println("Element d'indice 1 : " + racine.obtenir(1).getNom());

        System.out.println("\n-- supprimer(enonce) dans tp --");
        tp.supprimer(enonce);
        racine.decrire();
    }
}
