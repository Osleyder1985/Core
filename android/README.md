# Core para Android

Primera aplicación Android nativa del proyecto Core.

## Estado de esta entrega

- Aplicación Android con interfaz Compose.
- Pantalla de conversación y flujo inicial de entrevista.
- Configuración de compilación Gradle y tarea de GitHub Actions para producir un APK de depuración.
- La conversación de esta entrega es local y guionizada: todavía no consulta el corpus jurídico, no guarda expedientes de forma persistente y no genera documentos jurídicos.

## Requisitos de compilación

- JDK 17
- Android SDK 35
- Gradle compatible con Android Gradle Plugin 8.7.3

Desde esta carpeta:

```bash
gradle :app:assembleDebug
```

El APK se genera en `app/build/outputs/apk/debug/app-debug.apk`.

## Siguiente integración necesaria

1. Servicio backend seguro para Core; las claves de proveedores de IA nunca deben incluirse en la aplicación.
2. API de conversación con estado de entrevista y expediente.
3. Recuperación de legislación desde `knowledge_base/legislacion/cuba/mipymes_privadas/`.
4. Respuestas con referencias verificables a Gaceta, norma y artículo.
5. Persistencia protegida de expedientes y consentimiento/privacidad.
6. Generación documental y pruebas jurídicas antes de habilitar recomendaciones concluyentes.
