package mediatheque.model;

public class Utilisateur {
    
    // Champs privés (encapsulation)
    private String nom;
    private String prenom;
    private int age;

    // Constructeur
    public Utilisateur(String nom, String prenom, int age) {
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
    }
    // Getters et Setters       

    public String getNom() {
        return nom;
    }                   
    public void setNom(String nom) {
        this.nom = nom;
    }
    public String getPrenom() {
        return prenom;
    }               
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
    public int getAge(){
        return age;
    }
    public setAge (){
        this.age = age;
    }
    public String getIdentite(){
        return prenom + " " + nom + ", " + age + " ans";
    }
    public void affichrInfos (){
        System.out.println("Utilisateur: " + getIdentite());
    }
}

class abstract Media implements Affichable{
    private Sting titre;
    private int annee;
    private boolean disponible;     

    public Media(String titre,int annee){
        this.titre=titre;
        this.annee=annee;
        this.disponible=true;
         @Override
        public abstract void afficherInfos();
    }
    public String getTitre(){
        return titire:
    }
    public void boolean setDisponible(boolean disponible){
        this.disponible=disponible;
    }
    public abstract void afficherInfos();
}
class Livre extends Media{
    private String auteur;
    privatge int nombreDePages;
    boolean disponible;
    super(titre,annee); 
    @Override
    public void afficherInfos(){
        System.out.*println("livre:"+getTitre(),"annee:"+annee,"auteur:"+auteur,"nombre de pages:"+nombreDePages,"disponible:"+disponible);
    }
}
class Dvd extends Media{
private String realisateur;
private int duree;
boolean disponible;
super(titre,annee);
@Override
  public void afficherInfos(){
    System.out.*println("dvd:"+getTitre(),"annee:"+annee,"realisateur:"+realisateur,"duree:"+duree,"disponible:"+disponible);
  }
}

public interface Emreuntable{
    // Precondition:
    void emprunter(Utilisateur U);
    //precondition:u ne doit pas etre null + le media doit etre disponible
    //postcondition:le media n'est plus disponible  + estEmprunte() retourne true apres l appel
    void retouner() ;
    //prescondittion: le media redevient disponible
    //postcondition: le media est disponible + estEmprunte() retourne false 
    boolean estEmprunte();
}
class Livre extends Media implements Empruntable{
    private Utilisateur emprunteur;
    @Override
    public void emprunter(Utilisateur u){
        if ( u = null){
            throw new IllegalArgumentException("L'utilisateur ne doit pas etre null");
        }
        if (!disponible){
            throw new IllegalStateException("Le media n'est pas disponible");
        }
        this.emprunteur=u;
        this.disponible= false;
}
    @Override
    public void retourner(){
        if(disponible){
            throw new IllegalStateException("Le media est deja disponible");
        }
        this.emprunteur=null;
        this.disponible=true;
    }
    @Override
    public boolean estEmprunte(){
        return !disponible; 
    }
}