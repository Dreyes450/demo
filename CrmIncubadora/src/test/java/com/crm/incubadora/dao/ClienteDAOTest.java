/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.crm.incubadora.dao;

import com.crm.incubadora.config.Database;
import com.crm.incubadora.model.Cliente;
import org.junit.jupiter.api.Test;
import java.sql.Connection;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class ClienteDAOTest {

    @Test
    public void testConexionBaseDatos() {
        System.out.println("Ejecutando prueba: Conexión a BD");
        Connection conn = Database.getConnection();
        assertNotNull(conn, "La conexión a la base de datos no debería ser nula.");
    }

    @Test
    public void testListarClientesNoNulo() {
        System.out.println("Ejecutando prueba: Listar Clientes");
        ClienteDAO dao = new ClienteDAO();
        List<Cliente> clientes = dao.listarClientes();
        assertNotNull(clientes, "La lista de clientes no debe devolver null, incluso si está vacía.");
    }
}