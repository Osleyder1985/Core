# MVP Android de Core — versión 1

**Estado:** primera base de aplicación incorporada al repositorio; compilación automatizada pendiente de ejecutar.

## Objetivo

Disponer primero de una aplicación nativa Android para que los usuarios interactúen con el Asesor Jurídico de Core desde el teléfono.

## Alcance de la primera entrega

- Aplicación Android nativa con Kotlin y Jetpack Compose.
- Interfaz de chat.
- Entrevista inicial por etapas: actividad económica, ubicación, socios, empleo y estado del proyecto.
- Aviso visible de que el prototipo aún no realiza análisis jurídico automático.

## Límites deliberados

Esta entrega no se debe confundir con el asesor jurídico completo. Aún no incluye backend, modelo de IA, recuperación documental, almacenamiento persistente, autenticación, sincronización ni generación jurídica validada. No se incorporan claves secretas en el cliente Android.

## Arquitectura objetivo

**Android → API segura de Core → orquestador → recuperación del corpus jurídico → verificación de fuentes → respuesta y expediente.**

El corpus debe conservar trazabilidad hasta la Gaceta Oficial, norma, artículo y versión. Si no existe respaldo documental suficiente, el servicio debe abstenerse de presentar una conclusión.

## Hitos siguientes

1. Compilar el APK de depuración en CI y corregir cualquier error.
2. Probar instalación y conversación en un dispositivo Android real.
3. Implementar backend seguro y contrato API.
4. Conectar la entrevista al expediente persistente.
5. Conectar recuperación del corpus y citas jurídicas.
6. Añadir autenticación, protección de datos, exportación documental y pruebas funcionales/jurídicas.
7. Distribuir una versión piloto privada para pruebas.

## Criterio para declarar el asesor operativo

No declarar el asesor completo hasta que una conversación real atraviese el backend, consulte documentos del corpus, cite fuentes correctas, gestione datos del expediente y supere el protocolo de pruebas jurídicas de Core.
