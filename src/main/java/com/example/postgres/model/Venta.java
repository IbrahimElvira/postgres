package com.example.postgres.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/*@Entity
@Table(name = "articulos")
public class Articulos {
    
    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "\"id\"")
    private int id;
    private String producto;
    @Column(name = "lastname")
    private String lastname;

    public int getid() {
        return id;
    }
    public void setid(int id) {
        this.id = id;
    }
    public String getproducto() {
        return producto;
    }
    public void setProducto(String producto) {
        this.producto = producto;
    }
    public String getLastname() {
        return lastname;
    }
    public void setLastname(String lastName) {
        this.lastname = lastName;
    }

    @Override
    public String toString(){
        return id + " :: " + producto + " :: " + lastname;
    }
}*/

@Entity
@Table(name = "ventas_globales")
public class Venta {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "\"id\"")
    private int id;
    
    private String marca;
    
    private String modelo;

    private String categoria;

    private String pais;

    private double precio_promedio;

    private int unidades_vendidas;

    private double ingresos_totales;

    private String fecha;
    
    
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public String getCategoria() {
        return categoria;
    }
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    public String getPais() {
        return pais;
    }
    public void setPais(String pais) {
        this.pais = pais;
    }
    public double getPrecioPromedio() {
        return precio_promedio;
    }
    public void setPrecioPromedio(double precio_promedio) {
        this.precio_promedio = precio_promedio;
    }
    public int getUnidadesVendidas() {
        return unidades_vendidas;
    }
    public void setUnidadesVendidas(int unidades_vendidas) {
        this.unidades_vendidas = unidades_vendidas;
    }
    public double getIngresosTotales() {
        return ingresos_totales;
    }
    public void setIngresosTotales(double ingresos_totales) {
        this.ingresos_totales = ingresos_totales;
    }
    public String getFecha() {
        return fecha;
    }
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    @Override
    public String toString(){
        return id + " :: " + marca + " :: " + modelo + " :: " + categoria + " :: " + pais + " :: " + precio_promedio + " :: " + unidades_vendidas + " :: " + ingresos_totales + " :: " + fecha;
    }
}