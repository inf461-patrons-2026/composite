public class Client {
    public static void main(String[] args) {
        System.out.println("=== Exemple modifie : Composite (ajout de FichierDOCX) ===");

        Dossier racine = new Dossier("racine");
        Dossier cours = new Dossier("cours");
        Dossier tp = new Dossier("tp");

        FichierTXT notes = new FichierTXT("notes.txt");
        FichierPDF support = new FichierPDF("support.pdf");
        FichierPDF enonce = new FichierPDF("enonce.pdf");
        FichierTXT reponses = new FichierTXT("reponses.txt");
        FichierDOCX memoire = new FichierDOCX("memoire.docx");

        cours.ajouter(notes);
        cours.ajouter(support);
        tp.ajouter(enonce);
        tp.ajouter(reponses);
        tp.ajouter(memoire);
        racine.ajouter(cours);
        racine.ajouter(tp);

        racine.decrire();

        System.out.println("\n-- obtenir(2) sur tp --");
        System.out.println("Element d'indice 2 : " + tp.obtenir(2).getNom());

        System.out.println("\n-- ajout interdit sur une feuille --");
        try {
            notes.ajouter(new FichierTXT("interdit.txt"));
        } catch (UnsupportedOperationException e) {
            System.out.println("Refus : " + e.getMessage());
        }
    }
}
