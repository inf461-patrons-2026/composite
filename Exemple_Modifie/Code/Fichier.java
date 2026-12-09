public abstract class Fichier extends Element {
    protected Fichier(String nom, String type) {
        super(nom, type);
    }

    @Override
    public void decrire(String indentation) {
        System.out.println(indentation + "Fichier " + type.toUpperCase() + " : " + nom);
    }
}
