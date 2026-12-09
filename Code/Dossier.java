import java.util.ArrayList;
import java.util.List;

public class Dossier extends Element {
    private final List<Element> elements = new ArrayList<>();

    public Dossier(String nom) {
        super(nom, "dossier");
    }

    @Override
    public void ajouter(Element element) {
        elements.add(element);
    }

    @Override
    public void supprimer(Element element) {
        elements.remove(element);
    }

    @Override
    public Element obtenir(int i) {
        return elements.get(i);
    }

    public int taille() {
        return elements.size();
    }

    @Override
    public void decrire(String indentation) {
        System.out.println(indentation + "Dossier : " + nom
                + " (" + elements.size() + " element(s))");
        for (Element element : elements) {
            element.decrire(indentation + "    ");
        }
    }
}
