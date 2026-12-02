# Arena Gaming
## Sistema de gestión de torneos de videojuegos

### 1. Descripción del proyecto

Arena Gaming es un sistema desarrollado en Java para administrar torneos de videojuegos. Permite registrar jugadores y equipos, gestionar videojuegos y torneos, inscribir participantes, crear partidas, registrar resultados y consultar tablas de posiciones.

El proyecto fue desarrollado como trabajo final de Programación II, aplicando conceptos de programación orientada a objetos.

### 2. Tecnologías utilizadas

- Lenguaje: Java.
- Entorno de desarrollo: IntelliJ IDEA.
- Persistencia: archivos de texto.
- Bibliotecas: Java estándar, sin dependencias externas.

### 3. Organización del proyecto

El código está dividido en paquetes para separar responsabilidades:

- `modelo`: contiene las clases que representan las entidades y reglas del sistema.
- `gestor`: contiene `SistemaTorneos`, encargado de administrar las operaciones principales.
- `consola`: contiene el menú y la clase principal `Main`.
- `persistencia`: contiene `RepositorioArchivo`, responsable de guardar y cargar participantes.
- `datos`: contiene los archivos de información utilizados por el sistema.

### 4. Programación orientada a objetos

#### Herencia

Se utiliza la clase abstracta `Participante` como base para `Jugador` y `Equipo`, ya que ambos son tipos de participantes de un torneo y comparten atributos y comportamientos.

También se utiliza la clase abstracta `Partida` como base para `PartidaGrupal` y `PartidaEliminatoria`, porque ambas representan partidas, pero aplican reglas diferentes para los resultados.

Las clases derivadas utilizan `super()` para inicializar los atributos heredados y agregan sus propios comportamientos o características.

#### Polimorfismo

El sistema utiliza polimorfismo mediante referencias de tipo `Participante`, que permiten trabajar con jugadores y equipos de manera general.

También utiliza referencias de tipo `Partida` para manejar partidas grupales y eliminatorias, aplicando sus implementaciones específicas de cálculo de puntos y reglas de empate.

Los métodos `toString()` están sobrescritos para representar la información de los objetos.

#### Interfaces

La interfaz `Resumible` define el método `generarResumen()`. Es implementada por `Jugador` y `Torneo`.

El sistema utiliza objetos mediante referencias del tipo `Resumible` para generar sus resúmenes, sin depender de la clase concreta.

### 5. Funcionalidades principales

El sistema permite:

- Registrar jugadores y equipos.
- Agregar jugadores a equipos.
- Listar participantes y generar reportes.
- Buscar participantes por identificador.
- Registrar videojuegos con modalidad individual o por equipos.
- Crear y listar torneos.
- Inscribir participantes en torneos.
- Consultar los inscriptos.
- Crear partidas grupales y eliminatorias.
- Registrar resultados y actualizar estadísticas.
- Consultar tablas de posiciones.
- Guardar y recuperar participantes mediante archivos de texto.

### 6. Persistencia de datos

La persistencia se realiza mediante la clase `RepositorioArchivo`, que guarda y carga los participantes registrados en archivos de texto dentro de la carpeta `datos`.

Al iniciar el programa se recuperan los participantes guardados y se cargan datos de prueba para facilitar la utilización y demostración del sistema.

Actualmente, la persistencia en archivos está implementada para los participantes. Los torneos, las partidas y sus resultados no se guardan de forma permanente.

### 7. Compilación y ejecución

#### Desde IntelliJ IDEA

1. Abrir el proyecto Arena Gaming.
2. Ubicar `Main.java` dentro del paquete `consola`.
3. Ejecutar el método `main`.
4. Utilizar las opciones del menú.

#### Desde Windows PowerShell

Abrir la terminal en la carpeta raíz del proyecto y ejecutar:

**Compilar:**

```powershell
$files = Get-ChildItem -Recurse src -Filter *.java | ForEach-Object { $_.FullName }
javac -d out $files
```

**Ejecutar:**

```powershell
java -cp out consola.Main
```

Se necesita tener instalado el JDK de Java y configurado el comando `javac` en el sistema.

### 8. Trazabilidad de requisitos

La siguiente tabla relaciona los requisitos de la consigna con su implementación en Arena Gaming.

| Requisito | Implementación |
|---|---|
| RM-01 | El proyecto utiliza Java estándar, sin bibliotecas externas. |
| RM-02 | Se desarrollaron más de seis clases de dominio, entre ellas `Participante`, `Jugador`, `Equipo`, `Partida`, `Torneo`, `Videojuego`, `Inscripcion`, `Premio` y `Estadistica`. |
| RM-03 | Separación de responsabilidades mediante los paquetes `modelo`, `gestor` y `consola`. |
| RM-04 | Las clases del modelo contienen la lógica del dominio y no interactúan directamente con el teclado ni imprimen mensajes por consola. |
| RM-05 | La clase `consola.Main` inicia el sistema y delega la interacción en `Consola`. |
| RM-06 | Los atributos de las clases del dominio tienen visibilidad privada. |
| RM-07 | Se implementaron getters y setters cuando corresponde para acceder y modificar atributos. |
| RM-08 | Se validan datos y estados antes de realizar operaciones, utilizando excepciones cuando corresponde. |
| RM-09 | Se utilizan métodos con responsabilidades específicas, como `agregarJugador()`, `inscribirParticipante()`, `registrarResultado()` y `asignarPremio()`. |
| RM-10 | `Participante` tiene constructores sobrecargados y utiliza `this()` para reutilizar la inicialización. |
| RM-11 | Se utilizan colecciones para representar relaciones entre objetos, como los integrantes de un equipo y las inscripciones, partidas y premios de un torneo. |
| RM-12 | Se establecen asociaciones entre las entidades, por ejemplo, entre `Inscripcion` y `Participante`, y entre `Partida` y sus participantes. |
| RM-13 | Existe colaboración entre objetos: `Torneo` utiliza `Videojuego`, `Participante`, `Partida` y `Premio` para realizar sus operaciones. |
| RM-14 | Se implementan clases abstractas con subclases concretas: `Participante`, `Jugador`, `Equipo`, `Partida`, `PartidaGrupal` y `PartidaEliminatoria`. |
| RM-15 | Las relaciones de herencia representan relaciones reales de tipo «es un»: un jugador es un participante y una partida grupal es una partida. |
| RM-16 | Los constructores de las clases derivadas utilizan `super()` para inicializar la clase base. |
| RM-17 | Las subclases incorporan características propias, como `nickname` y `edad` en `Jugador`, e integrantes en `Equipo`. |
| RM-18 | Se sobrescribe `toString()` mediante `@Override` para representar los objetos del dominio. |
| RM-19 | La clase abstracta `Partida` define métodos abstractos que implementan de manera diferente `PartidaGrupal` y `PartidaEliminatoria`. |
| RM-20 | Se utilizan colecciones de referencias de clases abstractas, como `ArrayList<Partida>`, para trabajar con distintos tipos de partidas. |
| RM-21 | La interfaz `Resumible` es implementada por `Jugador` y `Torneo`, y se utiliza mediante referencias de tipo `Resumible`. |
| RM-22 | Se utiliza `instanceof` y conversión de tipos en operaciones que necesitan distinguir entre jugadores y equipos, como la validación de participantes según la modalidad del videojuego. |
| RM-23 | La clase `Consola` utiliza `Scanner` y un menú repetitivo para permitir la interacción con el usuario. |
| RM-24 | Se implementan operaciones de registro de jugadores y equipos, listados, búsquedas, inscripciones, registro de resultados y reportes. |
| RM-25 | El método `precargarDatosPrueba()` incorpora jugadores, equipos, videojuegos, torneos y partidas para facilitar las pruebas. |
| RM-26 | Se validan entradas numéricas y datos ingresados, y se controlan errores mediante excepciones y mensajes informativos. |
| RM-27 | Se respetan las convenciones de nomenclatura de Java para clases, métodos, atributos y paquetes. |
| RM-28 | Se incorporaron comentarios Javadoc en las clases y métodos principales del dominio. |
| RM-29 | Se separan responsabilidades y se reutilizan métodos para evitar duplicaciones innecesarias de lógica. |

### 9. Uso de inteligencia artificial

Se utilizó ChatGPT como herramienta de apoyo durante el desarrollo del proyecto para resolver dudas de programación, comprender conceptos de programación orientada a objetos, revisar errores y mejorar la organización del código.

La implementación, las pruebas y las decisiones finales del proyecto fueron realizadas y verificadas por el estudiante.

### 10. Autor

**Estudiante:** [Gabriel Morales, Martin Boglioli, Alan Lopez]  
**Materia:** Programación II  
**Proyecto:** Arena Gaming  
**Lenguaje:** Java