import java.util.Objects;

public class Employe implements Comparable<Employe> {
    private int id;
    private String nom;
    private String prenom;
    private String nomDepartement;
    private int grade;

    public Employe() {}

    public Employe(int id, String nom, String prenom, String nomDepartement, int grade) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.nomDepartement = nomDepartement;
        this.grade = grade;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getNomDepartement() { return nomDepartement; }
    public int getGrade() { return grade; }

    public void setId(int id) { this.id = id; }
    public void setNom(String nom) { this.nom = nom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public void setNomDepartement(String nomDepartement) { this.nomDepartement = nomDepartement; }
    public void setGrade(int grade) { this.grade = grade; }

    @Override public String toString() {
        return "Employe{id=" + id + ", nom='" + nom + "', prenom='" + prenom +
                "', departement='" + nomDepartement + "', grade=" + grade + "}";
    }

    @Override public int compareTo(Employe o) {
        return Integer.compare(this.id, o.id); // tri naturel par id
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Employe)) return false;
        Employe employe = (Employe) o;
        return id == employe.id;
    }

    @Override public int hashCode() {
        return Objects.hash(id);
    }
}
