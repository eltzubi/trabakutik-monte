# Trabakutik Monte

Navegador GPS pensado para monte/senderismo: mapa topográfico (MapLibre GL +
OpenTopoMap), carga de GPX, interfaz moderna. Proyecto nuevo y separado,
tanto del navegador original (`trabakutik-gps-pruebas`) como del motor de
navegación/indicaciones (`trabakutik-navegacion`, incluido aquí como
submódulo git en `vendor/trabakutik-navegacion`, reutilizado sin copiar ni
reescribir).

## Estado: Fase 1

Lo que ya funciona (ver el plan completo en el historial del proyecto):

- Mapa con estilo topográfico real (OpenTopoMap: curvas de nivel y relieve),
  sin necesitar cuenta ni clave de API.
- Cámara con inclinación (pitch) — la vista "3D" de hoy, sin relieve DEM real
  todavía (eso es la Fase 4, y necesita una clave de API de MapTiler).
- Posición GPS en vivo sobre el mapa (`LocationManager` del sistema, sin
  Google Play Services — mismo patrón que `trabakutik-navegacion`).
- Una traza de ejemplo (`app/src/main/assets/ejemplo.gpx`) dibujada sobre el
  mapa.
- Tema oscuro Compose con los primeros botones finos.

## Qué falta (hoja de ruta)

- Fase 2: cargar cualquier GPX propio (selector de archivo) y conectar el
  motor de guía ya probado (avisos de fuera-de-ruta/vuelta-a-ruta/llegada
  por voz y pitidos).
- Fase 3: HUD completo (velocidad, altitud, distancia, ETA, batería,
  próxima indicación).
- Fase 4: terreno 3D real y estilo topográfico vectorial — necesita una
  cuenta gratuita en MapTiler y su clave de API.
- Fase 5: descarga de mapas offline (para monte sin cobertura de datos).
- Fase 6: grabación de track propio, exportado a GPX.
- Fase 7: detección automática de cruces/bifurcaciones en un GPX cualquiera
  (investigación aparte, sin fecha).

## Compilar

Este entorno no tiene SDK de Android local: el APK se compila con la fábrica
de GitHub Actions (`.github/workflows/apk.yml`), que deja el `.apk` de
depuración como artefacto descargable en cada subida a `main`.

Para clonar con el submódulo del motor incluido:

```
git clone --recurse-submodules https://github.com/eltzubi/trabakutik-monte
```
