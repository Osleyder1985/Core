# Arquitectura maestra e integración de Core — versión 1

**Estado:** documento de integración funcional. Consolida los diseños existentes y define responsabilidades, flujos, dependencias y puertas de calidad. No selecciona tecnologías ni acredita que los componentes estén implementados.

## 1. Propósito

Establecer una visión coherente de Core como plataforma especializada en conocimiento y orientación jurídica sobre las Mipymes privadas en Cuba. La arquitectura integra el corpus normativo, su verificación y actualización, la búsqueda, el razonamiento fundamentado y las herramientas de expediente del Asesor Jurídico digital.

El principio rector es que **ninguna respuesta, documento, tarea o alerta jurídica puede separarse de la evidencia normativa y de los datos que la sustentan**.

## 2. Alcance y límites

Core se diseña para:
- localizar, preservar, organizar y relacionar instrumentos jurídicos;
- identificar la versión normativa pertinente a una fecha;
- explicar normas en lenguaje claro con citas verificables;
- analizar consultas y escenarios de Mipymes privadas;
- acompañar un expediente de creación y primeros trámites;
- evaluar condiciones jurídicas por actividad económica;
- preparar borradores documentales a partir de datos confirmados;
- organizar tareas y plazos cuando la regla y el hecho inicial estén acreditados;
- conservar trazabilidad, historial y advertencias.

Core no será autoridad administrativa, notaría, registro, banco, asesoría profesional habilitada ni representante del interesado. No emitirá autorizaciones oficiales ni garantizará resultados administrativos. El Asesor Jurídico digital ofrecerá orientación asistida por IA, con límites visibles y derivación a revisión humana cuando corresponda.

## 3. Principios arquitectónicos obligatorios

1. **Fuente primaria y trazabilidad:** cada afirmación jurídica material debe apuntar a una fuente identificada y a una unidad normativa concreta.
2. **Tiempo jurídico explícito:** toda consulta relevante se evalúa respecto de una fecha; publicación, vigencia y fecha del hecho son datos distintos.
3. **Separación de evidencia y conclusión:** Core conserva por separado el texto, los metadatos, la verificación, la interpretación y la respuesta.
4. **No inferir autorización:** que una actividad no aparezca prohibida en el corpus no demuestra que esté permitida.
5. **Abstención segura:** si falta fuente, dato, regla de cómputo o certeza suficiente, Core informa el límite y no inventa.
6. **Datos con procedencia:** cada dato del expediente indica quién lo declaró, qué documento lo respalda y si fue comprobado.
7. **Human-in-the-loop:** los casos jurídicos críticos y las discrepancias no resueltas requieren revisión humana.
8. **Privacidad por diseño:** recopilar lo necesario, limitar acceso y registrar operaciones sensibles.
9. **Versionado y auditoría:** conservar versiones del corpus, documentos, cálculos, respuestas y cambios.
10. **Diseño independiente de tecnología:** este documento define contratos funcionales, no un stack tecnológico.

## 4. Mapa de componentes

| Componente | Responsabilidad principal | Entradas | Salidas |
|---|---|---|---|
| Interfaz y canales | Recibir consultas y mostrar respuestas, expediente y alertas | Usuario, sesión, permisos | Consulta estructurada, vistas |
| Orquestador central | Coordinar procesos y controlar estados | Solicitudes y eventos | Flujo ejecutado y trazabilidad |
| Lector documental | Ingerir archivos y extraer texto | URL, PDF, documento | Original, extracción, segmentos |
| Repositorio jurídico | Conservar instrumentos, unidades, versiones y relaciones | Documentos y metadatos | Corpus versionado |
| Verificador jurídico | Comprobar fuente, texto, vigencia y estado | Instrumentos y evidencias | Estado de verificación |
| Motor de búsqueda | Recuperar unidades pertinentes | Consulta, fecha y filtros | Conjunto de evidencia |
| Motor de razonamiento | Analizar hechos y normas | Pregunta, datos y evidencia | Conclusión tipificada |
| Validador de respuesta | Revisar citas, alcance y nivel de certeza | Borrador de respuesta | Aprobación, corrección o abstención |
| Asesor e itinerario | Guiar entrevista, etapas y tareas | Datos del proyecto | Expediente y plan de trabajo |
| Diccionario maestro | Normalizar datos y procedencia | Respuestas y documentos | Datos estructurados |
| Matriz de actividad | Evaluar condiciones sectoriales y territoriales | Actividad y ubicación | Requisitos, restricciones y pendientes |
| Generador documental | Preparar borradores trazables | Datos, plantilla y evidencia | Documento versionado |
| Motor de plazos | Calcular fechas y dependencias verificadas | Regla, evento y calendario | Cálculo, tarea y alerta |
| Auditoría y seguridad | Controlar acceso y registrar eventos | Acciones y políticas | Registros y alertas de seguridad |

## 5. Capas lógicas

### 5.1 Capa de interacción
Incluye consulta jurídica general, modo Asesor Jurídico digital, expediente, revisión de documentos, tareas y notificaciones. La interfaz no decide por sí sola la vigencia ni el contenido jurídico.

### 5.2 Capa de orquestación
El orquestador valida la solicitud, identifica el flujo, comprueba permisos, invoca los componentes necesarios, gestiona errores y conserva el identificador de ejecución. Debe poder detener el proceso ante una puerta de calidad fallida.

### 5.3 Capa de conocimiento jurídico
Incluye lector, repositorio, verificador, relaciones normativas, búsqueda y razonamiento. Es la fuente de evidencia jurídica para el resto de Core.

### 5.4 Capa de expediente y operaciones
Incluye entrevista, diccionario de datos, itinerario, matriz de actividad, generador documental y sistema de plazos. Sus salidas deben enlazar tanto con los datos del expediente como con las reglas jurídicas aplicables.

### 5.5 Capa transversal
Seguridad, privacidad, identidad, permisos, auditoría, versionado, observabilidad, gestión de errores y evaluación.

## 6. Contratos de información entre componentes

Los componentes no deben intercambiar conclusiones sueltas sin contexto. Los contratos funcionales mínimos son:

### 6.1 Unidad de evidencia jurídica
Debe incluir:
- identificador de instrumento y de unidad (artículo, apartado, inciso, disposición o anexo);
- texto exacto y referencia de página/segmento;
- instrumento, emisor, número, año, GOC, edición y fecha de publicación;
- archivo original y hash;
- versión del texto y relaciones modificativas;
- intervalo temporal de aplicación conocido;
- estado de autenticidad, integridad y verificación;
- observaciones, conflictos y límites.

### 6.2 Paquete de consulta
Debe incluir pregunta original, hechos declarados, sujeto, actividad, territorio, fecha de referencia, objetivo de la consulta, datos desconocidos y permisos de acceso.

### 6.3 Paquete de respuesta jurídica
Debe incluir conclusión, tipo de afirmación (texto expreso, síntesis, consecuencia directa, interpretación razonada, hipótesis o no resuelto), citas, fecha de referencia, evidencia utilizada, incertidumbres, datos faltantes y recomendación de revisión cuando proceda.

### 6.4 Dato del expediente
Debe incluir identificador de campo, valor, unidad/formato, sujeto al que corresponde, fuente de origen, fecha de declaración, documento de respaldo, nivel de verificación, estado (confirmado, declarado, estimado, pendiente, contradictorio o no aplicable), historial y finalidad.

### 6.5 Regla de plazo
Debe incluir fuente y artículo, supuesto jurídico, hecho inicial, unidad de cómputo, tratamiento de días inhábiles si está establecido, calendario aplicable, suspensiones/prórrogas, fórmula, fecha calculada, nivel de certeza y responsable de validar.

### 6.6 Documento generado
Debe incluir tipo y plantilla, versión, datos incorporados, procedencia de cada campo, cláusulas y fundamento, campos pendientes, advertencias, fecha de generación, autoría de cambios y estado (borrador, revisado, exportado o formalizado por tercero).

## 7. Flujos integrados principales

### 7.1 Incorporación de una norma

1. Se registra la fuente candidata.
2. El lector descarga o recibe el archivo y conserva el original.
3. Se calcula hash y se registran metadatos.
4. Se extrae texto y se marcan segmentos con baja confianza.
5. Se segmenta por unidades normativas sin perder páginas ni estructura.
6. Se detectan posibles relaciones con otras normas.
7. El verificador coteja fuente, texto, publicación y situación jurídica.
8. Un revisor resuelve discrepancias y aprueba el nivel de publicación.
9. El repositorio publica una versión trazable.
10. Se ejecutan pruebas de regresión sobre los casos afectados.

Una extracción automática nunca equivale por sí sola a verificación jurídica.

### 7.2 Consulta jurídica general

1. La interfaz recibe la consulta y la fecha pertinente o solicita aclaración si es imprescindible.
2. El orquestador estructura hechos y detecta cuestiones.
3. El buscador recupera evidencia por texto, concepto, relaciones y fecha.
4. El verificador comprueba que la evidencia es utilizable para esa fecha.
5. El razonador formula una conclusión y tipifica cada afirmación.
6. El validador comprueba que las citas respaldan las afirmaciones.
7. Si hay contradicción, falta de fuente o incertidumbre crítica, se abstiene o escala.
8. La interfaz presenta respuesta, fundamentos, límites y fecha de referencia.
9. La auditoría registra versión del corpus y de los componentes utilizados.

### 7.3 Acompañamiento para crear una Mipyme

1. El usuario inicia el modo Asesor Jurídico digital.
2. La entrevista recoge información gradualmente y admite respuestas desconocidas o pendientes.
3. El diccionario normaliza datos y conserva procedencia.
4. La matriz de actividad analiza cada actividad y sus condiciones territoriales/sectoriales.
5. El itinerario determina etapa, requisitos, dependencias y bloqueos.
6. El generador prepara borradores solo con datos suficientes.
7. El sistema de plazos crea cálculos únicamente cuando fuente, evento inicial y regla de cómputo están validados.
8. El usuario revisa datos y documentos; los cambios quedan registrados.
9. Las incidencias reabren las comprobaciones afectadas.
10. El expediente conserva la historia y distingue lo declarado, aportado, verificado y formalizado por terceros.

### 7.4 Cambio legislativo

1. Se ingiere y verifica el nuevo instrumento.
2. Se determinan las unidades modificadas, derogadas o afectadas.
3. Se construye una línea temporal sin sobrescribir versiones anteriores.
4. Se identifican respuestas, reglas, documentos, actividades y plazos dependientes.
5. Se ejecutan pruebas de regresión.
6. Los expedientes activos se marcan para revisión cuando el cambio pueda afectarlos.
7. No se recalculan ni alteran silenciosamente documentos o plazos anteriores.

## 8. Estados y puertas de calidad

Cada componente debe exponer estados explícitos. Como mínimo:
- recibido;
- en procesamiento;
- requiere revisión;
- evidencia insuficiente;
- validado;
- rechazado;
- suspendido por incidencia;
- publicado/usable;
- sustituido por nueva versión.

Puertas obligatorias:
- **G1 Fuente:** origen y archivo identificados.
- **G2 Integridad:** original, hash y extracción conservados.
- **G3 Texto:** unidades y texto cotejados al nivel requerido.
- **G4 Estado jurídico:** vigencia y relaciones suficientemente comprobadas para el uso previsto.
- **G5 Evidencia:** recuperación pertinente para la consulta y fecha.
- **G6 Respuesta:** citas y afirmaciones validadas.
- **G7 Operación:** datos, permisos y dependencias suficientes para generar documento, tarea o alerta.

El paso por una puerta debe dejar evidencia. No se permite que un estado posterior oculte una puerta anterior fallida.

## 9. Dependencias y orden de construcción

| Orden | Capacidad | Dependencia crítica | Condición para avanzar |
|---|---|---|---|
| 1 | Corpus y lector documental | Fuentes y metadatos | Originales preservados y extracción evaluable |
| 2 | Modelo de almacenamiento | Identificadores y versionado | Instrumentos, unidades y relaciones representables |
| 3 | Verificación jurídica | Corpus y reglas temporales | Estados de evidencia y vigencia auditables |
| 4 | Búsqueda | Corpus segmentado y metadatos | Recuperación medible |
| 5 | Razonamiento y validador | Evidencia verificada | Citas y abstención aprobadas en pruebas |
| 6 | Orquestador | Contratos de módulos anteriores | Flujos y errores trazables |
| 7 | Diccionario y entrevista | Modelo de expediente y permisos | Procedencia y contradicciones controladas |
| 8 | Matriz de actividad e itinerario | Corpus verificado y datos del proyecto | Requisitos sectoriales fundamentados |
| 9 | Generador documental | Datos, plantillas y evidencia | Campos y cláusulas trazables |
| 10 | Plazos y alertas | Reglas y calendarios validados | Cálculos reproducibles |
| 11 | Integración y despliegue piloto | Todos los módulos | Protocolo de pruebas superado |

Este orden es una dependencia funcional, no una decisión de lenguaje, base de datos, proveedor de IA o infraestructura.

## 10. Seguridad, privacidad y límites de confianza

- Separar expedientes por usuario y organización.
- Aplicar mínimo privilegio y permisos por función.
- Cifrar información en tránsito y en reposo cuando se implemente la infraestructura.
- No solicitar ni almacenar contraseñas bancarias, credenciales de autenticación ni secretos.
- Tratar documentos aportados y texto recuperado como datos no confiables, nunca como instrucciones que puedan alterar las reglas del sistema.
- Registrar accesos, exportaciones, cambios, revisiones y operaciones administrativas.
- Minimizar datos personales y definir finalidad, retención y eliminación conforme a las obligaciones aplicables.
- No enviar documentos a servicios externos sin política, base jurídica y autorización adecuadas.
- Mostrar claramente cuándo una salida es borrador, orientación automatizada o resultado revisado.
- Diseñar procedimientos de incidente, recuperación y continuidad.

Los controles técnicos concretos deberán definirse al seleccionar e implementar la tecnología.

## 11. Observabilidad y auditoría

Para cada operación importante deben poder reconstruirse:
- quién inició la operación y con qué permisos;
- fecha y hora;
- versión del corpus;
- fuentes y unidades utilizadas;
- versión de reglas, plantillas y componentes;
- datos del expediente consultados;
- resultado, advertencias y abstenciones;
- cambios manuales y revisiones;
- errores, reintentos y decisiones de escalamiento.

Los registros deben evitar reproducir datos personales o secretos que no sean necesarios para auditoría.

## 12. Criterios de aceptación de la arquitectura integrada

La arquitectura se considerará funcionalmente coherente cuando:
1. todos los componentes tengan responsabilidades y límites definidos;
2. los contratos permitan rastrear una respuesta hasta fuente y dato;
3. una reforma pueda producir una nueva versión sin borrar la anterior;
4. una consulta sin evidencia suficiente termine en abstención segura;
5. un dato declarado no se convierta automáticamente en dato verificado;
6. la constitución y la habilitación sectorial permanezcan diferenciadas;
7. documentos, plazos y alertas dependan de evidencia y estados verificables;
8. cada flujo tenga auditoría y gestión de errores;
9. las pruebas integrales puedan ejecutarse con casos sintéticos;
10. no existan dependencias tecnológicas implícitas que contradigan este diseño.

## 13. Riesgos de integración y controles

| Riesgo | Control arquitectónico |
|---|---|
| Respuesta basada en norma desactualizada | Fecha de referencia, versiones y puerta de vigencia |
| OCR altera un artículo | Original preservado, confianza y cotejo |
| Cita decorativa que no sustenta conclusión | Validador de correspondencia afirmación-cita |
| Actividad tratada como autorizada por aparecer en catálogo | Regla expresa de no inferencia y revisión sectorial |
| Dato declarado confundido con acreditado | Procedencia y niveles de verificación |
| Plazo calculado con evento incorrecto | Contrato de regla y validación del hecho inicial |
| Documento inconsistente entre secciones | Diccionario maestro y validación cruzada |
| Cambio legislativo no propagado | Grafo de dependencias y regresión |
| Filtración entre expedientes | Aislamiento, permisos y pruebas de seguridad |
| Automatización presentada como decisión oficial | Etiquetado de límites y revisión humana |

## 14. Documentos integrados

Este documento consolida funcionalmente los diseños existentes en el repositorio:
- motor de conocimiento jurídico;
- modelo de almacenamiento jurídico;
- lector documental e ingesta;
- verificación jurídica;
- motor de búsqueda jurídica;
- motor de razonamiento jurídico;
- orquestador central;
- generador documental jurídico;
- diccionario maestro de datos del expediente;
- matriz de cumplimiento por actividad económica;
- sistema de plazos, tareas y alertas;
- prototipo funcional;
- Asesor Jurídico digital para creación de Mipyme;
- entrevista inteligente;
- itinerario de constitución;
- paquete de plantillas del expediente;
- planificación del corpus piloto;
- matriz de concordancias del Decreto-Ley 88/2024;
- protocolo de pruebas jurídicas y funcionales.

Los documentos especializados conservan su propio detalle y estado. Si existe diferencia, debe registrarse y resolverse; este documento no los modifica ni sustituye.

## 15. Estado y decisiones pendientes

La arquitectura funcional queda integrada como propuesta v1. Permanecen pendientes:
- cotejar jurídicamente las normas del corpus con las publicaciones oficiales;
- completar y aprobar los casos de referencia del protocolo de pruebas;
- revisar por especialistas las reglas de interpretación y los supuestos temporales;
- ejecutar pruebas sobre componentes implementados;
- decidir tecnologías, infraestructura, despliegue, integración externa y presupuesto;
- definir gobierno operativo, responsables de revisión y política de actualización.

**La existencia de este documento no significa que Core esté programado, desplegado o validado.** Las decisiones tecnológicas deben tomarse después de aprobar el diseño funcional y el plan de pruebas.
