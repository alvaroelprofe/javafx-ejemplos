# Reto semanal 5

[Repositorio del proyecto](https://github.com/alvaroelprofe/javafx-05-warehousesimulator)

## RETO SEMANAL 05 / ENUNCIADO


WarehouseSimulator · Almacén
automatizado
Simular un almacén cuadriculado de 14×9 celdas, con robots, obstáculos y pedidos. Se
proporciona un modelo funcional de movimientos y almacenamiento. No se exige A*: el
robot sigue una ruta horizontal/vertical y espera si está bloqueado.

Requisitos obligatorios
- 1. FXML y CSS; componente RobotView reutilizable con propiedades de posición y selección.
- 2. Colocar/quitar estanterías con ratón, sin ocupar robots ni destinos de carga.
- 3. Seleccionar robot con clic; flechas/WASD para moverlo manualmente.
- 4. Clic en celda vacía asigna destino; animar cada movimiento válido con Timeline.
- 5. Impedir colisiones con bordes, obstáculos y otros robots.
- 6. Crear pedidos de transporte a un destino, asignarlos y contabilizar finalizados.
- 7. Escape pausa; slider cambia velocidad; mostrar estadísticas mediante binding.
- 8. Guardar y recuperar estado en archivo; validar antes de reemplazar.
- 9. Pruebas de modelo; README y procedimiento de empaquetado.

Pruebas de aceptación
- Dos robots no ocupan la misma celda.
- No se puede colocar un obstáculo bajo un robot.
- Pausar detiene la simulación automática.
- Un pedido finaliza una sola vez cuando se alcanza el destino.
- Un guardado y carga mantiene robots, destinos, obstáculos y contadores.

Ampliaciones voluntarias
- A* o BFS, varios pedidos en cola, drag and drop de mercancías, TestFX.

Rúbrica sobre 10
- Modelo y colisiones 2
- Teclado/ratón 2
- Componentes y animación 2
- Pedidos, binding y pausa 2
- FXML, archivos, pruebas y README 2
Entrega: repositorio Maven con README, controles, capturas propias y pruebas. La base incluye TODO
deliberados.
