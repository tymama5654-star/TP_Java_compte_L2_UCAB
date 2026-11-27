package Model;

public class compte {
    private  String numero;
    private double solde;
    private int id_proprietaire;

    public compte (String numero,double solde,int id_proprietaire){
        this.numero = numero;
        this.solde = solde;
        this.id_proprietaire = id_proprietaire;
    }
    public  String getNumero(){
        return numero ;
    }
    public  double getSolde(){
        return solde ;
    }
    public int getId_proprietaire(){
        return id_proprietaire;
    }
    public void setSolde(double solde) {
        this.solde = solde;
    }
   @Override
    public String toString() {
        return "Compte numero=" + numero + ", solde=" + solde + ", id_proprietaire=" + id_proprietaire;
    }
}

