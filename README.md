# Ribera Live HD 0.5.0 (experimental)

Proyecto Android completo para emitir desde la WOLFANG GA200 por Wi-Fi a YouTube mediante datos móviles.
Incluye los dos logos del centro y la carrera, previsualización, controles de emisión y reconexión automática RTMPS.
Esta versión incorpora dos perfiles de petición RTSP sin escalar ni inventar píxeles: Estable (720 × 400 solicitada, idéntica a v0.4) y HD experimental (1280 × 720 solicitada). La resolución real se obtiene del SPS H.264 que devuelve la cámara y se muestra en «Recibida». La cámara puede ignorar las dimensiones solicitadas; por ejemplo, el SPS de la prueba de la GA200 en v0.4 indicaba 640 × 360.

La aplicación se instala como **Ribera Live HD**, con identificador independiente `es.ribera.live.hd`, para conservar la app original en el móvil. Detén la sesión y cierra una app antes de abrir la otra. Nunca abras dos sesiones RTSP simultáneas. No se modifica la v0.4.

## Prueba de resolución y estabilización

1. Con la cámara desconectada, activa el modo Vídeo normal (por ejemplo 1080p 30 fps) y la estabilización de imagen en sus ajustes. La EIS no se controla desde Ribera Live y no se sabe si está presente en el flujo RTSP; compara la imagen Wi-Fi con EIS activada y desactivada, sin moverte sobre la bicicleta durante las pruebas.
2. En la nueva app, conecta la Wi-Fi de la GA200 y elige Estable. Pulsa Ver cámara y anota «Recibida»; comprueba los logos y la fluidez.
3. Pulsa Detener sesión y espera a que se cierre. Selecciona HD experimental y pulsa Ver cámara. Si aparece «Recibida: 1280 × 720», la señal RTSP tiene dimensiones HD; no garantiza más detalle óptico. No se realiza reescalado artificial.
4. Si HD no da imagen, devuelve otra resolución o aumenta mucho las pérdidas, detén la sesión y vuelve a Estable. Si se queda bloqueada la cámara, apágala y enciéndela antes de otro intento. No se fuerza un cambio de resolución durante una sesión ni se reintenta automáticamente el RTSP.
5. Si HD funciona, prueba una emisión privada, con y sin logos si hiciera falta, durante 20–30 minutos y verifica resolución, fluidez, pérdidas RTP, temperatura y reconexión. Cambia a Estable si no es fiable.

Se conservan los mismos valores Q=50 y BR=5000000 en la petición, así como la política de bitrate del codificador anterior (1,4 Mbit/s para anchos de hasta 640 y 2,5 Mbit/s para mayores). No se ha modificado la reconexión RTMPS, transporte, logos ni audio.

## Instalación en GitHub sin Android Studio

1. NO borres el repositorio anterior: consérvalo como respaldo.
2. Crea un repositorio nuevo, por ejemplo RiberaLive-v05-HD, preferiblemente privado. Marca la opción de añadir un README.
3. Extrae el ZIP en una carpeta de Windows. Abre esa carpeta en el Explorador de archivos.
4. En GitHub, en la raíz del nuevo repositorio, selecciona Add file > Upload files.
   Arrastra los archivos y carpetas que están DENTRO de la carpeta extraída. No arrastres el ZIP ni la carpeta contenedora.
   Arrastra cada carpeta como carpeta, no los archivos Java sueltos. Pulsa Commit changes.
5. Comprueba que tienes una única carpeta app y que los archivos build.gradle, settings.gradle y gradle.properties
   están directamente en la página principal del repositorio. La carpeta tests contiene pruebas opcionales.
6. Comprueba que existe .github/workflows/build.yml. Si no se subió, crea ese archivo exacto con Add file > Create new file
   y copia dentro el contenido del build.yml del ZIP (está en .github/workflows).
7. En Actions, abre Compilar Ribera Live. La compilación se inicia automáticamente tras un push a main o master.
   Si no, elige Run workflow. Cuando termine en verde, descarga RiberaLive-v0.5.0-HD-debug desde Artifacts.
   Descomprime el artefacto y encontrarás app-debug.apk.
8. En el móvil, instala el APK y comprueba que aparece «HD experimental · 1280 × 720» en Conexión de cámara.
   La app experimental tiene un identificador distinto y puede instalarse junto a la original. No desinstales la v0.4.

Estructura esperada (en la raíz):

    .github/workflows/build.yml
    app/build.gradle
    app/src/main/AndroidManifest.xml
    app/src/main/java/es/ribera/live/...
    app/src/main/res/...
    tests/...
    build.gradle
    settings.gradle
    gradle.properties
    README.md
    build-windows.ps1

No hace falta una carpeta RiberaLive adicional. No se debe cambiar el workflow.
El archivo build.gradle de la raíz declara el plugin Android 8.5.2; app/build.gradle declara la versión 0.5.0.

## Prueba antes de la carrera

- Conecta manualmente el Wi-Fi de la GA200, acepta mantenerlo aunque no tenga Internet y cierra iSmart DV2 y cualquier VPN.
- Abre Ribera Live, autoriza permisos y prueba Ver cámara. Verifica los logos y que los fotogramas avanzan.
- Activa los datos móviles, configura una emisión privada en YouTube Studio, copia su URL RTMPS y clave en el teléfono,
  y selecciona Emitir a YouTube. No compartas la clave ni la subas a GitHub.
- Si Studio recibe la señal, comprueba los logos y el audio. Si requiere iniciar el directo allí, hazlo.
- Mantén Wi-Fi conectado y desactiva únicamente los datos móviles durante 15 segundos; vuelve a activarlos.
  La aplicación debe conservar la imagen local si el Wi-Fi permanece conectado e intentar recuperar el envío a YouTube.
- Verifica si vuelve la imagen en YouTube Studio y si aumenta el contador de reconexiones.
- Prueba durante 20-30 minutos, con la pantalla apagada y con una prueba de cobertura en condiciones similares a la carrera,
  sin manipular el móvil mientras se pedalea. Comprueba el botón Detener durante una reconexión.
- Conserva el APK anterior como respaldo.

## Límites

- La v0.5 HD aún debe compilarse mediante GitHub Actions y probarse en el móvil con la cámara real. El usuario ha emitido correctamente a YouTube con logos con una versión anterior.
- La recuperación automática usa reintentos de 2, 4, 8 y 15 segundos durante unos cinco minutos.
  No reinicia automáticamente la cámara si falla su conexión RTSP, dado el bloqueo observado anteriormente.
  Si el servidor rechaza la publicación expresamente, se detiene. Si YouTube ha dado por terminada la emisión,
  puede ser necesario comenzar otra.
- El modo con logos recodifica vídeo y consume batería. El modo sin logos conserva el H.264 original.
  El audio es AAC silencioso o micrófono del móvil, no de la cámara. No se almacena vídeo.
- Se conserva el acceso directo a la GA200 por RTSP, sin la aplicación iSmart DV2.
  Si Android desconecta el Wi-Fi de la cámara, la app no puede garantizar mantenerlo.
- Comprueba que se dispone de las autorizaciones del centro para emitir imágenes de alumnado.

## Pruebas Java reproducibles

Con JDK 17 o superior:

```sh
mkdir -p out
javac -d out app/src/main/java/es/ribera/live/core/*.java tests/*.java
java -cp out es.ribera.live.core.CoreTest
java -cp out es.ribera.live.core.ControlStateTest
java -cp out es.ribera.live.core.ReconnectTest
java -cp out es.ribera.live.core.CameraResolutionTest
```

La versión 0.4 pasó las pruebas de núcleo, controles, política de reconexión y fotogramas clave, y una prueba RTMP local
con dos receptores FFmpeg (desconexión de la primera sesión y recepción de 60 fotogramas H.264 desde un nuevo IDR).
La compilación Android completa de v0.5, la recepción real a 720p y la recuperación real con YouTube sobre datos móviles aún están pendientes de validar.
