# Proyecto de Patrones Agénticos — Builder y Factory Method

## Descripción
Aplicación de consola en Java 17 que aplica los patrones creacionales **Builder**
y **Factory Method** al registro de solicitudes universitarias de soporte,
acceso a plataformas y equipo audiovisual.

El flujo Builder ensambla una solicitud configurable paso a paso. El flujo
Factory Method selecciona una fábrica concreta de acuerdo con la categoría,
crea el producto universitario, lo valida y presenta indicaciones específicas.
Los agentes son componentes deterministas locales; no se conecta una IA ni
servicios externos.

## Requisitos
- JDK 17 o superior.
- Terminal (PowerShell, CMD, Bash) o IDE compatible con Java.

## Ejecutar en Windows
Desde la carpeta raíz del proyecto:

```powershell
.\scripts\ejecutar.ps1
```

## Ejecutar en Linux/macOS
```bash
chmod +x scripts/ejecutar.sh
./scripts/ejecutar.sh
```

## Ejecutar manualmente
```bash
mkdir -p salida
javac -encoding UTF-8 -d salida (Get-ChildItem -Recurse src/main/java -Filter *.java).FullName
java -cp salida mx.edu.patrones.Main
```
En PowerShell. Para compilar en Bash:
```bash
mkdir -p salida
find src/main/java -name "*.java" -print0 | xargs -0 javac -encoding UTF-8 -d salida
java -cp salida mx.edu.patrones.Main
```

## Pruebas
```bash
# Windows PowerShell
.\scripts\probar.ps1

# Linux/macOS
chmod +x scripts/probar.sh
./scripts/probar.sh
```
Las pruebas usan `assert`; los scripts ejecutan Java con `-ea`. Se comprueban
Builder (construcción, valores predeterminados, campos obligatorios y flujo) y
Factory Method (selección de fábrica y producto, registro, validación y tipo nulo).

## Estructura de carpetas
```text
ProyectoPatronesAgenticos_Builder/
├── README.md
├── .gitignore
├── src/
│   ├── main/java/mx/edu/patrones/
│   │   ├── Main.java
│   │   ├── agentes/
│   │   │   ├── FlujoAgentico.java
│   │   │   ├── FlujoAgenticoFactoryMethod.java
│   │   │   ├── AgenteSeleccionadorFabrica.java
│   │   │   ├── AgenteValidadorSolicitudesUniversitarias.java
│   │   │   └── AgenteNotificadorSolicitudesUniversitarias.java
│   │   ├── constructor/
│   │   │   ├── ConstructorSolicitud.java
│   │   │   └── ConstructorSolicitudUniversitaria.java
│   │   ├── fabrica/
│   │   │   ├── FabricaSolicitud.java
│   │   │   ├── FabricaSoporteTecnico.java
│   │   │   ├── FabricaAccesoPlataforma.java
│   │   │   └── FabricaEquipoAudiovisual.java
│   │   ├── modelo/
│   │   │   ├── Solicitud.java
│   │   │   ├── SolicitudUniversitaria.java
│   │   │   ├── SolicitudUniversitariaBase.java
│   │   │   ├── TipoSolicitud.java
│   │   │   ├── SolicitudSoporteTecnico.java
│   │   │   ├── SolicitudAccesoPlataforma.java
│   │   │   └── SolicitudEquipoAudiovisual.java
│   │   └── servicio/
│   │       ├── ValidadorSolicitudes.java
│   │       └── ServicioNotificaciones.java
│   └── test/java/mx/edu/patrones/
│       ├── PruebasProyecto.java
│       └── PruebasFactoryMethod.java
├── documentacion/
│   ├── DOCUMENTACION_TECNICA.md
│   ├── UML_CLASES.mmd
│   ├── UML_SECUENCIA.mmd
│   ├── UML_FACTORY_METHOD.mmd
│   ├── UML_SECUENCIA_FACTORY_METHOD.mmd
│   ├── infografia_builder.png
│   └── infografia_factory_method.svg
└── scripts/
    ├── ejecutar.ps1
    ├── probar.ps1
    ├── ejecutar.sh
    └── probar.sh
```

## Cómo se aplica Builder
`ConstructorSolicitud` declara los pasos; `ConstructorSolicitudUniversitaria`
los implementa; `Solicitud` es el producto; `FlujoAgentico` utiliza el Builder
sin conocer los detalles internos de construcción. Los métodos encadenables
permiten indicar únicamente los datos necesarios y conservar valores por defecto.

## Cómo se aplica Factory Method
`FabricaSolicitud` declara el método `crearSolicitud`. Las fábricas concretas
(`FabricaSoporteTecnico`, `FabricaAccesoPlataforma` y
`FabricaEquipoAudiovisual`) crean sus productos correspondientes, todos
expuestos mediante `SolicitudUniversitaria`. El coordinador utiliza el selector
de fábricas, valida el producto y notifica el área e indicaciones específicas.

## Flujos agénticos
### Builder
1. El coordinador recibe los datos del estudiante.
2. El constructor concreto ensambla la solicitud paso a paso.
3. El agente validador verifica los campos requeridos.
4. El agente notificador simula el aviso de registro.
5. El coordinador devuelve el objeto final.

### Factory Method
1. El coordinador recibe la categoría, el solicitante y la descripción.
2. El agente seleccionador obtiene la fábrica concreta para esa categoría.
3. La fábrica crea una solicitud especializada mediante Factory Method.
4. El agente validador verifica el producto antes de continuar.
5. El agente notificador presenta el área responsable y las indicaciones.

## Documentación
Consulta [la documentación técnica](documentacion/DOCUMENTACION_TECNICA.md)
para los participantes, reglas y pruebas. Los diagramas Mermaid de clases y
secuencia se encuentran en `documentacion/`; la infografía de Factory Method
está disponible en [SVG](documentacion/infografia_factory_method.svg).

## Autoría y alcance
Proyecto académico demostrativo. Los datos se mantienen en memoria y la
notificación se imprime en consola; no existe persistencia en base de datos.
