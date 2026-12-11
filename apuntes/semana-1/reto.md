# Reto semanal 1

[Repositorio del proyecto](https://github.com/alvaroelprofe/javafx-01-roomdesigner)

## RETO SEMANAL 01 / ENUNCIADO


RoomDesigner · Editor de planos
Construir una habitación rectangular y colocar muebles mediante selección, arrastre y
teclado. Partir del modelo y una superficie fija de 720 × 430 unidades; no se exige
persistencia.

Requisitos obligatorios
- 1. Crear mesas, sillas, sofás y armarios con geometría y color diferenciados.
- 2. Seleccionar por clic y añadir/quitar de la selección con Ctrl. Clic en el fondo deselecciona.
- 3. Arrastrar el conjunto seleccionado sin saltos, manteniendo todos los muebles dentro de la
   habitación.
- 4. Flechas: desplazar 5 unidades; Shift+flechas: 20; Supr: eliminar; R: girar 90 grados.
- 5. Ctrl+D: duplicar con desplazamiento, conservando límites.
- 6. Doble clic: editar el nombre del mueble; menú contextual para eliminar.
- 7. Mostrar coordenadas y número de elementos seleccionados; respetar el foco al escribir.

Pruebas de aceptación
- Arrastrar desde una esquina no produce saltos.
- Seleccionar dos muebles y moverlos como grupo; no atraviesan la pared.
- Rotar un mueble junto al borde mantiene su huella dentro.
- Editar un nombre con Supr no borra el mueble.

Ampliaciones voluntarias
- Ajuste a cuadrícula, deshacer/rehacer, selección con rectángulo.

Rúbrica sobre 10
- Modelo y límites 2
- Eventos de ratón 3
- Eventos de teclado y foco 2
- Selección múltiple y duplicación 2
- Usabilidad y README 1
Entrega: repositorio Maven con README, controles, capturas propias y pruebas. La base incluye TODO
deliberados.
