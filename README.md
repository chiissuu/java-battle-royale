# Battle Royale en Java

Proyecto final de **Programación Orientada a Objetos** de 2º de Ingeniería del Software (curso 2025-2026), hecho en grupo. Es un *Battle Royale* por turnos inspirado en los roles de Overwatch (tanque, DPS y support). El usuario configura su personaje en una ventana Swing y la partida se simula sola por turnos.

## Cómo funciona

1. **Configuración:** en la ventana se eligen el nombre, la clase (`TANQUE`, `DPS` o `SUPPORT`), el arma inicial (`MARTILLO`, `RIFLE` o `FRANCOTIRADOR`) y la dificultad.
2. **Rivales:** se cargan de [`personajes.txt`](ProyectoFinal/personajes.txt) y se reparten al azar.
3. **Partida:** en cada turno los personajes se mueven entre las 9 zonas del mapa (base atacante, calle principal, hotel, fábrica, puntos de control…). Si dos coinciden en una zona, pelean con ataques, habilidades, movimientos especiales, *ultimates* y curaciones, cada uno con su enfriamiento.
4. **Final:** la partida acaba cuando cae tu personaje, cuando no quedan rivales o al llegar a 100 turnos. Una ventana muestra si has ganado y cuántos enemigos has eliminado. El registro completo se guarda en `log_partida_<DIFICULTAD>.txt`.

| Dificultad | Personajes en partida | Armas | Curaciones |
| --- | --- | --- | --- |
| `FACIL` | 8 | Daño de nivel fácil | +2 sobre las de cada personaje |
| `MEDIO` | 12 | Daño de nivel medio | Las de cada personaje |
| `DIFICIL` | 15 | Daño de nivel difícil | −1 (mínimo 1) |

## Diseño

| Concepto | Dónde |
| --- | --- |
| Herencia y clases abstractas | `Personaje` → `Tanque`, `Dps` y `Support`; `Arma` → `ArmaCortaDistancia`, `ArmaMediaDistancia` y `ArmaLargaDistancia` |
| Interfaz y polimorfismo | `ArbolHabilidades`: habilidad, movimiento especial y *ultimate* distintos según el rol |
| Patrón *Factory* | `CreadorPersonaje`, `CreadorArma` y `CreadorCuracion`, según el tipo y la dificultad |
| Patrón *Singleton* | `Logs`: registro global, por zona y de eliminaciones, que se vuelca a un fichero |
| Enumerados | `Dificultad` y `Ubicaciones` (con `ordinal()` para indexar las zonas) |
| Ficheros | `LectorPersonajes` lee `personajes.txt`; `Logs` escribe el registro de la partida |
| Interfaz gráfica | `InterfazGrafica` (Swing); la partida corre en otro hilo para no bloquear la ventana |
| `Comparable` | `Arma`, para ordenar armas por nombre |

## Ejecutar

Hace falta Java 21 (o cualquier JDK reciente). Desde la raíz del repositorio, porque el juego busca `ProyectoFinal/personajes.txt` con una ruta relativa:

```bash
javac -encoding UTF-8 -d out ProyectoFinal/*.java
java -cp out ProyectoFinal.Main
```

## Cambios después de la entrega

La versión entregada está en el primer commit. Después de entregarlo hice estas mejoras:
- **Eliminaciones:** antes no se contaban (el resultado final siempre mostraba 0). Ahora `Personaje.atacar` suma la eliminación y la anota en los logs.
- **Vida negativa:** `recibirDaño` comprobaba el mínimo antes de restar el daño, así que la vida podía quedar negativa. Ahora resta primero y después limita a 0.
- **Logs:** las curaciones también se registran; `limpiarLogs` vacía también los logs por zona y de eliminaciones; y el límite de registros sube de 2.450 a 100.000 para que no se pierdan en partidas largas.
- **Encapsulación:** el array `ubicacionEliminada` de `GestorUbicaciones` pasa a ser privado.
- **Ruta de `personajes.txt`:** usa `/`, que funciona en cualquier sistema operativo.

## Autores

| Integrante | Parte |
| --- | --- |
| **Jesús León Romero Atienza** ([chiissuu](https://github.com/chiissuu)) | Armas y su creador, `GestorUbicaciones` y `Logs` |
| **Izan Cuervo Leiva** ([IzanCuervo](https://github.com/IzanCuervo)) | Personajes y roles, curaciones, sus creadores y la lectura de `personajes.txt` |
| **Álvaro Pérez Rey** y **Guillermo Pérez Rey** | `Partida`, `Main` e interfaz gráfica |

Proyecto académico sin ánimo de lucro. Overwatch es una marca de Blizzard Entertainment; los nombres de los personajes solo se usan como homenaje.
