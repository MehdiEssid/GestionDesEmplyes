
import java.util.List;

public class Main {
    public static void main(String[] args) {
        SocieteArrayList societe = new SocieteArrayList();

        Employe e1 = new Employe(3, "Ali", "Sami", "IT", 2);
        Employe e2 = new Employe(1, "Amel", "Noura", "RH", 1);
        Employe e3 = new Employe(2, "Karim", "Yassine", "IT", 3);


        societe.ajouterEmploye(e1);
        societe.ajouterEmploye(e2);
        societe.ajouterEmploye(e3);


        System.out.println("----- Liste initiale");
        societe.displayEmploye();

        System.out.println("\n----- Recherche par nom (Ali) -> " + societe.rechercherEmploye("Ali"));
        System.out.println("----- Recherche par objet (e2) -> " + societe.rechercherEmploye(e2));

        System.out.println("\n----- Tri naturel (id)");
        societe.trierEmployeParId();
        societe.displayEmploye();

        System.out.println("\n----- Tri (département, grade, nom)");
        societe.trierEmployeParNomDépartementEtGrade();
        societe.displayEmploye();

        System.out.println("\n----- Recherche avancée (IT)");
        List<Employe> it = societe.rechercherParDepartement("IT");
        for (Employe e : it) System.out.println(e);

        System.out.println("\n----- Suppression (e3)");
        societe.supprimerEmploye(e3);
        societe.displayEmploye();
    }
}
