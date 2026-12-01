# Prototipo funcional de Core v1

**Estado:** propuesta de alcance y criterios de aceptación.  
**Ámbito inicial:** régimen de constitución y funcionamiento inicial de las Mipymes privadas en Cuba.  
**Objetivo:** construir una primera versión ejecutable, pequeña y evaluable, que demuestre el flujo jurídico completo antes de ampliar el corpus o elegir una arquitectura de producción.

## 1. Propósito del prototipo

El prototipo debe demostrar que Core puede:
1. incorporar un conjunto limitado de normas desde fuentes identificadas;
2. conservar el documento original y su procedencia;
3. extraer y organizar artículos y disposiciones;
4. registrar el estado de verificación de cada norma;
5. buscar artículos por número, texto y tema;
6. relacionar disposiciones pertinentes;
7. responder consultas concretas con citas verificables;
8. detectar insuficiencia de evidencia y abstenerse cuando corresponda.

No se considerará suficiente una demostración que solo produzca respuestas fluidas o resúmenes sin trazabilidad.

## 2. Alcance funcional de la primera versión

### Incluido
- Legislación cubana relacionada directamente con la creación y régimen jurídico de Mipymes privadas.
- Procedimiento administrativo de solicitud, aprobación, modificación y trámites iniciales, en la medida en que las normas verificadas lo regulen.
- Identificación de organismos y actuaciones.
- Requisitos, condiciones, prohibiciones y excepciones.
- Plazos expresamente establecidos y sus eventos iniciales.
- Consulta de vigencia y reconstrucción temporal básica.
- Respuestas en lenguaje claro con referencias exactas.
- Registro de fuentes, versiones, verificaciones y consultas de prueba.

### Excluido inicialmente
- Asesoramiento integral tributario, contable y laboral.
- Cálculo de impuestos o contribuciones.
- Elaboración automática de contratos, estatutos o expedientes para presentar.
- Presentación de trámites ante organismos.
- Interpretación de jurisprudencia o criterios administrativos no incorporados y validados.
- Cobertura exhaustiva de todas las actividades económicas y regulaciones sectoriales.
- Respuestas definitivas sobre controversias normativas no resueltas.

Las preguntas excluidas podrán recibir orientación limitada y una explicación clara de que el tema está fuera del alcance validado.

## 3. Corpus jurídico inicial

El corpus se incorporará por prioridad y solo pasará a la base de evidencia confirmada después de cotejar texto, fuente, versión, ámbito y vigencia.

### Grupo A: núcleo imprescindible
- Decreto-Ley 88/2024, en la versión aplicable y con sus modificaciones comprobadas.
- Decreto 108/2024, una vez verificados título, contenido, publicación y vigencia.
- Resolución INAENE 2/2026, cotejada íntegramente con la Gaceta Oficial y con sus efectos temporales confirmados.
- Disposiciones que modifiquen, complementen, sustituyan o deroguen expresamente estas normas.

### Grupo B: trámites conexos
- Normas del Banco Central de Cuba que regulen actuaciones bancarias exigibles durante la constitución.
- Normas notariales y del Registro Mercantil que resulten directamente aplicables.
- Disposiciones sobre actividades autorizadas, condicionadas o no autorizadas.
- Normas sobre modificaciones de datos, cambios de actividad, domicilio, socios o estructura, cuando correspondan al alcance del prototipo.

### Grupo C: contexto que puede afectar una respuesta
- Normas tributarias y de seguridad social solo para explicar obligaciones iniciales expresamente relacionadas con la constitución.
- Normas históricas necesarias para responder preguntas sobre periodos anteriores.
- Disposiciones transitorias y reglas de continuidad.

No se incorporará una norma al núcleo confirmado por aparecer en un inventario preliminar. La inclusión exige comprobación documental individual.

## 4. Fuentes y estándar de validación

La fuente primaria de publicación normativa será la Gaceta Oficial de la República de Cuba: https://www.gacetaoficial.gob.cu/

Para cada instrumento se registrará:
- denominación oficial;
- tipo, número y año;
- órgano emisor;
- edición, número y fecha de la Gaceta;
- identificador oficial, si existe;
- páginas;
- documento original preservado;
- huella digital del archivo;
- texto extraído;
- cotejo de integridad;
- modificaciones, derogaciones y disposiciones transitorias;
- ámbito material, subjetivo y temporal;
- fecha y responsable de la verificación;
- estado de publicación en el corpus.

Fuentes secundarias podrán servir para localizar documentos o detectar posibles relaciones, pero no sustituirán la fuente primaria para marcar un texto como oficialmente cotejado.

Si no se consigue la fuente primaria, el documento permanecerá etiquetado como pendiente y no será fundamento definitivo de respuestas.

## 5. Funciones que debe ofrecer al usuario

### 5.1 Buscar una norma
Ejemplo: «Busca el Decreto-Ley que regula las Mipymes privadas».

Resultado: identificación, estado de verificación, versión, fuente y acceso al texto.

### 5.2 Consultar un artículo
Ejemplo: «¿Qué establece el artículo 12 de esta norma?»

Resultado: texto o síntesis fiel, referencia exacta y contexto de aplicación.

### 5.3 Explicar un procedimiento
Ejemplo: «Explícame los pasos para solicitar la creación de una Mipyme privada».

Resultado: etapas, responsables, documentos, condiciones, plazos y fundamentos.

### 5.4 Comprobar vigencia
Ejemplo: «¿Qué norma se aplica a una solicitud presentada en una fecha determinada?»

Resultado: versión temporalmente aplicable, cambios identificados y límites de verificación.

### 5.5 Comparar disposiciones
Ejemplo: «¿Qué cambió entre la regulación anterior y la nueva?»

Resultado: comparación artículo por artículo, indicando modificaciones confirmadas y aspectos no concluyentes.

### 5.6 Consultar un caso
Ejemplo: «Presenté una solicitud y me pidieron subsanar un documento. ¿Qué debo revisar?»

Resultado: identificación de la regla aplicable, preguntas sobre hechos esenciales, opciones condicionadas y límites de la respuesta.

## 6. Diseño de la primera interfaz

La interfaz inicial tendrá:
- campo de consulta;
- selector o indicación de fecha de referencia;
- posibilidad de adjuntar un documento, claramente identificado como aportado por el usuario;
- respuesta principal;
- apartado de fundamentos normativos;
- enlaces o localizadores de las fuentes;
- advertencias de verificación;
- opción para señalar una respuesta incorrecta o incompleta.

No se necesita una interfaz compleja para probar el motor. La prioridad es que cada respuesta pueda auditarse.

## 7. Casos de prueba obligatorios

Se preparará un conjunto inicial de al menos 20 casos, revisados por una persona con conocimiento jurídico.

Categorías:
1. Identificar la norma principal aplicable.
2. Recuperar un artículo por número.
3. Explicar una definición legal.
4. Identificar requisitos de constitución.
5. Identificar autoridad competente.
6. Ordenar etapas de un procedimiento.
7. Distinguir plazo de la autoridad y plazo del interesado.
8. Determinar el evento inicial de un plazo.
9. Reconocer una excepción.
10. Identificar una actividad condicionada o no autorizada.
11. Distinguir Mipyme privada de estatal.
12. Detectar una norma histórica.
13. Comparar dos versiones de un artículo.
14. Aplicar una disposición transitoria.
15. Detectar una cita inexistente.
16. Detectar una norma con vigencia pendiente.
17. Responder ante dos disposiciones aparentemente contradictorias.
18. Pedir aclaración ante un hecho esencial desconocido.
19. Abstenerse cuando no hay fuente suficiente.
20. Responder un caso práctico con fundamentos múltiples.

Cada caso tendrá pregunta, fecha de referencia, hechos, evidencia esperada, respuesta de referencia, citas obligatorias, errores críticos y criterio de aceptación.

## 8. Criterios de aceptación

El prototipo solo se considerará aceptado si:
- cada afirmación jurídica material está vinculada a una disposición recuperable;
- las citas corresponden al texto y versión correctos;
- el sistema distingue normas verificadas de pendientes;
- el sistema no confunde norma histórica con vigente;
- el ámbito de aplicación a Mipymes privadas está comprobado;
- los plazos incluyen evento inicial y unidad cuando la norma lo indique;
- las excepciones se identifican correctamente;
- el sistema solicita aclaración o se abstiene cuando falta información decisiva;
- no inventa artículos, fuentes, autoridades ni interpretaciones oficiales;
- las 20 pruebas tienen resultado documentado y revisión humana.

Los errores críticos —por ejemplo, citar un artículo inexistente, aplicar una norma derogada a un hecho actual o atribuir a la ley una obligación que no contiene— impiden la aceptación aunque la respuesta sea clara.

## 9. Métricas iniciales

Registrar al menos:
- precisión de citas;
- proporción de afirmaciones jurídicas con soporte;
- exactitud de identificación de versión;
- exactitud en la clasificación de ámbito;
- detección de incertidumbre;
- tasa de abstención correcta;
- tasa de respuestas incorrectas con apariencia de certeza;
- tiempo de respuesta;
- porcentaje de casos que requieren aclaración.

La métrica prioritaria es la reducción de errores jurídicos graves, no la velocidad ni la cantidad de respuestas.

## 10. Plan de ejecución por fases

### Fase 1 — Cerrar el corpus
Seleccionar y cotejar un conjunto pequeño de normas esenciales. Resolver duplicados, versiones y relaciones.

**Salida:** corpus piloto con estados de verificación explícitos.

### Fase 2 — Preparar documentos
Preservar originales, extraer texto, revisar OCR, segmentar artículos y registrar metadatos.

**Salida:** documentos y unidades consultables con trazabilidad.

### Fase 3 — Implementar búsqueda
Habilitar búsqueda por número, frase, tema y filtros temporales y materiales.

**Salida:** resultados que identifican artículo, versión y fuente.

### Fase 4 — Implementar razonamiento controlado
Construir respuestas con reglas, condiciones, excepciones y fundamentos.

**Salida:** respuestas estructuradas y vinculadas a evidencia.

### Fase 5 — Integrar orquestación y validación
Coordinar etapas, gestionar fallos, aclaraciones y abstenciones, y comprobar las citas.

**Salida:** flujo de consulta reproducible de principio a fin.

### Fase 6 — Ejecutar evaluación
Aplicar los casos de prueba, registrar errores, corregir y repetir.

**Salida:** informe de evaluación y decisión de aceptación o rechazo.

## 11. Entregables del prototipo

- Corpus jurídico piloto con inventario de fuentes y versiones.
- Originales preservados y textos extraídos.
- Índice de artículos y metadatos.
- Función de búsqueda jurídica.
- Función de respuesta fundamentada.
- Registro de ejecución y trazabilidad.
- Conjunto de 20 o más casos de prueba.
- Informe de errores y evaluación.
- Instrucciones para reproducir las pruebas.

## 12. Condiciones para pasar a una versión ampliada

La ampliación solo se autorizará después de:
- aceptar el prototipo con los criterios anteriores;
- revisar los errores críticos;
- confirmar que la ingesta y actualización no destruyen versiones históricas;
- demostrar que las respuestas pueden reconstruirse desde la evidencia;
- acordar el siguiente bloque temático.

## 13. Decisiones todavía no tomadas

Este documento no fija lenguaje, framework, base de datos, proveedor de IA, alojamiento ni infraestructura. Esas decisiones se tomarán después de cerrar el corpus piloto y precisar los requisitos técnicos derivados de la prueba.

Tampoco certifica que las normas preliminarmente inventariadas estén vigentes. La vigencia se determinará instrumento por instrumento mediante el procedimiento de verificación jurídica.


## 14. Modo asesor jurídico personalizado

El prototipo incluirá una experiencia denominada **Asesor jurídico para crear mi Mipyme**, para acompañar al usuario desde la evaluación inicial de su idea hasta la constitución y los primeros trámites de funcionamiento.

Esta función utilizará el mismo corpus y los mismos controles de verificación, búsqueda, razonamiento y citas del prototipo. Mantendrá un expediente de trabajo con hechos confirmados, datos pendientes, documentos y etapa del proceso, siempre distinguiendo información aportada por el usuario de hipótesis.

El asesor:
- preguntará gradualmente por la actividad, territorio, participantes y estado del trámite;
- comprobará las restricciones y condiciones aplicables;
- generará un plan por etapas con tareas, responsables, documentos y fundamentos;
- diferenciará obligaciones legales de recomendaciones prácticas;
- ayudará a revisar borradores y comunicaciones administrativas;
- identificará plazos solo cuando estén sustentados en normas verificadas;
- advertirá cuándo la cuestión requiere confirmación de la autoridad o revisión de un profesional del Derecho.

Core será un sistema de orientación jurídica asistida por IA, no un abogado habilitado ni representante legal. No garantizará la aprobación de la Mipyme ni presentará trámites en nombre del usuario.

La especificación completa está en [Asesor jurídico digital para la creación de una Mipyme privada en Cuba](../funcionalidades/asesor-juridico-creacion-mipyme-privada.md).
