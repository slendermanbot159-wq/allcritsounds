# All Crit Sounds (Fabric 1.20.1)

Mod client-side: todos los golpes suenan como golpe crítico.

- Funciona en servidores (no hace falta instalarlo en el server).
- Tecla K (configurable): activa/desactiva.
- Config: config/allcritsounds.json
  - enabled, critParticles (partículas de crítico en tus golpes), toggleMessage
- Requiere Fabric API.

## Compilar
Java 17 y Gradle 8.x:
    gradle build
El jar queda en build/libs/allcritsounds-1.0.0.jar (no uses el -sources).
