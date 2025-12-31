package mediatheque.service;
import mediatheque.model.Media;

public class Mediatheque{
    private Media[] medias;
    private int nbMedias;

    public Mediatheque(int capacity){
        media =new Media[capacity];
        nbMedias=0;
    }
    public void ajuoterMedia(Media m){
        if (nbMedias < medias.length ){
            medias[nbMedias]=m;
            nbMedias++;
        }
        throw new IllegalStateException("Capacite maximale atteinte");
    }
    public void afficherCatalogue(){
        for (int i: medias){
            if(medias[i]!=null)
            medias[i].afficherInfos();
        }
    }
    public Media cherchrerParTitre(String titre){
        for(int i : medias){
           if (medias[i]!= null && medias[i].getTitre().equals(titre)){
                return medias[i];
            }
        }
    }
}