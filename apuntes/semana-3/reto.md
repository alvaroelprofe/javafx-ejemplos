# Reto semanal 3

[Repositorio del proyecto](https://github.com/alvaroelprofe/javafx-03-tournamentmanager)

## RETO SEMANAL 03 / ENUNCIADO


TournamentManager · Torneos
Organizar equipos en dos grupos de capacidad cuatro; cada equipo tiene identificador,
nombre y puntos. FXML, CSS y MVC obligatorios. Se proporciona vista y modelo.

Requisitos obligatorios
- 1. Crear y editar equipos, validar nombre no vacío y puntos no negativos.
- 2. Arrastrar equipos desde la lista sin asignar a grupos y entre grupos; rechazar grupos llenos.
- 3. Evitar duplicados y actualizar el modelo solamente cuando el destino es válido.
- 4. Mostrar clasificación TableView ordenable y filtrada por nombre.
- 5. Doble clic para editar, Supr para eliminar, Ctrl+C para copiar datos de la fila.
- 6. Menú contextual; FXML para distribución; CSS externo; lógica de negocio independiente.

Pruebas de aceptación
- El quinto equipo no entra en un grupo lleno.
- Un drop inválido conserva el equipo en su grupo.
- Editar puntos actualiza la clasificación; la búsqueda no elimina datos.
- Un equipo aparece en una sola lista.

Ampliaciones voluntarias
- Calendario todos contra todos, exportación CSV, temas.

Rúbrica sobre 10
- FXML/CSS y arquitectura 2
- Drag and drop 3
- Modelo y validación 2
- Tabla, filtro y atajos 2
- Pruebas y README 1
Entrega: repositorio Maven con README, controles, capturas propias y pruebas. La base incluye TODO
deliberados.
