package com.mycompany.estacionamiento;

import java.util.ArrayList;
import java.util.List;

public class Estacionamiento {

    private int capacidad;
    private double tarifaPorHora;
    private List<Vehiculo> vehiculosEnEstacionamiento;

    public Estacionamiento(int capacidad, double tarifaPorHora) {
        this.capacidad = capacidad;
        this.tarifaPorHora = tarifaPorHora;
        this.vehiculosEnEstacionamiento = new ArrayList<>();
    }

    public boolean existeEspacio() {
        if (vehiculosEnEstacionamiento.size() >= capacidad) {
            System.out.println("Estacionamiento lleno.");
            return false;
        }
        return true;
    }

    public boolean existePlaca(String placa) {

        for (Vehiculo existente : vehiculosEnEstacionamiento) {
            if (existente.getPlaca().equalsIgnoreCase(placa)) {
                System.out.println("Ya existe un vehículo con la placa " + existente.getPlaca() + " en el estacionamiento.");
                return true;
            }
        }
        return false;
    }

    public boolean estacionarVehiculo(Vehiculo v, double tiempo) {
        v.setTiempoEstacionado(tiempo);
        vehiculosEnEstacionamiento.add(v);
        System.out.println("Vehículo estacionado con éxito.");
        return true;
    }

    public void calcularMonto(String placa) {
        Vehiculo vehiculoEncontrado = null;
        double monto = 0;

        for (Vehiculo v : vehiculosEnEstacionamiento) {
            if (v.getPlaca().equalsIgnoreCase(placa)) {
                vehiculoEncontrado = v;
                break;
            }
        }

        if (vehiculoEncontrado != null) {
            if (vehiculoEncontrado instanceof Carro carro) {
                monto = carro.calcularTarifa(tarifaPorHora, vehiculoEncontrado.getTiempoEstacionado());
                System.out.println("El monto a pagar es: " + monto);
            } else if (vehiculoEncontrado instanceof Moto moto) {
                monto = moto.calcularTarifa(tarifaPorHora, vehiculoEncontrado.getTiempoEstacionado());
                System.out.println("El monto a pagar es: " + monto);
            } else if (vehiculoEncontrado instanceof Bicicleta bici) {
                monto = bici.calcularTarifa(tarifaPorHora, vehiculoEncontrado.getTiempoEstacionado());
                System.out.println("El monto a pagar es: " + monto);

            }
            vehiculosEnEstacionamiento.remove(vehiculoEncontrado);
            System.out.println("El vehículo con placa " + placa + " ha sido retirado del estacionamiento.");
        } else {
            System.out.println("No se encontró ningún vehículo con esa placa.");
        }
    }

    public void mostrarVehiculos() {
        if (vehiculosEnEstacionamiento.isEmpty()) {
            System.out.println("No hay vehículos estacionados.");
            return;
        }

        System.out.println("Vehiculos en el estacionamiento:");
        for (Vehiculo v : vehiculosEnEstacionamiento) {
            v.mostrarDatos();
        }
    }

    public double getTarifaPorHora() {
        return this.tarifaPorHora;
    }
}
