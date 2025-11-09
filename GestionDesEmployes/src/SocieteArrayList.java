
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SocieteArrayList implements IGestion<Employe>, IRechercheAvancee<Employe> {
    private final List<Employe> employes = new ArrayList<>();

    @Override public void ajouterEmploye(Employe e) {
        if (e != null) employes.add(e);
    }

    @Override public boolean rechercherEmploye(String nom) {
        if (nom == null) return false;
        for (Employe e : employes) {
            if (nom.equalsIgnoreCase(e.getNom())) return true;
        }
        return false;
    }

    @Override public boolean rechercherEmploye(Employe t) {
        return employes.contains(t);
    }

    @Override public void supprimerEmploye(Employe t) {
        employes.remove(t);
    }

    @Override public void displayEmploye() {
        for (Employe e : employes) System.out.println(e);
    }

    @Override public void trierEmployeParId() {
        Collections.sort(employes); // Employe implements Comparable (id)
    }

    @Override public void trierEmployeParNomDépartementEtGrade() {
        Comparator<Employe> cmp =
                Comparator.comparing(Employe::getNomDepartement, String.CASE_INSENSITIVE_ORDER)
                        .thenComparingInt(Employe::getGrade)
                        .thenComparing(Employe::getNom, String.CASE_INSENSITIVE_ORDER);
        employes.sort(cmp);
    }

    @Override public List<Employe> rechercherParDepartement(String nomDepartement) {
        List<Employe> res = new ArrayList<>();
        if (nomDepartement == null) return res;
        for (Employe e : employes) {
            if (nomDepartement.equalsIgnoreCase(e.getNomDepartement())) res.add(e);
        }
        return res;
    }
}
