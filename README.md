# Axiom Studio Menu (Minecraft 1.21.1 + Fabric)

Mod de menú navideño para el servidor axiomsafio.mcsh.gg.

Incluye:
- Menú principal con fondo de aldea nevada, título candy azul con nieve, regalo, banner AXIOM STUDIO, gato y logo alado.
- Botones JUGAR, OPCIONES, SALIR (imágenes) y CRÉDITOS (esquina inferior derecha).
- Menú de créditos con panel de madera, nieve y luces navideñas.
- Música "Deck the Halls" en bucle mientras estás en el menú principal.
- Pantalla de carga al abrir Minecraft (árbol de Navidad).
- Pantalla "Loading terrain..." al entrar a un servidor (árbol de Navidad).
- Agrega el servidor axiomsafio.mcsh.gg a la lista de multijugador.

## Compilar en GitHub (sin instalar nada)
1. Sube esta carpeta a un repositorio de GitHub.
2. Ve a la pestaña **Actions** y entra a **Build mod**.
3. Cuando termine (aprox. 3-5 min), abre la ejecución y descarga el artefacto **axiomsafio-menu-jar**: ahí está el `.jar`.

## Compilar en tu PC
1. Instala Java 21 y ten conexión a internet.
2. En la carpeta del proyecto ejecuta: `./gradlew build` (en Windows: `gradlew.bat build`).
3. El mod queda en `build/libs/axiomsafio-menu-1.0.0.jar`.
4. Ponlo en la carpeta `mods` de tu instancia de Fabric 1.21.1 junto con Fabric API.

## Notas
- Las imágenes están en `src/main/resources/assets/axiomsafio/textures/gui/`.
- Las posiciones de los elementos están en `MenuLayout.java` (espacio virtual 1152x648).
- Si la pantalla de carga de vanilla no se reemplaza bien en tu versión, revisa los mixins en `axiomsafio_menu.mixins.json`.
