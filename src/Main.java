import DAO.compteDAO;
import Model.compte;
void main() {
    compteDAO cDAO = new compteDAO();

    System.out.println("Liste des comptes :");
    for (compte c : cDAO.listertous()) {
        System.out.println(c);
    }

    System.out.println("Avant : " + cDAO.recherchercompte("21"));
    cDAO.modifierSolde("21", 75000);
    System.out.println("Apres : " + cDAO.recherchercompte("21"));

//    cDAO.supprimer(cDAO.recherchercompte("32"));
    System.out.println("Liste apres suppression :");
    for (compte c : cDAO.listertous()) {
        System.out.println(c);
    }

    System.out.println("Comptes du proprietaire 1 :");
    for (compte c : cDAO.listerProprietaire(1)) {
        System.out.println(c);
    }
}

//  compteDAO pDAO = new compteDAO();

// proprietaire p = pDAO .rechercherproprietqires(3);
//    if (p != null) {


//        pDAO.supprimer(p);



//    proprietaire p = new proprietaire("faye","Absa","Mbao");
//    pDAO.ajouter(p);
////    proprietaire p = pDAO .rechercherproprietqires(2);
//    if (p != null){
//        System.out.println(p);
//    }
//    ArrayList<proprietaire> proprietaires= pDAO.getproprietqires();
//    for (proprietaire p : proprietaires) {
//        System.out.println(p);
//    }



