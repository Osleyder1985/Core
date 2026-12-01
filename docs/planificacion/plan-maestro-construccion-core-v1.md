# Plan maestro de construcción de Core — versión 1

**Estado:** plan de ejecución propuesto. Ordena el trabajo desde el diseño documentado hasta un piloto controlado. No supone que exista software implementado, equipo asignado, presupuesto aprobado ni corpus jurídico validado.

## 1. Propósito

Convertir los documentos funcionales y jurídicos de Core en un programa de construcción verificable, con entregables, dependencias, prioridades, criterios de aceptación y puertas de decisión.

El plan se centra inicialmente en el régimen de constitución y funcionamiento inicial de las Mipymes privadas en Cuba. La ampliación a otras materias debe depender de la calidad del primer corpus y de los resultados del piloto.

## 2. Reglas de ejecución

1. No comenzar una fase si no se han satisfecho sus condiciones de entrada.
2. No considerar un documento de diseño como una funcionalidad implementada.
3. No publicar conclusiones jurídicas basadas en textos que no hayan alcanzado el nivel de verificación requerido.
4. No automatizar cálculos de plazos sin regla, hecho inicial y método de cómputo comprobados.
5. No generar documentos finales con datos críticos ausentes o no conciliados.
6. Mantener pruebas de regresión para cada error jurídico o funcional detectado.
7. Registrar decisiones, cambios de alcance, riesgos y responsables.
8. Priorizar seguridad, privacidad y trazabilidad desde el primer prototipo, no como etapa final.
9. No elegir tecnologías por moda: comparar opciones contra requisitos, coste, mantenimiento, seguridad y capacidad del equipo.
10. Cada fase termina con una revisión y una decisión explícita: continuar, corregir, limitar o detener.

## 3. Resultado final previsto

Un piloto controlado de Core que permita:
- consultar un corpus jurídico cubano delimitado y con estado de verificación visible;
- recuperar artículos y versiones pertinentes a una fecha;
- responder consultas acotadas con citas verificables y abstención segura;
- abrir un expediente ficticio o autorizado para acompañar la creación de una Mipyme privada;
- recopilar y validar datos con procedencia;
- analizar actividades económicas dentro del alcance documental verificado;
- generar borradores documentales trazables;
- organizar tareas y plazos solo donde la regla de cómputo esté validada;
- auditar operaciones y proteger expedientes;
- medir calidad mediante el protocolo de pruebas.

El piloto no sustituye autoridades, notarios, bancos, registros, profesionales habilitados ni sistemas oficiales.

## 4. Fases de construcción

### Fase 0 — Gobierno y cierre del diseño

**Objetivo:** convertir los diseños existentes en una línea base controlada.

**Entregables**
- inventario de documentos de diseño y sus versiones;
- mapa de requisitos y trazabilidad requisito-componente-prueba;
- registro de decisiones pendientes;
- alcance explícito del piloto y exclusiones;
- responsables de revisión jurídica, producto, seguridad y tecnología;
- política de cambios y control de versiones.

**Criterios de aceptación**
- cada función del piloto tiene un documento de diseño de referencia;
- cada requisito crítico tiene al menos una prueba asociada;
- los conflictos entre documentos se registran y resuelven;
- se distinguen decisiones aprobadas, propuestas y pendientes.

**Puerta G0:** no iniciar construcción técnica sin alcance, responsables y línea base aprobados.

### Fase 1 — Corpus jurídico piloto y verificación

**Prioridad:** máxima.

**Objetivo:** establecer un conjunto pequeño pero confiable de normas esenciales sobre creación y funcionamiento inicial de Mipymes privadas.

**Trabajo**
1. seleccionar instrumentos esenciales del corpus piloto;
2. localizar las publicaciones en la Gaceta Oficial;
3. descargar y preservar originales;
4. registrar GOC, edición, número, fecha, páginas y hash;
5. cotejar texto íntegro, anexos y disposiciones finales;
6. reconstruir modificaciones, derogaciones, vigencia y reglas transitorias;
7. resolver discrepancias y documentar incertidumbres;
8. aprobar casos de referencia jurídicos.

**Entregables**
- corpus piloto con fichas de fuente;
- originales preservados y hashes;
- texto extraído y cotejado;
- cronología normativa;
- matriz de relaciones;
- registro de incertidumbres y fuentes pendientes;
- primer conjunto de pruebas jurídicas gold standard revisado por especialistas.

**Criterios de aceptación**
- ningún instrumento crítico se marca como verificado sin cotejo;
- todas las unidades usadas por pruebas críticas tienen referencia al original;
- las versiones temporales pueden distinguirse;
- las dudas no resueltas están visibles y excluidas de respuestas concluyentes.

**Puerta G1:** sin corpus mínimo verificado no se habilita asesoramiento jurídico automatizado sobre el procedimiento.

### Fase 2 — Modelo de información y repositorio

**Objetivo:** implementar el modelo aprobado para instrumentos, unidades, versiones, relaciones, fuentes y verificaciones.

**Trabajo**
- definir identificadores estables;
- almacenar originales, metadatos, unidades y relaciones;
- mantener historial de versiones sin sobrescritura;
- registrar estados y niveles de verificación;
- enlazar citas a artículo, apartado, página y archivo;
- crear controles de integridad y respaldo.

**Entregables**
- repositorio jurídico funcional;
- esquema de datos y diccionario técnico;
- importación de corpus piloto;
- consulta de historial y trazabilidad;
- procedimiento de respaldo y recuperación.

**Criterios de aceptación**
- una unidad normativa se rastrea hasta el archivo original;
- una reforma crea versión nueva y conserva la anterior;
- los metadatos obligatorios se validan;
- las relaciones no verificadas aparecen como candidatas, no como hechos.

**Puerta G2:** no habilitar búsqueda o razonamiento sobre datos que no puedan rastrearse.

### Fase 3 — Ingesta documental controlada

**Objetivo:** automatizar parcialmente recepción, extracción y segmentación sin confundir extracción con verificación.

**Trabajo**
- recepción y validación de archivos;
- preservación del original y hash;
- extracción de texto;
- OCR cuando proceda;
- segmentación por unidades normativas;
- conservación de páginas, tablas y anexos;
- detección de duplicados y discrepancias;
- cola de revisión humana.

**Entregables**
- flujo de ingesta;
- visor de original y texto extraído;
- informe de calidad de extracción;
- mecanismo de revisión y aprobación;
- registro de errores.

**Criterios de aceptación**
- los casos de ingesta aplicables del protocolo se ejecutan;
- segmentos dudosos quedan marcados;
- ninguna extracción se publica automáticamente como texto jurídico verificado;
- los archivos y hashes originales permanecen disponibles.

**Puerta G3:** solo el contenido revisado alcanza el estado de uso jurídico permitido.

### Fase 4 — Verificación jurídica y control temporal

**Objetivo:** determinar qué puede afirmarse sobre fuente, integridad, vigencia y aplicabilidad temporal.

**Trabajo**
- estados separados para fuente, texto y situación jurídica;
- registro de publicación y entrada en vigor;
- relaciones modificativas, derogatorias y transitorias;
- línea temporal por instrumento y unidad;
- reglas de abstención;
- revisión de cambios legislativos;
- panel de asuntos pendientes.

**Entregables**
- servicio de verificación;
- cronología normativa;
- ficha de estado jurídico;
- informe de cambios;
- cola de revisión y resolución de discrepancias.

**Criterios de aceptación**
- distingue publicación de vigencia;
- no sobrescribe versiones anteriores;
- detecta normas modificadas o derogadas en los casos de prueba;
- expone la incertidumbre temporal;
- supera los casos críticos VER del protocolo.

**Puerta G4:** no utilizar una regla para respuesta concluyente, documento o plazo si su estado no es suficiente para ese uso.

### Fase 5 — Búsqueda jurídica y recuperación de evidencia

**Objetivo:** recuperar de forma precisa las unidades normativas relevantes para una pregunta y una fecha.

**Trabajo**
- búsqueda exacta por número, artículo y expresión;
- búsqueda de texto completo;
- búsqueda conceptual/semántica, si su evaluación demuestra utilidad;
- filtros por materia, sujeto, territorio, fecha y estado;
- expansión por concordancias;
- ordenación explicable;
- conjunto de evidencia con referencias.

**Entregables**
- servicio de búsqueda;
- interfaz de resultados y filtros;
- registro de consultas de evaluación;
- conjunto de consultas de referencia.

**Criterios de aceptación**
- recupera los artículos críticos del conjunto de prueba;
- evita presentar como aplicable una versión temporal incorrecta;
- los resultados permiten abrir fuente y unidad;
- los fallos de recuperación son medibles y reproducibles.

**Puerta G5:** el razonador solo recibe evidencia con referencias y estado explícitos.

### Fase 6 — Razonamiento jurídico y validador de respuestas

**Objetivo:** producir respuestas acotadas, comprensibles y fundamentadas, con abstención segura.

**Trabajo**
- estructurar hechos, sujetos, actividad, territorio y fecha;
- separar hechos confirmados, declarados y desconocidos;
- clasificar afirmaciones como texto expreso, síntesis, consecuencia directa, interpretación razonada, hipótesis o no resuelto;
- analizar ámbito, excepciones, relaciones y conflictos;
- generar citas;
- validar correspondencia entre afirmación y fuente;
- abstenerse o escalar ante evidencia insuficiente.

**Entregables**
- motor de razonamiento;
- validador de citas y afirmaciones;
- formato estándar de respuesta;
- registro de evidencia y versión utilizada.

**Criterios de aceptación**
- no inventa normas ni artículos;
- las citas determinantes superan el umbral de exactitud del protocolo;
- distingue interpretación de texto literal;
- los casos críticos de abstención se comportan correctamente;
- ninguna respuesta de prueba oculta una contradicción material.

**Puerta G6:** solo se habilitan materias y tipos de consulta que hayan superado pruebas jurídicas.

### Fase 7 — Expediente, entrevista y datos maestros

**Objetivo:** construir la base del Asesor Jurídico digital para recoger información de forma gradual y trazable.

**Trabajo**
- creación y separación de expedientes;
- entrevista adaptativa;
- diccionario maestro;
- procedencia de datos y documentos;
- estados declarado, estimado, confirmado, pendiente y contradictorio;
- gestión de correcciones;
- consentimiento, permisos y minimización de datos.

**Entregables**
- módulo de expediente;
- entrevista conversacional;
- catálogo de campos;
- vista de datos faltantes y contradicciones;
- historial de cambios.

**Criterios de aceptación**
- no repite preguntas innecesariamente;
- admite «no sé» y datos pendientes;
- no convierte declaraciones en verificaciones;
- detecta contradicciones;
- supera las pruebas ENT y SEG aplicables.

**Puerta G7:** no habilitar generación documental hasta que los datos críticos tengan estado y procedencia.

### Fase 8 — Matriz de actividad e itinerario de constitución

**Objetivo:** relacionar el proyecto empresarial con los requisitos jurídicos y el itinerario procedimental.

**Trabajo**
- caracterización concreta de cada actividad;
- reglas sectoriales y territoriales;
- clasificación permitida/prohibida/restringida/condicionada/no determinada, solo cuando exista evidencia;
- permisos, licencias y autoridades;
- dependencias entre etapas;
- bloqueos, excepciones y rutas de revisión;
- actualización ante cambios normativos.

**Entregables**
- módulo de análisis de actividad;
- itinerario dinámico;
- mapa de requisitos y evidencias;
- lista de asuntos que requieren revisión externa.

**Criterios de aceptación**
- no infiere autorización por ausencia de prohibición;
- separa creación de la entidad y habilitación para operar;
- evalúa actividades múltiples por separado;
- no marca como cumplida una condición sin evidencia;
- supera pruebas ACT e ITI aplicables.

**Puerta G8:** el itinerario solo se presenta como aplicable dentro de actividades y supuestos documentados.

### Fase 9 — Generador documental

**Objetivo:** preparar borradores a partir de datos suficientes, con trazabilidad y controles.

**Trabajo**
- catálogo de plantillas y versiones;
- reglas de selección de documento;
- mapeo campo-dato-fuente;
- cláusulas con fundamento y estado;
- validación de consistencia entre documentos;
- revisión del usuario;
- exportación, historial y etiquetado de borrador.

**Entregables**
- generador de borradores;
- plantillas versionadas;
- informe de campos faltantes;
- validaciones cruzadas;
- registro de exportación.

**Criterios de aceptación**
- no inventa datos;
- no presenta plantillas como formularios oficiales;
- identifica campos y cláusulas pendientes;
- conserva la procedencia;
- distingue borrador de documento formalizado;
- supera las pruebas DOC aplicables.

**Puerta G9:** no habilitar exportación de un documento como listo para firma si contiene bloqueos jurídicos o datos críticos sin resolver.

### Fase 10 — Plazos, tareas y alertas

**Objetivo:** convertir reglas verificadas y eventos acreditados en tareas y cálculos reproducibles.

**Trabajo**
- catálogo de reglas de plazo;
- identificación del hecho inicial;
- unidad y método de cómputo;
- calendarios aplicables y excepciones;
- suspensiones y prórrogas;
- dependencias de tareas;
- alertas informativas y operativas;
- revisión tras reformas.

**Entregables**
- motor de plazos;
- panel de tareas;
- calendario;
- historial de cálculos;
- mecanismo de alertas y registro de entrega.

**Criterios de aceptación**
- cada cálculo muestra fuente, hecho inicial y método;
- si falta un elemento crítico, no da fecha definitiva;
- diferencia días naturales y hábiles según texto y reglas aplicables;
- no suma plazos con hitos diferentes;
- distingue alerta operativa de vencimiento legal;
- supera pruebas PLA aplicables.

**Puerta G10:** no activar cálculos legales en producción hasta validar jurídicamente las reglas y el calendario.

### Fase 11 — Seguridad, integración y piloto

**Objetivo:** integrar componentes y probar el sistema con usuarios y casos controlados.

**Trabajo**
- control de identidad y permisos;
- aislamiento de expedientes;
- auditoría y observabilidad;
- respaldo y recuperación;
- gestión de incidentes;
- pruebas de extremo a extremo;
- pruebas de seguridad y privacidad;
- evaluación con usuarios;
- formación y manuales;
- revisión de limitaciones y plan de soporte.

**Entregables**
- entorno piloto;
- informe de seguridad y privacidad;
- resultados completos del protocolo;
- manual de usuario y operación;
- registro de incidencias;
- acta de autorización del piloto y alcance permitido.

**Criterios de aceptación**
- ningún fallo S0 abierto;
- fallos S1 cerrados o funciones afectadas deshabilitadas;
- flujos E2E críticos aprobados;
- aislamiento entre expedientes probado;
- restauración de respaldo probada;
- limitaciones visibles y canal de escalamiento definido.

**Puerta G11:** autorización expresa para piloto limitado. No equivale a autorización para despliegue general.

## 5. Orden de prioridades

| Prioridad | Capacidades | Motivo |
|---|---|---|
| P0 Bloqueante | Corpus oficial, verificación, trazabilidad, privacidad, pruebas | Sin estas bases no hay confianza jurídica |
| P1 Núcleo | Repositorio, ingesta, búsqueda, razonamiento y validador | Hacen posible la consulta fundamentada |
| P2 Asesor | Expediente, entrevista, diccionario e itinerario | Construyen el acompañamiento de creación |
| P3 Automatización controlada | Generador documental, plazos y alertas | Dependen de datos y reglas verificadas |
| P4 Ampliación | Más materias, integraciones externas y nuevos tipos de entidad | Solo después de validar el piloto |

## 6. Matriz resumida de dependencias

- Corpus verificado → almacenamiento → búsqueda → razonamiento → respuestas.
- Original preservado → extracción → cotejo → publicación controlada.
- Modelo de expediente → diccionario → entrevista → itinerario.
- Corpus verificado + actividad descrita → matriz de actividad → requisitos y bloqueos.
- Datos verificados + plantilla + evidencia → generador documental.
- Regla temporal validada + evento acreditado + calendario → cálculo de plazo → tarea/alerta.
- Permisos + auditoría + aislamiento → habilitación segura de cada módulo.
- Protocolo de pruebas → aceptación de cada fase y regresión continua.

## 7. Gestión del proyecto

Cada fase debe tener:
- responsable de producto/alcance;
- responsable técnico;
- revisor jurídico;
- responsable de seguridad y privacidad;
- entregables versionados;
- riesgos y dependencias;
- pruebas y evidencias;
- decisión de puerta documentada.

En un equipo pequeño, una persona puede asumir más de un rol, pero la revisión jurídica crítica debe mantener independencia suficiente respecto de quien haya producido la regla o respuesta.

## 8. Gestión de riesgos principales

| Riesgo | Mitigación |
|---|---|
| Corpus incompleto o desactualizado | Priorizar Gaceta Oficial, control de versiones y revisión periódica |
| Error en fecha de vigencia | Ficha temporal, cómputo revisado y abstención |
| OCR altera texto | Original preservado, umbral de confianza y cotejo |
| Respuesta sin sustento | Validador de citas y pruebas gold standard |
| Actividad sectorial mal clasificada | Evaluación por actividad y revisión especializada |
| Documento con datos falsos/incompletos | Procedencia, validación cruzada y bloqueos |
| Plazo mal calculado | Regla, evento, calendario y revisión |
| Exposición de datos | Mínimo privilegio, aislamiento y auditoría |
| Alcance excesivo | Piloto delimitado y ampliaciones por puertas |

## 9. Indicadores de avance

El avance no se mide por cantidad de código o documentos creados. Debe medirse mediante:
- porcentaje de instrumentos críticos con original y metadatos completos;
- porcentaje de unidades normativas cotejadas;
- porcentaje de relaciones temporales revisadas;
- precisión y cobertura de recuperación;
- exactitud de citas determinantes;
- tasa de abstención correcta y de conclusiones sin evidencia;
- porcentaje de campos de expediente con procedencia;
- tasa de documentos que superan validaciones;
- exactitud de cálculos de plazo en casos aprobados;
- defectos S0/S1 abiertos;
- resultados de seguridad y recuperación.

Cada indicador debe declarar denominador, período, corpus y versión probada. No publicar porcentajes sin datos de ejecución.

## 10. Decisiones que deben permanecer abiertas hasta la etapa adecuada

No decidir prematuramente:
- lenguaje y framework;
- base de datos y motor de búsqueda;
- proveedor o modelo de IA;
- alojamiento, nube o infraestructura local;
- OCR y procesamiento documental;
- canales de notificación;
- integraciones con plataformas oficiales;
- presupuesto y dimensionamiento.

Estas decisiones se tomarán mediante una evaluación de requisitos, pruebas de concepto, coste total, seguridad, soberanía y residencia de datos, mantenimiento, disponibilidad y capacidades reales del equipo.

## 11. Próximo trabajo inmediato

Antes de programar, ejecutar la Fase 0 y comenzar Fase 1:
1. revisar el inventario de documentos de diseño y su estado;
2. fijar el alcance mínimo del piloto;
3. asignar responsables de revisión jurídica y técnica;
4. seleccionar una lista cerrada de instrumentos esenciales;
5. cotejar esos instrumentos directamente con la Gaceta Oficial;
6. convertir los casos jurídicos críticos en un conjunto de referencia aprobado.

La primera entrega técnica debe depender de la disponibilidad de este corpus y no al revés.

## 12. Condición de cierre

Este plan es una hoja de ruta propuesta. No declara ninguna fase completada ni fija fechas artificiales sin conocer equipo, recursos y disponibilidad de fuentes. Cada fase se considera terminada únicamente cuando sus entregables y criterios de aceptación estén documentados y la puerta correspondiente haya sido aprobada.
