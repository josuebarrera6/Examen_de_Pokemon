El sistema implementa batallas Pokémon clásicas en consola, donde el jugador puede elegir un Pokémon y enfrentarse contra otro. Cada Pokémon cuenta con puntos de vida (HP), ataques únicos y ventajas/desventajas por tipo (Agua, Fuego, Planta y Eléctrico).
El flujo de juego es sencillo: seleccionar ataque → aplicar daño → verificar estado del Pokémon → repetir hasta que uno sea derrotado.

explicación de diseño

pokemon → Contiene la clase abstracta base y las implementaciones de cada Pokémon.
attack → Define los ataques y el patrón Factory para crearlos de forma simple.
battle → Gestiona los eventos de combate, como registro de movimientos y resultados.
exceptions → Maneja casos especiales (ataques fallidos, opciones inválidas).
interfaces → Define reglas de cálculo de daño y tipos elementales.
