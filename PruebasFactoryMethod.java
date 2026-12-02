package mx.edu.patrones;

import mx.edu.patrones.agentes.AgenteSeleccionadorFabrica;
import mx.edu.patrones.agentes.FlujoAgenticoFactoryMethod;
import mx.edu.patrones.fabrica.FabricaAccesoPlataforma;
import mx.edu.patrones.fabrica.FabricaEquipoAudiovisual;
import mx.edu.patrones.fabrica.FabricaSolicitud;
import mx.edu.patrones.fabrica.FabricaSoporteTecnico;
import mx.edu.patrones.modelo.SolicitudAccesoPlataforma;
import mx.edu.patrones.modelo.SolicitudEquipoAudiovisual;
import mx.edu.patrones.modelo.SolicitudSoporteTecnico;
import mx.edu.patrones.modelo.SolicitudUniversitaria;
import mx.edu.patrones.modelo.TipoSolicitud;

/**
 * Pruebas ejecutables del patrón Factory Method y su flujo agéntico.
 */
public class PruebasFactoryMethod {
    /** Ejecuta las pruebas y reporta errores mediante aserciones habilitadas. */
    public static void main(String[] args) {
        probarSeleccionDeFabricaYProducto();
        probarRegistroEnElFlujoAgentico();
        probarRechazoDeDatosInvalidos();
        probarRechazoDeCategoriaNula();
        System.out.println("\nRESULTADO: 4 de 4 pruebas Factory Method aprobadas.");
    }

    /** Comprueba que cada categoría utilice su creador y producto concretos. */
    private static void probarSeleccionDeFabricaYProducto() {
        AgenteSeleccionadorFabrica selector = new AgenteSeleccionadorFabrica();

        FabricaSolicitud fabricaSoporte = selector.seleccionar(TipoSolicitud.SOPORTE_TECNICO);
        FabricaSolicitud fabricaAcceso = selector.seleccionar(TipoSolicitud.ACCESO_PLATAFORMA);
        FabricaSolicitud fabricaAudiovisual = selector.seleccionar(TipoSolicitud.EQUIPO_AUDIOVISUAL);

        assert fabricaSoporte instanceof FabricaSoporteTecnico;
        assert fabricaAcceso instanceof FabricaAccesoPlataforma;
        assert fabricaAudiovisual instanceof FabricaEquipoAudiovisual;
        SolicitudUniversitaria soporte =
                fabricaSoporte.crearSolicitud("Ana", "Equipo sin conexión");
        SolicitudUniversitaria acceso =
                fabricaAcceso.crearSolicitud("Luis", "No puedo ingresar");
        SolicitudUniversitaria audiovisual =
                fabricaAudiovisual.crearSolicitud("Marta", "Solicito un proyector");

        assert soporte instanceof SolicitudSoporteTecnico;
        assert soporte.getAreaResponsable().equals("Tecnologías de información");
        assert acceso instanceof SolicitudAccesoPlataforma;
        assert acceso.getAreaResponsable().equals("Administración de cuentas académicas");
        assert audiovisual instanceof SolicitudEquipoAudiovisual;
        assert audiovisual.getAreaResponsable().equals("Servicios audiovisuales");
        System.out.println("[APROBADA] Enrutamiento a fábricas y productos concretos.");
    }

    /** Verifica los datos específicos y el registro completo del caso de uso. */
    private static void probarRegistroEnElFlujoAgentico() {
        FlujoAgenticoFactoryMethod flujo = new FlujoAgenticoFactoryMethod();
        SolicitudUniversitaria solicitud = flujo.registrarSolicitud(
                TipoSolicitud.EQUIPO_AUDIOVISUAL,
                "María Ruiz",
                "Necesito un proyector para el salón 12.");

        assert solicitud instanceof SolicitudEquipoAudiovisual;
        assert solicitud.getSolicitante().equals("María Ruiz");
        assert solicitud.getAreaResponsable().equals("Servicios audiovisuales");
        assert solicitud.obtenerIndicaciones().contains("salón");
        System.out.println("[APROBADA] Coordinación del flujo Factory Method.");
    }

    /** Comprueba que el flujo no registre productos con datos obligatorios vacíos. */
    private static void probarRechazoDeDatosInvalidos() {
        boolean excepcionEsperada = false;
        try {
            new FlujoAgenticoFactoryMethod().registrarSolicitud(
                    TipoSolicitud.SOPORTE_TECNICO, " ", "Falla reportada");
        } catch (IllegalArgumentException excepcion) {
            excepcionEsperada = true;
        }
        assert excepcionEsperada;
        System.out.println("[APROBADA] Rechazo de datos obligatorios vacíos.");
    }

    /** Comprueba que una categoría ausente no se interprete como una fábrica válida. */
    private static void probarRechazoDeCategoriaNula() {
        boolean excepcionEsperada = false;
        try {
            new AgenteSeleccionadorFabrica().seleccionar(null);
        } catch (NullPointerException excepcion) {
            excepcionEsperada = true;
        }
        assert excepcionEsperada;
        System.out.println("[APROBADA] Rechazo de categoría nula.");
    }
}
