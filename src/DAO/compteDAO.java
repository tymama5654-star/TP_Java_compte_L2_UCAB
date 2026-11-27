package DAO;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.sql.PreparedStatement;
import Config.connexion;
import Model.compte;
import java.sql.SQLException;
import java.util.List;

public class compteDAO {


    public List<compte> listertous(){
        ArrayList <compte> comptes =new ArrayList<>();
        String sql ="SELECT * from compte";
        try (Connection cn = connexion.ouvrir();
             PreparedStatement ps = cn.prepareStatement(sql);) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                comptes.add(new compte(
                rs.getNString("numero"),
                 rs.getDouble("solde"),
                 rs.getInt("id_proprietaire")));
            }
                  }catch (SQLException  e){
            e.printStackTrace();
        }
              return comptes;
    }

    public compte recherchercompte(String numero ){
        String sql ="select numero,solde,id_proprietaire from compte where numero = ?";
        try (Connection cn = connexion.ouvrir();
             PreparedStatement ps = cn.prepareStatement(sql);) {
            ps.setInt(1,Integer.parseInt(numero));
            ResultSet rs = ps.executeQuery();
            if (rs.next()){
                return new
                        compte(rs.getNString("numero"),
                        rs.getDouble("solde"),
                                rs.getInt("id_proprietaire"));

            }
        }   catch (SQLException  e){
            e.printStackTrace();
        }
                return null;
    }


    public void ajouter(compte c){
        String sql = "INSERT INTO compte(numero,solde,id_proprietaire) VALUES(?,?,?)";
        try(Connection cn = connexion.ouvrir();
            PreparedStatement ps = cn.prepareStatement(sql);){
            ps.setString(1,c.getNumero());
            ps.setDouble(2,c.getSolde());
            ps.setInt(3,c.getId_proprietaire());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();

        }
    }

    public void modifierSolde(String numero, double nouveauSolde) {
        String sql = "UPDATE compte SET solde=? WHERE numero=?";
        try (Connection con = connexion.ouvrir();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, nouveauSolde);
            ps.setString(2, numero);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void supprimer(compte c){
        String sql = "DELETE from compte where numero=?";
        try(Connection cn = connexion.ouvrir();
            PreparedStatement ps = cn.prepareStatement(sql);){
            ps.setString(1,c.getNumero());
            ps.executeUpdate();
        } catch (SQLException e) {
        e.printStackTrace();

        }
    }
    public List<compte> listerProprietaire(int id_proprietaire) {
        List<compte> comptes = new ArrayList<>();
        String sql = "SELECT * FROM compte WHERE id_proprietaire=?";
        try (Connection con = connexion.ouvrir();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id_proprietaire);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                comptes.add(new compte(rs.getString("numero"), rs.getDouble("solde"),
                        rs.getInt("id_proprietaire")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return comptes;
    }
}


