/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.crm.incubadora.dao;

import com.crm.incubadora.config.Database;
import com.crm.incubadora.model.Compra;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CompraDAO {

    public List<Compra> listarComprasPorCliente(int clienteId) {
        List<Compra> lista = new ArrayList<>();
        String sql = "SELECT * FROM compras WHERE cliente_id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, clienteId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Compra(
                        rs.getInt("id"), rs.getInt("cliente_id"),
                        rs.getString("producto"), rs.getDouble("monto"),
                        rs.getString("fecha")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public double obtenerTotalFacturado() {
        String sql = "SELECT SUM(monto) AS total FROM compras";
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getDouble("total");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0.0;
    }
}