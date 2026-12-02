package mx.edu.patrones;

import mx.edu.patrones.agentes.FlujoAgentico;
import mx.edu.patrones.agentes.FlujoAgenticoFactoryMethod;
import mx.edu.patrones.modelo.Solicitud;
import mx.edu.patrones.modelo.SolicitudUniversitaria;
import mx.edu.patrones.modelo.TipoSolicitud;

/** Punto de entrada para demostrar Builder y Factory Method en el caso universitario. */
public class Main {
    public static void main(String[] args) {
        // La primera demostración conserva el flujo existente basado en Builder.
        FlujoAgentico flujo = new FlujoAgentico();
        Solicitud solicitud = flujo.registrarSolicitud(
                "René Barragán",
                "Falla en equipo del laboratorio",
                "La computadora del laboratorio 2 no inicia el sistema operativo.",
                "Soporte técnico",
                "Alta",
                true
        );

        System.out.println("\n--- RESUMEN DE LA SOLICITUD ---");
        System.out.println(solicitud);

        // La segunda demostración deja que Factory Method elija el producto concreto.
        System.out.println("\n--- DEMOSTRACIÓN FACTORY METHOD ---");
        FlujoAgenticoFactoryMethod flujoFactoryMethod = new FlujoAgenticoFactoryMethod();
        SolicitudUniversitaria solicitudUniversitaria =
                flujoFactoryMethod.registrarSolicitud(
                        TipoSolicitud.ACCESO_PLATAFORMA,
                        "René Barragán",
                        "No puedo ingresar al portal de servicios escolares.");

        System.out.println("\n--- RESUMEN FACTORY METHOD ---");
        System.out.println(solicitudUniversitaria);
    }
}
