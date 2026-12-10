package com.khresna.dao;
// khresna 2572032
import com.khresna.entitas.departement;
import com.khresna.util.DAOServices;
import com.khresna.util.koneksi;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class departementDaolmpl implements DAOServices<departement> {

    @Override
    public List<departement> fetchAll() throws SQLException, ClassNotFoundException {
        List<departement> departements = new ArrayList<>();
        String query = "SELECT id, name FROM departement ORDER BY name";
        try (Connection connection = koneksi.createkoneksi();
             PreparedStatement ps = connection.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                departement d = new departement();
                d.setId(rs.getInt("id"));
                d.setName(rs.getString("name"));
                departements.add(d);
            }
        }
        return departements;
    }

    public void insert(String name) throws SQLException, ClassNotFoundException {
        String query = "INSERT INTO departement (name) VALUES (?)";
        try (Connection connection = koneksi.createkoneksi();
             PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setString(1, name);
            ps.executeUpdate();
        }
    }
}
