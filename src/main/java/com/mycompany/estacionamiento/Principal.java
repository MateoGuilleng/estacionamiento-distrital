package com.mycompany.estacionamiento;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Estacionamiento estacionamiento = new Estacionamiento(1, 100.0);
        int opcion = 0;

        do {
            System.out.println("\n===== MENÚ ESTACIONAMIENTO =====");
            System.out.println("1. Estacionar vehículo");
            System.out.println("2. Mostrar vehículos");
            System.out.println("3. Calcular monto y retirar vehículo");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            String entrada = scanner.nextLine();
            try {
                opcion = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número válido (1-4).");
                continue;
            }

            switch (opcion) {
                case 1 -> {
                    if (!estacionamiento.existeEspacio()) {
                        System.out.println("No hay espacio para parquear otro vehiculo");
                        continue;
                    }

                    System.out.println("\n--- Registro de vehículo ---");

                    String placa;

                    while (true) {
                        System.out.print("Ingrese la placa (o escriba 'cancelar' para salir): ");
                        placa = scanner.nextLine().trim();
                        if (placa.equalsIgnoreCase("cancelar")) {
                            System.out.println("Registro cancelado por el usuario.");
                            break;
                        }
                        if (placa.isEmpty()) {
                            System.out.println("La placa no puede estar vacía.");
                            continue;
                        }
                        if (estacionamiento.existePlaca(placa)) {
                            System.out.println("Ya existe un vehículo con esa placa. Intente otra.");
                        } else {
                            break;
                        }
                    }

                    if (placa.equalsIgnoreCase("cancelar")) {
                        continue;
                    }

                    System.out.print("Ingrese el color (o 'cancelar'): ");
                    String color = scanner.nextLine();
                    if (color.equalsIgnoreCase("cancelar")) {
                        System.out.println("Registro cancelado.");
                        continue;
                    }

                    System.out.print("Ingrese la marca (o 'cancelar'): ");
                    String marca = scanner.nextLine();
                    if (marca.equalsIgnoreCase("cancelar")) {
                        System.out.println("Registro cancelado.");
                        continue;
                    }

                    String tipo;
                    while (true) {
                        System.out.print("Tipo de vehículo (carro/moto/bicicleta o 'cancelar'): ");
                        tipo = scanner.nextLine().toLowerCase();
                        if (tipo.equals("cancelar")) {
                            System.out.println("Registro cancelado.");
                            tipo = null;
                            break;
                        }
                        if (tipo.equals("carro") || tipo.equals("moto") || tipo.equals("bicicleta")) {
                            break;
                        }
                        System.out.println("Tipo inválido. Intente de nuevo.");
                    }

                    if (tipo == null) {
                        continue;
                    }

                    Vehiculo vehiculo = null;

                    switch (tipo) {
                        case "carro" -> {
                            System.out.print("¿Es eléctrico? (si/no o 'cancelar'): ");
                            String respuesta = scanner.nextLine().toLowerCase();
                            if (respuesta.equals("cancelar")) {
                                System.out.println("Registro cancelado.");
                                continue;
                            }
                            boolean electrico = respuesta.equals("si");
                            vehiculo = new Carro(placa, color, marca, electrico);
                        }

                        case "moto" -> {
                            int cilindraje = 0;
                            while (true) {
                                System.out.print("Ingrese el cilindraje (en cc o 'cancelar'): ");
                                String input = scanner.nextLine();
                                if (input.equalsIgnoreCase("cancelar")) {
                                    System.out.println("Registro cancelado.");
                                    cilindraje = -1;
                                    break;
                                }
                                try {
                                    cilindraje = Integer.parseInt(input);
                                    if (cilindraje > 0) {
                                        break;
                                    }
                                    System.out.println("Ingrese un número mayor que 0.");
                                } catch (NumberFormatException e) {
                                    System.out.println("Ingrese un número válido.");
                                }
                            }
                            if (cilindraje == -1) {
                                continue;
                            }
                            vehiculo = new Moto(placa, color, marca, cilindraje);
                        }

                        case "bicicleta" ->
                            vehiculo = new Bicicleta(placa, color, marca);
                    }

                    double tiempo = 0;
                    while (true) {
                        System.out.print("¿Cuántas horas estará estacionado? (o 'cancelar'): ");
                        String input = scanner.nextLine();
                        if (input.equalsIgnoreCase("cancelar")) {
                            System.out.println("Registro cancelado.");
                            tiempo = -1;
                            break;
                        }
                        try {
                            tiempo = Double.parseDouble(input);
                            if (tiempo > 0) {
                                break;
                            }
                            System.out.println("El tiempo debe ser mayor a 0.");
                        } catch (NumberFormatException e) {
                            System.out.println("Ingrese un número válido (por ejemplo, 2.5).");
                        }
                    }

                    if (tiempo == -1) {
                        continue;
                    }

                    estacionamiento.estacionarVehiculo(vehiculo, tiempo);
                }

                case 2 ->
                    estacionamiento.mostrarVehiculos();

                case 3 -> {
                    System.out.print("Ingrese la placa del vehículo (o 'cancelar'): ");
                    String placa = scanner.nextLine();
                    if (placa.equalsIgnoreCase("cancelar")) {
                        System.out.println("Operación cancelada.");
                        continue;
                    }
                    estacionamiento.calcularMonto(placa);
                }

                case 4 ->
                    System.out.println("Saliendo del sistema...");

                default ->
                    System.out.println("Opción no válida. Intente nuevamente.");
            }

        } while (opcion != 4);

        scanner.close();
    }
}
