package dao;

import entity.Target;
import util.SecurityLogger;

import java.sql.*;
import java.util.ArrayList;

public class TargetDAO {

    public void simpanTarget(Target t) {

        try (Connection conn = Koneksi.getConnection()) {

            // [UAS] - Bukti Pemahaman
            // PreparedStatement menggunakan tanda ?
            // sehingga bebas SQL Injection.

            String sql = "INSERT INTO bounty_list(nama_target,harga_bounty) VALUES(?,?)";

            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, t.getNamaTarget());
            pst.setInt(2, t.getHargaBounty());

            pst.executeUpdate();

            SecurityLogger.getInstance()
                    .catatLog("Tambah Target : " + t.getNamaTarget());

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public ArrayList<Target> getAllTarget() {

        ArrayList<Target> list = new ArrayList<>();

        try (Connection conn = Koneksi.getConnection()) {

            Statement st = conn.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM bounty_list");

            while (rs.next()) {

                Target t = new Target();

                t.setId(rs.getInt("id"));
                t.setNamaTarget(rs.getString("nama_target"));
                t.setHargaBounty(rs.getInt("harga_bounty"));

                list.add(t);

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;

    }

}