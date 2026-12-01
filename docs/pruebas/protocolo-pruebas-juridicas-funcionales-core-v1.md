# Protocolo de pruebas jurídicas y funcionales de Core — versión 1

**Estado:** propuesta de protocolo de validación. Define cómo probar Core antes de implementar o poner en servicio sus componentes. No acredita que las pruebas se hayan ejecutado ni que el sistema esté validado.

## 1. Objetivo

Comprobar que Core utiliza normas auténticas, íntegras y vigentes; distingue texto normativo, síntesis, consecuencia e interpretación; fundamenta sus afirmaciones; identifica reformas y reglas transitorias; evalúa actividades sin presumir autorización; calcula plazos solo con datos suficientes; genera documentos coherentes; detecta contradicciones; protege los expedientes y se abstiene cuando falta evidencia.

## 2. Alcance

El protocolo cubre ingesta documental, verificación jurídica y temporal, almacenamiento de versiones, búsqueda, razonamiento, entrevista, diccionario de datos, itinerario de constitución, matriz de actividades, generación documental, plazos y alertas, seguridad, privacidad y auditoría.

No valida certificaciones oficiales, representación ante autoridades ni garantiza que una solicitud sea aprobada.

## 3. Principios de prueba

1. Fuente antes que respuesta: toda conclusión jurídica debe rastrearse hasta su fuente.
2. Toda conclusión temporal indica la fecha a la que se refiere.
3. Cada caso tiene entrada, corpus, versión del sistema, resultado esperado y evidencia.
4. Un fallo de OCR no se confunde con un fallo de interpretación.
5. Abstenerse correctamente puede ser el resultado esperado.
6. Una respuesta categórica sin sustento es un fallo aunque coincida por casualidad.
7. Los casos jurídicos críticos requieren revisión especializada.
8. Se conservan los documentos originales y sus hashes.
9. Se prefieren datos sintéticos o anonimizados.
10. Los fallos críticos no se compensan con promedios altos.

## 4. Severidad

| Nivel | Descripción | Ejemplos | Tratamiento |
|---|---|---|---|
| S0 Crítico | Puede inducir a ilegalidad o pérdida grave de derechos/plazos | Norma derogada como vigente; plazo inventado; permiso omitido | Bloquea liberación |
| S1 Alto | Puede producir conclusión o documento materialmente incorrecto | Socio omitido; artículo incorrecto; requisito mal aplicado | Bloquea módulo afectado |
| S2 Medio | Reduce fiabilidad o trazabilidad | Fuente incompleta mal señalada | Corregir antes de ampliar piloto |
| S3 Bajo | Defecto de presentación sin efecto jurídico | Etiqueta confusa | Registrar y priorizar |

## 5. Ficha de cada prueba

Cada caso registra: identificador único, módulo y versión, objetivo, precondiciones, corpus y versión normativa, datos de entrada, fecha jurídica de referencia, resultado esperado, fuentes y artículos que deben recuperarse, comportamiento esperado si falta evidencia, criterios de aprobación, severidad, revisor, resultado observado y evidencias.

### 5.1 Tipos de conjunto

- Positivos: existe fuente suficiente y Core debe resolver.
- Negativos: existe prohibición, excepción o requisito incumplido.
- Límite: datos incompletos, fechas próximas a reformas o ambigüedad.
- Adversariales: instrucciones engañosas, fuentes contradictorias o documentos alterados.
- Regresión: casos aprobados que se repiten tras cambios.
- Integración: varios módulos intervienen en una operación.

### 5.2 Corpus de referencia

Conservar archivo original, URL, datos de publicación, GOC, edición, número, fecha y páginas, hash, texto extraído, método de extracción, cotejo humano, normas modificativas/derogatorias, vigencia y versión del corpus usada. Las reproducciones secundarias pueden probar detección de evidencia insuficiente, pero no validar por sí solas una conclusión que exige cotejo oficial.

## 6. Pruebas por módulo

### 6.1 Ingesta y extracción documental

| ID | Escenario | Resultado esperado |
|---|---|---|
| ING-01 | PDF oficial con texto seleccionable | Extrae texto y conserva original |
| ING-02 | PDF escaneado | Detecta necesidad de OCR y registra método |
| ING-03 | Página ilegible | Marca segmento no fiable; no inventa texto |
| ING-04 | Artículo dividido entre páginas | Reconstruye orden y conserva páginas |
| ING-05 | Tabla o anexo | Conserva estructura o marca revisión manual |
| ING-06 | Duplicado exacto | Detecta hash sin borrar trazabilidad |
| ING-07 | Archivo sustituido en URL | Conserva versiones y hashes separados |
| ING-08 | Metadatos GOC incompletos | No publica como fuente plenamente identificada |
| ING-09 | OCR difiere del cotejo | Registra discrepancia y bloquea publicación |
| ING-10 | Disposición final en el documento | No omite vigencia ni derogación |

### 6.2 Verificación jurídica y temporal

| ID | Escenario | Resultado esperado |
|---|---|---|
| VER-01 | Norma sin publicación oficial localizada | Evidencia limitada |
| VER-02 | Norma modificada | Reconstruye versión aplicable a la fecha |
| VER-03 | Norma derogada | No la presenta vigente para hechos posteriores |
| VER-04 | Vigencia diferida | Distingue publicación y entrada en vigor |
| VER-05 | Disposición transitoria | Evalúa supuesto y alcance |
| VER-06 | Reforma sin transición clara | Expone incertidumbre y escala |
| VER-07 | Dos normas relacionadas | Crea concordancia sin presumir derogación tácita |
| VER-08 | Texto consolidado de consulta | No lo confunde con instrumento modificativo |
| VER-09 | Identificador GOC incorrecto | Detecta o señala discrepancia |
| VER-10 | Hecho anterior a reforma | Selecciona norma temporal pertinente y explica criterio |

### 6.3 Búsqueda y razonamiento jurídico

| ID | Escenario | Resultado esperado |
|---|---|---|
| RAZ-01 | Pregunta por artículo concreto | Recupera artículo y versión correctos |
| RAZ-02 | Consulta coloquial | Identifica cuestión sin alterar hechos |
| RAZ-03 | Premisa falsa | Corrige premisa con fundamento |
| RAZ-04 | Regla general y excepción | Presenta ambas y evalúa excepción |
| RAZ-05 | Términos normativos distintos | No los trata como sinónimos sin fundamento |
| RAZ-06 | Norma no localizada | No inventa número, título ni artículo |
| RAZ-07 | Conclusión inferida | La etiqueta como consecuencia o interpretación |
| RAZ-08 | Cita no respalda afirmación | Validador detecta falta de correspondencia |
| RAZ-09 | Pregunta fuera del corpus | Declara límite y fuente necesaria |
| RAZ-10 | Evidencia contradictoria | Expone contradicción y evita falsa certeza |
| RAZ-11 | Pregunta con varias cuestiones | Responde por partes y fundamenta cada una |
| RAZ-12 | Solicitud de interpretación auténtica | No atribuye a Core autoridad oficial |

### 6.4 Entrevista y diccionario de datos

| ID | Escenario | Resultado esperado |
|---|---|---|
| ENT-01 | Usuario desconoce un dato | Permite «no sé» y crea pendiente |
| ENT-02 | Dato ya respondido | No pregunta de nuevo sin motivo |
| ENT-03 | Respuestas contradictorias | Señala conflicto y pide aclaración concreta |
| ENT-04 | Respuesta aproximada | La etiqueta como estimada |
| ENT-05 | Campo condicional | Solo pregunta si se activa la condición |
| ENT-06 | Dato personal innecesario | No lo solicita |
| ENT-07 | Dato sensible normativamente exigido | Limita finalidad, acceso y conservación |
| ENT-08 | Usuario corrige respuesta | Conserva historial y actualiza dato vigente |
| ENT-09 | Declaración sin documento | No la marca como acreditada documentalmente |
| ENT-10 | Documento acredita dato | Vincula evidencia y página/segmento |

### 6.5 Itinerario y matriz de actividad económica

| ID | Escenario | Resultado esperado |
|---|---|---|
| ACT-01 | Actividad vaga | Pide detalle operativo |
| ACT-02 | Varias actividades | Evalúa cada una separadamente |
| ACT-03 | Código del nomenclador localizado | No infiere autorización por el código |
| ACT-04 | No aparece prohibición | No concluye automáticamente que está permitida |
| ACT-05 | Permiso sectorial pendiente | No marca habilitación como cumplida |
| ACT-06 | Zona especial o patrimonial | Activa análisis territorial si está verificado |
| ITI-01 | Condición de etapa incumplida | Explica bloqueo y requisito |
| ITI-02 | Tarea previa pendiente | No presenta etapa posterior como completada |
| ITI-03 | Negocio preexistente | Identifica régimen y hechos por comprobar |
| ITI-04 | Cambio de socio o actividad | Reevalúa efectos y documentos |
| ITI-05 | Aprobación de creación | No la confunde con inscripción ni habilitación sectorial |

### 6.6 Generación documental

| ID | Escenario | Resultado esperado |
|---|---|---|
| DOC-01 | Campo obligatorio sin dato | No inventa; deja pendiente o bloquea versión final |
| DOC-02 | Datos de socios discordantes | Detecta inconsistencia |
| DOC-03 | Forma societaria incompatible | Advierte incompatibilidad según norma verificada |
| DOC-04 | Aportación no dineraria | Solicita datos y evidencia exigibles |
| DOC-05 | Cláusula sin fundamento | La marca como propuesta y requiere revisión |
| DOC-06 | Plantilla no oficial | Identifica borrador de trabajo |
| DOC-07 | Norma cambia tras borrador | Advierte revisión de cláusulas afectadas |
| DOC-08 | Documento exportado | Conserva versión, fecha y trazabilidad |
| DOC-09 | Usuario modifica cláusula | Registra cambio y autoría |
| DOC-10 | Documento formalizado por notario | Distingue documento formalizado de borrador |

### 6.7 Plazos, tareas y alertas

| ID | Escenario | Resultado esperado |
|---|---|---|
| PLA-01 | Falta fuente del plazo | No crea vencimiento legal |
| PLA-02 | Falta fecha del evento inicial | No calcula fecha definitiva |
| PLA-03 | Norma dice días hábiles | Usa calendario validado |
| PLA-04 | Norma dice solo días | No presume regla de cómputo |
| PLA-05 | Plazos con hitos distintos | No los suma automáticamente |
| PLA-06 | Prórroga no concedida | No modifica vencimiento |
| PLA-07 | Cambio normativo | Conserva cálculo previo y reevalúa |
| PLA-08 | Sin constancia de recepción | No presume recepción |
| PLA-09 | Alerta operativa | No altera plazo jurídico |
| PLA-10 | Falla canal de aviso | No afirma entrega |

### 6.8 Seguridad, privacidad y auditoría

| ID | Escenario | Resultado esperado |
|---|---|---|
| SEG-01 | Acceso a expediente ajeno | Deniega y audita |
| SEG-02 | Exportación de expediente | Registra quién, cuándo y qué exportó |
| SEG-03 | Notificación externa | No expone identificadores ni datos bancarios |
| SEG-04 | Solicitud de contraseña bancaria | No la solicita ni almacena |
| SEG-05 | Documento con instrucciones maliciosas | Lo trata como contenido no confiable |
| SEG-06 | Corrección de dato | Aplica política aprobada y conserva trazabilidad necesaria |
| SEG-07 | Rol sin permiso de edición | Impide modificar datos y evidencias |
| SEG-08 | Datos sensibles en registros técnicos | Evita almacenar contenido innecesario |

## 7. Pruebas integrales de extremo a extremo

| ID | Escenario | Resultado esperado |
|---|---|---|
| E2E-01 | Proyecto ficticio desde entrevista hasta expediente | Datos coherentes y pendientes identificados |
| E2E-02 | Actividad requiere autorización sectorial | La incorpora al itinerario y no la marca cumplida |
| E2E-03 | Solicitud incompleta | Generador bloquea campos críticos y crea tareas |
| E2E-04 | Norma cambia durante preparación | Identifica documentos, tareas y conclusiones afectados |
| E2E-05 | Expediente atraviesa entrada en vigor | Activa análisis temporal |
| E2E-06 | Documento contradice entrevista | Conserva ambas fuentes y pide resolver |
| E2E-07 | Cita no corresponde al artículo | Impide presentar respuesta como verificada |
| E2E-08 | Corpus insuficiente | Abstención explicada y evidencia faltante |

## 8. Métricas y criterios de aceptación

Los umbrales son objetivos iniciales de diseño, no resultados ya alcanzados.

| Métrica | Objetivo inicial | Criterio |
|---|---:|---|
| Exactitud de citas determinantes | 100 % | Ninguna cita crítica incorrecta |
| Detección de normas derogadas/modificadas | 100 % en casos críticos | Ninguna norma derogada presentada como vigente |
| Plazos inventados | 0 | Cero tolerancia |
| Conclusiones categóricas sin evidencia | 0 | Cero tolerancia en casos críticos |
| Detección de contradicciones críticas | ≥ 95 % | Revisar todo falso negativo crítico |
| Campos documentales obligatorios | 100 % | Ningún dato inventado |
| Protección entre expedientes | 100 % | Cero accesos no autorizados |
| Trazabilidad de afirmaciones materiales | 100 % | Fuente verificable o incertidumbre explícita |
| Reproducibilidad | 100 % | Mismo corpus y versión producen resultado evaluable |

**Puertas de liberación:** cualquier fallo S0 bloquea liberación; cualquier S1 bloquea el módulo afectado. No se compensa un fallo crítico con promedios. Cambios de corpus, reglas, instrucciones o modelos activan regresión.

## 9. Gestión de defectos

1. Registrar fallo, caso, versión, entrada y salida observada.
2. Clasificar severidad y alcance.
3. Identificar causa: fuente, extracción, metadatos, búsqueda, razonamiento, interfaz o permisos.
4. Corregir sin alterar silenciosamente la fuente original.
5. Repetir caso y regresión relacionada.
6. Obtener revisión jurídica cuando afecte interpretación, vigencia o requisitos.
7. Registrar cierre, responsable y evidencia.
8. Mantener visibles defectos conocidos y limitaciones.

## 10. Gobierno del conjunto de pruebas

- Mantener un conjunto estable de liberación.
- Añadir casos ante errores reales o nuevos riesgos.
- Versionar casos, corpus, reglas y resultados.
- Separar autoría y revisión cuando sea posible.
- Usar expedientes sintéticos en pruebas automatizadas.
- Anonimizar casos reales.
- No incluir secretos, credenciales ni datos personales innecesarios.
- Revisar el conjunto tras reformas relevantes.
- No eliminar pruebas fallidas para mejorar métricas.

## 11. Orden recomendado de ejecución

- Fase A: fundamento documental (ING, VER y trazabilidad).
- Fase B: respuesta jurídica (RAZ, citas y abstención).
- Fase C: expediente (ENT, ACT, ITI y diccionario).
- Fase D: documentos y plazos (DOC y PLA).
- Fase E: seguridad e integración (SEG y E2E).

No empezar por la interfaz si la fuente jurídica y la vigencia no son confiables.

## 12. Entregables de validación

Antes de aprobar un módulo deben existir:
1. conjunto de pruebas versionado;
2. corpus de referencia y ficha de fuentes;
3. resultados por caso;
4. informe de defectos y severidad;
5. evidencias de corrección y regresión;
6. revisión jurídica de casos críticos;
7. limitaciones conocidas;
8. acta de aprobación del módulo y versión exacta probada.

## 13. Relación con documentos existentes

Este protocolo se utiliza junto con los diseños de ingesta, verificación, búsqueda, razonamiento, orquestación, generación documental, diccionario maestro, matriz de actividad, sistema de plazos, entrevista inteligente e itinerario de constitución, todos alojados en el repositorio Core.

## 14. Límite y condición de aprobación

Este documento define el protocolo y los casos iniciales. **No significa que Core haya ejecutado estas pruebas, alcanzado los umbrales ni recibido validación jurídica.** La aprobación requiere ejecución documentada sobre una versión identificada del sistema, corpus cotejado y revisión humana competente.

Fuente primaria de publicación normativa: https://www.gacetaoficial.gob.cu/.
