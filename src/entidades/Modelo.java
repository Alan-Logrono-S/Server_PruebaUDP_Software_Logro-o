package entidades;

import java.util.HashMap;
import java.util.Map;

public class Modelo {

    private final String[] preguntas = {
            "Pregunta 1: ¿Qué patrón de diseño asegura que solo exista una instancia de una clase?\nA) Factory\nB) Singleton\nC) Observer",
            "Pregunta 2: ¿Qué protocolo de capa de transporte no orienta a la conexión ni garantiza la entrega?\nA) TCP\nB) UDP\nC) HTTP",
            "Pregunta 3: En el patrón MVC, ¿qué capa se encarga de la lógica de negocio y acceso a datos?\nA) Modelo\nB) Vista\nC) Controlador"
    };
    private final String[] respuestasCorrectas = {"B", "B", "A"};


    private final Map<String, Integer> sesionesClientes;

    public Modelo() {
        sesionesClientes = new HashMap<>();
    }

    public String procesarSolicitud(String idCliente, String mensajeRecibido) {

        int indiceActual = sesionesClientes.getOrDefault(idCliente, 0);

        if (mensajeRecibido.equalsIgnoreCase("INICIAR")) {
            sesionesClientes.put(idCliente, 0);
            return "¡Bienvenido al Cuestionario!\n" + preguntas[0];
        }

        if (indiceActual < preguntas.length) {
            String respuestaCorrecta = respuestasCorrectas[indiceActual];
            String retroalimentacion;

            if (mensajeRecibido.equalsIgnoreCase(respuestaCorrecta)) {
                retroalimentacion = "¡CORRECTO!";
            } else {
                retroalimentacion = "INCORRECTO. La respuesta era: " + respuestaCorrecta;
            }

            indiceActual++;
            sesionesClientes.put(idCliente, indiceActual);

            if (indiceActual < preguntas.length) {
                return retroalimentacion + "\n\nSiguiente pregunta:\n" + preguntas[indiceActual];
            } else {

                sesionesClientes.remove(idCliente);
                return retroalimentacion + "\n\n¡Has finalizado el cuestionario! Envía 'INICIAR' para jugar de nuevo.";
            }
        }

        return "Comando no reconocido o cuestionario finalizado. Envía 'INICIAR' para comenzar.";
    }
}