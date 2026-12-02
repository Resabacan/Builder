package mx.edu.patrones;

import mx.edu.patrones.agentes.FlujoAgentico;
import mx.edu.patrones.constructor.ConstructorSolicitudUniversitaria;
import mx.edu.patrones.modelo.Solicitud;
import mx.edu.patrones.servicio.ValidadorSolicitudes;

/**
 * Pruebas automáticas sencillas sin dependencias externas.
 * Se ejecutan con java -ea para habilitar las aserciones.
 */
public class PruebasProyecto {
    public static void main(String[] args) {
        probarConstruccionCompleta();
        probarValoresPredeterminados();
        probarCamposObligatorios();
        probarFlujoAgentico();
        System.out.println("\nRESULTADO: 4 de 4 pruebas aprobadas.");
    }

    private static void probarConstruccionCompleta() {
        Solicitud solicitud = new ConstructorSolicitudUniversitaria()
                .establecerEstudiante("Ana López")
                .establecerTitulo("Acceso a plataforma")
                .establecerDescripcion("No puedo iniciar sesión.")
                .establecerTipo("Acceso")
                .establecerPrioridad("Alta")
                .marcarUrgente(true)
                .construir();

        assert solicitud.getEstudiante().equals("Ana López");
        assert solicitud.getPrioridad().equals("Alta");
        assert solicitud.esUrgente();
        System.out.println("[APROBADA] Construcción completa con Builder.");
    }

    private static void probarValoresPredeterminados() {
        Solicitud solicitud = new ConstructorSolicitudUniversitaria()
                .establecerEstudiante("Luis Pérez")
                .establecerTitulo("Solicitud general")
                .establecerDescripcion("Requiero orientación.")
                .construir();

        assert solicitud.getTipo().equals("Soporte técnico");
        assert solicitud.getPrioridad().equals("Media");
        assert !solicitud.esUrgente();
        System.out.println("[APROBADA] Valores predeterminados.");
    }

    private static void probarCamposObligatorios() {
        boolean excepcionEsperada = false;
        try {
            new ConstructorSolicitudUniversitaria()
                    .establecerEstudiante(" ")
                    .establecerTitulo("Sin datos")
                    .establecerDescripcion("Descripción")
                    .construir();
        } catch (IllegalStateException excepcion) {
            excepcionEsperada = true;
        }
        assert excepcionEsperada;
        System.out.println("[APROBADA] Validación de campos obligatorios.");
    }

    private static void probarFlujoAgentico() {
        FlujoAgentico flujo = new FlujoAgentico();
        Solicitud solicitud = flujo.registrarSolicitud(
                "María Ruiz", "Proyector sin señal", "El proyector no muestra imagen.",
                "Equipo audiovisual", "Media", false);
        assert new ValidadorSolicitudes().validar(solicitud);
        System.out.println("[APROBADA] Coordinación del flujo agéntico.");
    }
}
