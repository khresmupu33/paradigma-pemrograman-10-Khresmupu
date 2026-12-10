package com.khresna.dao;
// khresna 2572032
import com.khresna.entitas.departement;
import com.khresna.entitas.student;
import com.khresna.util.DAOServices;
import com.khresna.util.koneksi;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class studentdaoimpl implements DAOServices<student> {

    @Override
    public List<student> fetchAll() throws SQLException, ClassNotFoundException {
        List<student> students = new ArrayList<>();
        String query = "SELECT s.id, s.first_name, s.last_name, s.address, s.department_id, d.name " +
                       "FROM student s JOIN departement d ON s.department_id = d.id " +
                       "ORDER BY s.id";
        try (Connection connection = koneksi.createkoneksi();
             PreparedStatement ps = connection.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                departement dep = new departement();
                dep.setId(rs.getInt("department_id"));
                dep.setName(rs.getString("name"));

                student s = new student();
                s.setId(rs.getString("id"));
                s.setFritsname(rs.getString("first_name"));
                s.setLastname(rs.getString("last_name"));
                s.setAddress(rs.getString("address"));
                s.setDepartement(dep);
                students.add(s);
            }
        }
        return students;
    }

    public void insert(student s) throws SQLException, ClassNotFoundException {
        String query = "INSERT INTO student (id, first_name, last_name, address, department_id) VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = koneksi.createkoneksi();
             PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setString(1, s.getId());
            ps.setString(2, s.getFritsname());
            ps.setString(3, blankToNull(s.getLastname()));
            ps.setString(4, blankToNull(s.getAddress()));
            ps.setInt(5, s.getDepartement().getId());
            ps.executeUpdate();
        }
    }

    public void update(student s) throws SQLException, ClassNotFoundException {
        String query = "UPDATE student SET first_name = ?, last_name = ?, address = ?, department_id = ? WHERE id = ?";
        try (Connection connection = koneksi.createkoneksi();
             PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setString(1, s.getFritsname());
            ps.setString(2, blankToNull(s.getLastname()));
            ps.setString(3, blankToNull(s.getAddress()));
            ps.setInt(4, s.getDepartement().getId());
            ps.setString(5, s.getId());
            ps.executeUpdate();
        }
    }

    private static String blankToNull(String value) {
        return (value == null || value.isBlank()) ? null : value;
    }
}
