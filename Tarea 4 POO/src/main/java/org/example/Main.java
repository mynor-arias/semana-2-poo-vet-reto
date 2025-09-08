package org.example;

import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {
        System.out.println("VETERINARIA \n");

        // PARTE B: Generacion masiva de datos
        System.out.println("PARTE B: GENERACION DE DATOS");

        // Crear arreglos
        Dueno[] duenos = new Dueno[500];
        paciente[] pacientes = new paciente[1000];

        // Generar 500 duenos
        for (int i = 0; i < 500; i++) {
            long id = i + 1;
            String nombre = "Dueno" + (i + 1);
            String telefono = "502-" +  10000000 + (i * 100);;
            String email = "dueno" + (i + 1) + "@correo.com";
            String direccion = "Direccion " + (i + 1);

            duenos[i] = new Dueno(id, nombre, telefono, email, direccion);
        }

        // Generar 1000 mascotas (2 por dueno)
        for (int i = 0; i < 1000; i++) {
            long id = i + 1;
            String nombre = "Mascota" + (i + 1);
            String especie = (i % 2 == 0) ? "perro" : "gato";
            String raza = "mestizo";
            int edadMeses = (i % 120) + 1;
            double pesoKg = 1.0 + (i % 30);

            pacientes[i] = new paciente(id, nombre, especie, raza, edadMeses, pesoKg);
        }

        // Verificacion basica - primeros 3 duenos
        System.out.println("Primeros 3 duenos:");
        for (int i = 0; i < 3; i++) {
            System.out.println(duenos[i].resumen());
        }

        System.out.println("\nPrimeras 6 mascotas:");
        for (int i = 0; i < 6; i++) {
            System.out.println(pacientes[i].resumen());
        }

        // PARTE C: Reportes con ciclos y condiciones
        System.out.println("\nPARTE C: REPORTES");

        // 1. Conteo de cachorros
        int contadorCachorros = 0;
        for (int i = 0; i < 1000; i++) {
            if (pacientes[i].esCachorro()) {
                contadorCachorros++;
            }
        }
        System.out.println("Numero de cachorros: " + contadorCachorros);

        // 2. Distribucion por especie
        int contadorPerros = 0;
        int contadorGatos = 0;
        for (int i = 0; i < 1000; i++) {
            if (pacientes[i].getEspecie().equals("perro")) {
                contadorPerros++;
            } else if (pacientes[i].getEspecie().equals("gato")) {
                contadorGatos++;
            }
        }
        System.out.println("Perros: " + contadorPerros + ", Gatos: " + contadorGatos);

        // 3. Peso promedio por especie
        double pesoTotalPerros = 0;
        double pesoTotalGatos = 0;
        for (int i = 0; i < 1000; i++) {
            if (pacientes[i].getEspecie().equals("perro")) {
                pesoTotalPerros += pacientes[i].getPesoKg();
            } else if (pacientes[i].getEspecie().equals("gato")) {
                pesoTotalGatos += pacientes[i].getPesoKg();
            }
        }
        double promedioPerros = pesoTotalPerros / contadorPerros;
        double promedioGatos = pesoTotalGatos / contadorGatos;
        System.out.println("Peso promedio perros: " + promedioPerros + " kg");
        System.out.println("Peso promedio gatos: " + promedioGatos + " kg");

        // 4. Top 5 mascotas mas longevas
        System.out.println("\nTop 5 mascotas mas longevas:");
        paciente[] top5 = new paciente[5];

        // Inicializar top5 con los primeros 5
        for (int i = 0; i < 5; i++) {
            top5[i] = pacientes[i];
        }

        // Buscar los 5 mas viejos
        for (int i = 5; i < 1000; i++) {
            // Buscar la posicion del mas joven en top5
            int posicionMenor = 0;
            for (int j = 1; j < 5; j++) {
                if (top5[j].getEdadMeses() < top5[posicionMenor].getEdadMeses()) {
                    posicionMenor = j;
                }
            }

            // Si el actual es mayor que el menor del top5, reemplazarlo
            if (pacientes[i].getEdadMeses() > top5[posicionMenor].getEdadMeses()) {
                top5[posicionMenor] = pacientes[i];
            }
        }

        // Mostrar top 5
        for (int i = 0; i < 5; i++) {
            System.out.println((i + 1) + ". " + top5[i].resumen());
        }

        // PARTE D: Citas y enum
        System.out.println("\nPARTE D: CITAS");

        // 40 citas para los primeros 20 duenos
        Cita[] citas = new Cita[40];
        LocalDateTime fechaBase = LocalDateTime.now().plusDays(1).withHour(10).withMinute(0);

        for (int i = 0; i < 40; i++) {
            long idCita = i + 1;
            String motivo = "Consulta general " + (i + 1);
            int indiceDueno = i / 2; // 2 citas por dueno
            int indicePaciente = i; // Un paciente por cita
            LocalDateTime fechaCita = fechaBase.plusHours(i % 2); // 10:00 y 11:00

            citas[i] = new Cita(idCita, motivo, pacientes[indicePaciente], duenos[indiceDueno], fechaCita);
        }

        // Aplicar acciones segun condiciones
        for (int i = 0; i < 40; i++) {
            long idCita = citas[i].getId();

            if (idCita % 2 == 0) {
                // ID par: reagendar +1 dia
                LocalDateTime nuevaFecha = citas[i].getFechaHora().plusDays(1);
                citas[i].reAgendar(nuevaFecha);
            } else if (idCita % 3 == 0) {
                // ID multiplo de 3: cancelar
                citas[i].cancelar("no puede asistir");
            } else {
                // Las restantes: marcar atendida
                citas[i].marcarAtendida();
            }
        }

        // Resumen final de citas
        System.out.println("Resumen de todas las citas:");
        for (int i = 0; i < 40; i++) {
            System.out.println(citas[i].resumen() + " - " + citas[i].getEstado());
        }


    }
}