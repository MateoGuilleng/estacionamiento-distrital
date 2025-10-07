/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.estacionamiento;

public class Carro extends Vehiculo {

    private boolean electrico;

    public Carro(String placa, String color, String marca, boolean electrico) {
        super(placa, color, marca);
        this.electrico = electrico;
    }

    public double calcularTarifa(double tarifaBase, double horasEstacionado) {
        double tarifaCalculada = tarifaBase * horasEstacionado;
        if (electrico) {
            System.out.println("Aplicando descuento de vehículo eléctrico (30%).");

            return tarifaCalculada * 0.3;
        } else {
            return tarifaCalculada;
        }

    }

}
