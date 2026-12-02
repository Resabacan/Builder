# Documentación técnica: Builder y Factory Method

## 1. Objetivo
Aplicar los patrones creacionales Builder y Factory Method en el caso de uso
universitario de registrar y enrutar solicitudes de soporte, acceso a plataformas
y equipo audiovisual.

## 2. Caso de uso
Una persona de la comunidad universitaria reporta una falla o necesidad. El
sistema enruta la solicitud al área correspondiente, construye un producto
especializado, lo valida y muestra confirmación e indicaciones.

## 3. Patrón Builder
Builder es un patrón creacional que permite construir objetos complejos paso a
paso. El mismo proceso puede producir objetos con distintas configuraciones.

### Participantes en esta implementación
- **Producto:** `Solicitud`, objeto final e inmutable.
- **Builder:** `ConstructorSolicitud`, define las operaciones de construcción.
- **Concrete Builder:** `ConstructorSolicitudUniversitaria`, implementa los pasos.
- **Director/orquestador:** `FlujoAgentico`, organiza el orden de trabajo. No es
  un Director GoF separado, sino el coordinador del caso de uso.
- **Agentes auxiliares:** `ValidadorSolicitudes` y `ServicioNotificaciones`.

El problema que resuelve es la creación de una solicitud configurable sin
recurrir a un constructor largo con numerosos parámetros.

## 4. Patrón Factory Method
Factory Method declara un método de creación en un creador abstracto y deja que
los creadores concretos decidan qué clase de producto instanciar.

### Participantes en esta implementación
- **Producto:** `SolicitudUniversitaria`, contrato común de las solicitudes.
- **Productos concretos:** `SolicitudSoporteTecnico`,
  `SolicitudAccesoPlataforma` y `SolicitudEquipoAudiovisual`.
- **Creador:** `FabricaSolicitud`, declara `crearSolicitud`.
- **Creadores concretos:** `FabricaSoporteTecnico`,
  `FabricaAccesoPlataforma` y `FabricaEquipoAudiovisual`.
- **Cliente/orquestador:** `FlujoAgenticoFactoryMethod`, que trabaja con la
  abstracción `FabricaSolicitud`.
- **Agentes auxiliares:** `AgenteSeleccionadorFabrica`,
  `AgenteValidadorSolicitudesUniversitarias` y
  `AgenteNotificadorSolicitudesUniversitarias`.

### Productos y reglas de enrutamiento
| Categoría | Producto | Área responsable | Prioridad inicial |
|---|---|---|---|
| `SOPORTE_TECNICO` | `SolicitudSoporteTecnico` | Tecnologías de información | Alta |
| `ACCESO_PLATAFORMA` | `SolicitudAccesoPlataforma` | Administración de cuentas académicas | Media |
| `EQUIPO_AUDIOVISUAL` | `SolicitudEquipoAudiovisual` | Servicios audiovisuales | Media |

El solicitante, la descripción, la categoría, el área y la prioridad deben
contener datos. Una categoría nula se rechaza; una solicitud inválida no se
notifica.

## 5. Flujo agéntico
El término agéntico se utiliza aquí para describir componentes especializados
que colaboran bajo un coordinador. Cada agente tiene una responsabilidad única.
La ejecución es determinista y local; no se afirma que exista autonomía basada
en IA, aprendizaje automático ni comunicación con servicios externos.

### Secuencia Factory Method
1. El selector mapea la categoría a una fábrica concreta.
2. El coordinador invoca `crearSolicitud` sobre la abstracción de fábrica.
3. La fábrica devuelve el producto concreto bajo la interfaz común.
4. El agente validador permite o rechaza continuar.
5. El notificador muestra el área asignada y las instrucciones específicas.

## 6. Pruebas
`PruebasProyecto` y `PruebasFactoryMethod` son ejecutables sin dependencias
externas. Los scripts de prueba compilan todo el código y ejecutan ambas clases
con aserciones activadas.

Las pruebas Factory Method comprueban selección de creadores y productos
concretos, el resultado del flujo, rechazo de datos vacíos y rechazo de una
categoría nula.

## 7. Diagramas e infografía
- `UML_CLASES.mmd` y `UML_SECUENCIA.mmd`: diagramas de Builder.
- `UML_FACTORY_METHOD.mmd`: clases y relaciones del flujo Factory Method.
- `UML_SECUENCIA_FACTORY_METHOD.mmd`: mensajes del caso de uso Factory Method.
- `infografia_builder.png`: síntesis visual de Builder.
- `infografia_factory_method.svg`: definición conceptual, estructura y ejemplo
  universitario de Factory Method.

## 8. Limitaciones y mejoras futuras
- Los datos no se guardan en una base de datos.
- La notificación es una simulación en consola.
- Se podrían añadir identificadores, fechas, estados, persistencia y una interfaz.
- Se podrían incorporar agentes inteligentes si el alcance del proyecto lo requiere.
