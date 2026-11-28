# JavaFXMavenDemo

**Guía n.° 2.1.4 – Proyecto JavaFX con Maven en IntelliJ IDEA**
DSY1102 – Desarrollo Orientado a Objetos
Alumno: Alejandro Elia

---

## 1. Nombre del proyecto

`JavaFXMavenDemo` (groupId `cl.duoc`, artifactId `javafx-maven-demo`, paquete `cl.duoc.javafxmavendemo`).

- Lenguaje: Java
- Build system: Maven
- JDK: 21
- JavaFX: 21.0.2 (`javafx-controls` y `javafx-fxml`)

## 2. Objetivo de los pasos realizados

| Paso | Objetivo | Dónde está en el repo |
|------|----------|-----------------------|
| 1–2 | Crear el proyecto JavaFX con Maven y elegir las librerías `javafx-controls` y `javafx-fxml` | Todo el proyecto |
| 3 | Respetar la estructura estándar de Maven | `src/main/java`, `src/main/resources`, `pom.xml` |
| 4 | Configurar dependencias y el `javafx-maven-plugin` | `pom.xml` |
| 5 | Crear la primera escena (Label + Button dentro de un VBox) | `HelloApplication.java` |
| 6 | Ejecutar la aplicación | `mvn clean javafx:run` o botón Run de IntelliJ |
| 7 | Mostrar el ciclo de vida `init()` → `start()` → `stop()` | `HelloApplication.java` (mensajes en consola) |
| 8 (opcional) | Escena descrita en FXML + controlador | `hello-view.fxml`, `HelloController.java`, `FxmlApplication.java` |

## 3. Estructura del proyecto

```
JavaFXMavenDemo/
├── pom.xml
└── src/main/
    ├── java/module-info.java       ← módulo: requires javafx.controls / javafx.fxml
    ├── java/cl/duoc/javafxmavendemo/
    │   ├── HelloApplication.java   ← escena principal + ciclo de vida
    │   ├── FxmlApplication.java    ← versión con FXML (opcional)
    │   └── HelloController.java    ← controlador del FXML
    └── resources/cl/duoc/javafxmavendemo/
        └── hello-view.fxml         ← descripción de la escena
```

| Elemento | Ubicación | Función |
|----------|-----------|---------|
| Clase principal | `src/main/java` | Punto de entrada de la aplicación JavaFX |
| Recursos | `src/main/resources` | Archivos FXML, CSS, imágenes |
| `pom.xml` | Raíz | Dependencias, plugins y datos del proyecto |
| Dependencias JavaFX | `pom.xml` | Controles, escenas y demás APIs de JavaFX |

## 4. Cómo ejecutar

Desde IntelliJ IDEA: abrir `HelloApplication.java` y presionar el ícono verde **Run**.

Desde terminal con Maven:

```bash
mvn clean javafx:run          # escena principal (pasos 5 y 7)
mvn clean javafx:run@fxml     # versión con FXML (paso 8)
```

## 5. Captura / evidencia del resultado

Ejecutado desde IntelliJ IDEA 2026.3 con JDK 21 (botón **Run** sobre `HelloApplication`).

**Ventana al iniciar** (Stage con la Scene: Label + Button dentro de un VBox):

![Ventana inicial](evidencias/01_ventana_inicial.jpg)

**Después de hacer clic en el botón** (el evento cambia el texto del Label):

![Click en el botón](evidencias/02_click_boton.jpg)

**Consola al cerrar la ventana** (ciclo de vida completo: constructor → `init()` → `start()` → `stop()`, *exit code 0*):

![Ciclo de vida en consola](evidencias/03_ciclo_de_vida_consola.jpg)

## 6. Código principal utilizado

```java
@Override
public void start(Stage primaryStage) {
    Label titulo = new Label("Hola JavaFX con Maven");
    Button boton = new Button("Haz clic aquí");
    boton.setOnAction(e -> titulo.setText("La escena está funcionando"));

    VBox root = new VBox(15, titulo, boton);
    root.setAlignment(Pos.CENTER);

    Scene scene = new Scene(root, 500, 300);
    primaryStage.setTitle("Mi primer proyecto JavaFX");
    primaryStage.setScene(scene);
    primaryStage.show();
}
```

Resultado esperado: una ventana de 500×300 titulada "Mi primer proyecto JavaFX" con el texto "Hola JavaFX con Maven" y un botón. Al hacer clic, el texto cambia a "La escena está funcionando".

Salida esperada en consola al abrir y cerrar la ventana:

```
constructor: se crea la instancia de la aplicación
init(): preparación previa a la interfaz
start(): se crea y muestra la interfaz
stop(): liberación de recursos antes del cierre
```

## 7. Explicación de los conceptos aplicados

**Maven.** Es la herramienta que administra el proyecto. En `pom.xml` se declaran la versión del JDK, las dependencias de JavaFX (que Maven descarga solo) y el `javafx-maven-plugin`, que permite ejecutar la app con `mvn javafx:run`. Así el proyecto funciona igual en cualquier equipo sin agregar librerías a mano.

**Stage, Scene y nodos.**
- **Stage:** la ventana. JavaFX entrega el `primaryStage` en `start()`.
- **Scene:** el contenido de la ventana; contiene el árbol de nodos.
- **Nodos:** los elementos visuales (`Label`, `Button`, `VBox`…).
- **Relación:** un Stage muestra una Scene, y la Scene contiene nodos organizados en un árbol (aquí, `VBox` es la raíz y contiene el `Label` y el `Button`).

**Ciclo de vida.**

| Método | Cuándo se ejecuta | Uso |
|--------|-------------------|-----|
| constructor | Al crear la instancia | Se llama automáticamente desde `launch()` |
| `init()` | Antes de mostrar la interfaz | Inicializar datos o recursos (no debe crear la ventana) |
| `start(Stage)` | Cuando la app inicia visualmente | Crear la escena, configurar y mostrar la ventana |
| `stop()` | Antes del cierre definitivo | Liberar recursos, cerrar conexiones, guardar datos |

**FXML (opcional).** El archivo `hello-view.fxml` describe la escena; el controlador `HelloController` define el comportamiento. El `fx:controller` del FXML apunta a la clase controladora y el `fx:id="welcomeText"` coincide con el atributo `@FXML private Label welcomeText`. El archivo puede abrirse en IntelliJ con la pestaña **Scene Builder**.

## 8. Observaciones o dificultades

- La versión de JavaFX (21.0.2) debe ser compatible con el JDK (21); si se usa JDK 17 se puede bajar `javafx.version` a 17.x.
- **Error encontrado:** al ejecutar por primera vez desde IntelliJ apareció *"faltan los componentes de JavaFX runtime y son necesarios para ejecutar esta aplicación"*. (captura: `evidencias/00_error_sin_module_info.jpg`). Ocurre cuando la clase principal extiende `Application` y el proyecto no es modular. **Solución:** agregar `src/main/java/module-info.java` (que declara `requires javafx.controls` y `javafx.fxml`) y, como ahora se usan módulos, poner el `mainClass` del `pom.xml` con el nombre del módulo: `cl.duoc.javafxmavendemo/cl.duoc.javafxmavendemo.HelloApplication`.
- `module-info.java` incluye `opens cl.duoc.javafxmavendemo to javafx.fxml` para que el FXML pueda acceder al controlador.
- El FXML se ubica en `src/main/resources` dentro del mismo paquete que la clase, para que `getResource("hello-view.fxml")` lo encuentre.
- Si Maven no descarga las dependencias, actualizar el proyecto desde la ventana Maven de IntelliJ (Reload All Maven Projects).

## Referencias

- JetBrains – Create a new JavaFX project: https://www.jetbrains.com/help/idea/javafx.html
- JetBrains – Configure JavaFX Scene Builder: https://www.jetbrains.com/help/idea/opening-fxml-files-in-javafx-scene-builder.html
- OpenJFX – Application lifecycle: https://openjfx.io/javadoc/21/javafx.graphics/javafx/application/Application.html
- OpenJFX – Run HelloWorld using Maven: https://openjfx.io/openjfx-docs/maven
