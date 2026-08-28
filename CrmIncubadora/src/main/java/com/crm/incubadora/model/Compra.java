/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.crm.incubadora.model;

public class Compra {
    private int id;
    private int clienteId;
    private String producto;
    private double monto;
    private String fecha;
    
//Constructores para inicializar los objetos
    public Compra(int id, int clienteId, String producto, double monto, String fecha) {
        this.id = id;
        this.clienteId = clienteId;
        this.producto = producto;
        this.monto = monto;
        this.fecha = fecha;
    }
   //getters para acceder de manera segura a la informacion sin modificarla directamente
    public int getId() { return id; }
    public int getClienteId() { return clienteId; }
    public String getProducto() { return producto; }
    public double getMonto() { return monto; }
    public String getFecha() { return fecha; }
}
