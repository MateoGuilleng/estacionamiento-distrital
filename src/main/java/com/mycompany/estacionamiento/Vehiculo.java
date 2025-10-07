/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.estacionamiento;

public class Vehiculo {

    private String placa;
    private String color;
    private String marca;
    private double tiempoEstacionado; // horas

    public Vehiculo(String placa, String color, String marca) {
        this.placa = placa;
        this.color = color;
        this.marca = marca;
    }

    public double getTiempoEstacionado() {
        return tiempoEstacionado;
    }

    public void setTiempoEstacionado(double tiempoEstacionado) {
        this.tiempoEstacionado = tiempoEstacionado;
    }

    public String getPlaca() {
        return placa;
    }

    public void mostrarDatos() {
        System.out.println("Placa: " + placa + ", Color: " + color + ", Marca: " + marca + ", Tiempo: " + tiempoEstacionado + " horas");

    }
}
