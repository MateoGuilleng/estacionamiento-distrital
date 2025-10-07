/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.estacionamiento;

public class Moto extends Vehiculo {

    private int cilindraje;

    public Moto(String placa, String color, String marca, int cilindraje) {
        super(placa, color, marca);
        this.cilindraje = cilindraje;
    }

    public double calcularTarifa(double tarifaBase, double horasEstacionado) {
        double tarifaCalculada = tarifaBase * horasEstacionado;

        if (this.cilindraje >= 200 && this.cilindraje <= 300) {
            System.out.println("Aumenta el precio por cilindraje entre 200 y 300 (75%).");
            tarifaCalculada += tarifaCalculada * 0.75;
        } else if (this.cilindraje > 300) {
            System.out.println("Aumenta el precio por cilindraje mayor a 300 (80%).");
            tarifaCalculada += tarifaCalculada * 0.8;
        }

        return tarifaCalculada;
    }
}
