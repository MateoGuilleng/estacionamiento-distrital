/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.estacionamiento;

public class Bicicleta extends Vehiculo {

    public Bicicleta(String placa, String color, String marca) {
        super(placa, color, marca);
    }

    public double calcularTarifa(double tarifaBase, double horasEstacionado) {
        double tarifaCalculada = tarifaBase * horasEstacionado;
        System.out.println("Aplicando descuento de bicicleta (50%).");
        return tarifaCalculada * 0.5;
    }
}
