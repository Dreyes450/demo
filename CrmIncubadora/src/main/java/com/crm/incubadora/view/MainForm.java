/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.crm.incubadora.view;

import com.crm.incubadora.dao.ClienteDAO;
import com.crm.incubadora.dao.CompraDAO;
import com.crm.incubadora.model.Cliente;
import com.crm.incubadora.model.Compra;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.io.PrintWriter;
import java.util.List;

public class MainForm extends JFrame {
    private JTable tablaClientes;
    private DefaultTableModel modeloTabla;
    private JTextField txtId, txtNombre, txtCorreo, txtTelefono;
    private JButton btnGuardar, btnActualizar, btnEliminar, btnLimpiar, btnVerCompras, btnExportar;
    private JLabel lblTotalClientes, lblTotalVentas;
    
    private ClienteDAO clienteDAO;
    private CompraDAO compraDAO;

    public MainForm() {
        clienteDAO = new ClienteDAO();
        compraDAO = new CompraDAO();
        
        setTitle("CRM Incubadora - (Demo)");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panelPrincipal = new JPanel(new BorderLayout(15, 15));
        panelPrincipal.setBorder(new EmptyBorder(15, 15, 15, 15));
        panelPrincipal.setBackground(new Color(245, 247, 250));
        setContentPane(panelPrincipal);

        // --- DASHBOARD (Métricas) ---
        JPanel panelDashboard = new JPanel(new GridLayout(1, 2, 15, 0));
        panelDashboard.setBackground(new Color(245, 247, 250));
        
        lblTotalClientes = new JLabel("Total Clientes: 0");
        lblTotalClientes.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTotalClientes.setForeground(new Color(0, 86, 179));
        
        lblTotalVentas = new JLabel("Facturación Total: $0.00");
        lblTotalVentas.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTotalVentas.setForeground(new Color(40, 167, 69));
        
        panelDashboard.add(lblTotalClientes);
        panelDashboard.add(lblTotalVentas);
        
        // --- FORMULARIO SUPERIOR ---
        JPanel panelNorte = new JPanel(new BorderLayout(0, 10));
        panelNorte.setBackground(new Color(245, 247, 250));
        panelNorte.add(panelDashboard, BorderLayout.NORTH);
        
        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBorder(BorderFactory.createTitledBorder(" Datos del Cliente "));
        panelForm.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8); gbc.fill = GridBagConstraints.HORIZONTAL;

        txtId = new JTextField(); txtId.setEditable(false);
        txtNombre = new JTextField(15);
        txtCorreo = new JTextField(15);
        txtTelefono = new JTextField(12);

        gbc.gridy = 0;
        gbc.gridx = 0; panelForm.add(new JLabel("ID:"), gbc);
        gbc.gridx = 1; panelForm.add(new JLabel("Nombre:"), gbc);
        gbc.gridx = 2; panelForm.add(new JLabel("Correo:"), gbc);
        gbc.gridx = 3; panelForm.add(new JLabel("Teléfono:"), gbc);

        gbc.gridy = 1;
        gbc.gridx = 0; panelForm.add(txtId, gbc);
        gbc.gridx = 1; panelForm.add(txtNombre, gbc);
        gbc.gridx = 2; panelForm.add(txtCorreo, gbc);
        gbc.gridx = 3; panelForm.add(txtTelefono, gbc);

        panelNorte.add(panelForm, BorderLayout.CENTER);
        panelPrincipal.add(panelNorte, BorderLayout.NORTH);

        // --- TABLA CENTRAL ---
        modeloTabla = new DefaultTableModel(new String[]{"ID", "Nombre", "Correo", "Teléfono"}, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        tablaClientes = new JTable(modeloTabla);
        tablaClientes.setRowHeight(25);
        panelPrincipal.add(new JScrollPane(tablaClientes), BorderLayout.CENTER);

        // --- BOTONES INFERIORES ---
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        panelBotones.setBackground(new Color(245, 247, 250));

        btnVerCompras = new JButton("Ver Compras (Cross-Selling)");
        btnExportar = new JButton("Exportar a Excel");
        btnLimpiar = new JButton("Limpiar");
        btnEliminar = new JButton("Eliminar");
        btnActualizar = new JButton("Actualizar");
        btnGuardar = new JButton("Guardar");

        // --- AQUÍ APLICAMOS LOS COLORES A LOS BOTONES ---
        estilizarBoton(btnGuardar, new Color(40, 167, 69));      // Verde
        estilizarBoton(btnActualizar, new Color(23, 162, 184));  // Azul claro
        estilizarBoton(btnEliminar, new Color(220, 53, 69));     // Rojo
        estilizarBoton(btnLimpiar, new Color(108, 117, 125));    // Gris
        estilizarBoton(btnExportar, new Color(255, 152, 0));     // Naranja
        estilizarBoton(btnVerCompras, new Color(111, 66, 193));  // Morado

        panelBotones.add(btnVerCompras);
        panelBotones.add(btnExportar);
        panelBotones.add(new JSeparator(SwingConstants.VERTICAL));
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnGuardar);

        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        // --- EVENTOS ---
        tablaClientes.getSelectionModel().addListSelectionListener(e -> seleccionarRegistro());
        btnGuardar.addActionListener(e -> { guardarCliente(); actualizarDashboard(); });
        btnActualizar.addActionListener(e -> { actualizarCliente(); actualizarDashboard(); });
        btnEliminar.addActionListener(e -> { eliminarCliente(); actualizarDashboard(); });
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        btnExportar.addActionListener(e -> exportarAExcel());
        btnVerCompras.addActionListener(e -> mostrarHistorialCompras());

        cargarDatosTabla();
        actualizarDashboard();
    }

    private void actualizarDashboard() {
        int totalClientes = clienteDAO.obtenerTotalClientes();
        double totalVentas = compraDAO.obtenerTotalFacturado();
        lblTotalClientes.setText("Total Clientes Activos: " + totalClientes);
        lblTotalVentas.setText("Facturación Total (Telecom/Retail): $" + String.format("%.2f", totalVentas));
    }

    private void seleccionarRegistro() {
        int fila = tablaClientes.getSelectedRow();
        if (fila != -1) {
            txtId.setText(modeloTabla.getValueAt(fila, 0).toString());
            txtNombre.setText(modeloTabla.getValueAt(fila, 1).toString());
            txtCorreo.setText(modeloTabla.getValueAt(fila, 2).toString());
            txtTelefono.setText(modeloTabla.getValueAt(fila, 3).toString());
            btnGuardar.setEnabled(false);
        }
    }

    private void cargarDatosTabla() {
        modeloTabla.setRowCount(0);
        for (Cliente c : clienteDAO.listarClientes()) {
            modeloTabla.addRow(new Object[]{c.getId(), c.getNombre(), c.getCorreo(), c.getTelefono()});
        }
        limpiarFormulario();
    }
    
    private void limpiarFormulario() {
        txtId.setText(""); txtNombre.setText(""); txtCorreo.setText(""); txtTelefono.setText("");
        tablaClientes.clearSelection(); btnGuardar.setEnabled(true);
    }

    private void guardarCliente() {
        if (!validarCampos()) {
            return; 
        }
        Cliente nuevo = new Cliente(txtNombre.getText(), txtCorreo.getText(), txtTelefono.getText());
        if (clienteDAO.insertarCliente(nuevo)) { 
            cargarDatosTabla(); 
            JOptionPane.showMessageDialog(this, "Registrado exitosamente."); 
        }
    }

    private void actualizarCliente() {
        if (!validarCampos()) {
            return;
        }
        Cliente c = new Cliente(Integer.parseInt(txtId.getText()), txtNombre.getText(), txtCorreo.getText(), txtTelefono.getText());
        if (clienteDAO.actualizarCliente(c)) { 
            cargarDatosTabla(); 
            JOptionPane.showMessageDialog(this, "Actualizado exitosamente."); 
        }
    }

    private void eliminarCliente() {
        if (clienteDAO.eliminarCliente(Integer.parseInt(txtId.getText()))) { cargarDatosTabla(); JOptionPane.showMessageDialog(this, "Eliminado."); }
    }

    private void exportarAExcel() {
        String rutaArchivo = "Reporte_Clientes_CRM.csv";
        try (PrintWriter writer = new PrintWriter(new File(rutaArchivo))) {
            StringBuilder sb = new StringBuilder();
            sb.append("ID,Nombre,Correo,Telefono\n");
            for (Cliente c : clienteDAO.listarClientes()) {
                sb.append(c.getId()).append(",").append(c.getNombre()).append(",")
                  .append(c.getCorreo()).append(",").append(c.getTelefono()).append("\n");
            }
            writer.write(sb.toString());
            writer.flush(); 
            
            int opcion = JOptionPane.showConfirmDialog(this, 
                "Reporte generado exitosamente.\n¿Deseas enviar una copia por correo a gerencia?", 
                "Exportación Exitosa", JOptionPane.YES_NO_OPTION);
                
            if (opcion == JOptionPane.YES_OPTION) {
                if (com.crm.incubadora.config.EmailService.enviarReporteConAdjunto(rutaArchivo)) {
                    JOptionPane.showMessageDialog(this, "Correo enviado correctamente.");
                } else {
                    JOptionPane.showMessageDialog(this, "Error al enviar el correo. Verifica las credenciales.");
                }
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al exportar: " + ex.getMessage());
        }
    }

    private void mostrarHistorialCompras() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecciona un cliente de la tabla primero.");
            return;
        }
        int clienteId = Integer.parseInt(txtId.getText());
        List<Compra> historial = compraDAO.listarComprasPorCliente(clienteId);
        
        String[] columnas = {"Producto", "Monto ($)", "Fecha"};
        DefaultTableModel model = new DefaultTableModel(columnas, 0);
        for (Compra c : historial) {
            model.addRow(new Object[]{c.getProducto(), c.getMonto(), c.getFecha()});
        }
        JTable tablaHistorial = new JTable(model);
        JOptionPane.showMessageDialog(this, new JScrollPane(tablaHistorial), "Historial de Compras - " + txtNombre.getText(), JOptionPane.PLAIN_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainForm().setVisible(true));
    }
    
    private void estilizarBoton(JButton boton, Color colorFondo) {
        boton.setBackground(colorFondo);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        boton.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        boton.setContentAreaFilled(false);
        boton.setOpaque(true);
    }
    
    private boolean validarCampos() {
        String nombre = txtNombre.getText().trim();
        String correo = txtCorreo.getText().trim();
        String telefono = txtTelefono.getText().trim();

        if (nombre.isEmpty() || correo.isEmpty() || telefono.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, completa todos los campos obligatorios.", "Campos vacíos", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        if (!correo.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            JOptionPane.showMessageDialog(this, "Ingresa un formato de correo válido (ejemplo@dominio.com).", "Correo Inválido", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        if (!telefono.matches("\\d{10,12}")) {
            JOptionPane.showMessageDialog(this, "El teléfono debe contener entre 10 y 12 números, sin espacios ni letras.", "Teléfono Inválido", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        return true;
    }
}