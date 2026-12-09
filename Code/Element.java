public abstract class Element {
    protected String nom;
    protected String type;

    public Element(String nom, String type) {
        this.nom = nom;
        this.type = type;
    }

    public String getNom() {
        return nom;
    }

    public String getType() {
        return type;
    }

    public abstract void decrire(String indentation);

    public void decrire() {
        decrire("");
    }

    public void ajouter(Element element) {
        throw new UnsupportedOperationException("Un fichier ne peut pas contenir d'elements");
    }

    public void supprimer(Element element) {
        throw new UnsupportedOperationException("Un fichier ne peut pas contenir d'elements");
    }

    public Element obtenir(int i) {
        throw new UnsupportedOperationException("Un fichier ne contient pas d'elements");
    }
}
