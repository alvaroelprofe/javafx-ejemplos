# Sesión 15 · Recursos y distribución

[Proyecto ejecutable](../../ejemplos-individuales/15-distribucion/README.md) · [Código original](../../src/main/java/es/dam/fx/Demo15.java)

## SESIÓN 15 / SEMANA 5 / 2 HORAS


Recursos, módulos y distribución
Demo15.java · recursos empaquetados · Hito: entrega y demostración


Recursos dentro del JAR
FXML, CSS, imágenes y textos se colocan en src/main/resources. No usar rutas absolutas del
ordenador del profesor. getResource devuelve URL; getResourceAsStream devuelve un flujo
que puede existir dentro de un JAR, sin ser un archivo real del sistema. Cerrar el flujo con
try-with-resources.

### 55. Leer un recurso

[Ver fragmento independiente](../../mini-ejemplos/55.md)

```java
try (InputStream in = getClass().getResourceAsStream("release.txt")) {
    if (in == null) throw new IOException("Recurso ausente");
    String text = new String(in.readAllBytes(), StandardCharsets.UTF_8);
}
```

Los datos editables del usuario no se guardan dentro del JAR. FileChooser permite elegir un
archivo externo. Separar recursos estáticos y estado persistente.

JAR, runtime e instalador
mvn package genera el JAR, pero no necesariamente contiene todas las dependencias y
librerías nativas de JavaFX. Una aplicación modular puede generar una imagen runtime con
jlink. jpackage construye una imagen de aplicación o un instalador dependiente del sistema
operativo y arquitectura. No prometer que un instalador de Linux se ejecutará en Windows.

### 56. Declaración modular básica

[Ver fragmento independiente](../../mini-ejemplos/56.md)

```java
module es.dam.fx {
    requires javafx.controls;
    requires javafx.fxml;
    exports es.dam.fx;
    opens es.dam.fx to javafx.fxml;
}
```

Para migrar, crear module-info.java, ajustar mainClass a es.dam.fx/es.dam.fx.Launcher y
revisar pruebas y dependencias. El proyecto entregado es no modular; no añadir esta
declaración sin adaptar el POM.

---

## SESIÓN 15 / APLICACIÓN PRÁCTICA


Empaquetado y entrega final
### 57. Ejemplo de empaquetado no modular

[Ver fragmento independiente](../../mini-ejemplos/57.md)

```bash
mvn clean package
mvn dependency:copy-dependencies -DoutputDirectory=target/app
# Copiar el JAR de target a target/app.
jpackage --type app-image --input target/app \
  --main-jar javafx-ejemplos-1.0.jar \
  --main-class es.dam.fx.Boot --name JavaFXDemos
```

Boot es una clase de entrada que no hereda de Application y delega en Launcher. Se incluye
en el repositorio de demostraciones. Ejecutar en el sistema destino con JDK 21, probar los
recursos y revisar dependencias nativas. La ruta de distribución está documentada, no
verificada gráficamente en este entorno.

### 58. Compilación y entrega

[Ver fragmento independiente](../../mini-ejemplos/58.md)

```bash
mvn -B clean verify
git status
git add .
git commit -m "Entrega final JavaFX"
```

El workflow de GitHub Actions compila y ejecuta pruebas de modelo. No garantiza que la
interfaz sea usable ni que jpackage funcione en todas las plataformas. No incluir target,
credenciales ni datos personales en Git.

Práctica guiada y comprobación
- Guardar el estado del almacén, modificarlo y recuperarlo. Probar un archivo malformado.
- Documentar controles, limitaciones, instrucciones y capturas reales en README.
- Demostración final: teclado, ratón, pedidos, pausa, colisiones, persistencia. Explicar una
   decisión de arquitectura y mostrar pruebas.

Errores habituales y criterio docente
No exigir a todos que generen un instalador nativo durante las dos últimas horas si faltan
herramientas del sistema. Evaluar primero una ejecución Maven reproducible. Javadoc para
API pública y métodos no triviales; README para cómo ejecutar, controles y decisiones.
