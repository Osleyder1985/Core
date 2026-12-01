# Diseño funcional — Motor de conocimiento jurídico de Core

**Estado:** propuesta inicial para revisión; no fija todavía tecnologías ni autoriza decisiones irreversibles.  
**Alcance inicial:** legislación cubana aplicable a Mipymes privadas.  
**Objetivo:** permitir que Core ingiera fuentes jurídicas, las estructure, relacione normas y recupere fundamentos verificables para responder consultas.

## 1. Principio rector

Core no debe responder desde la memoria libre del modelo. Debe consultar primero su base documental y normativa, recuperar evidencia identificable y generar una respuesta vinculada a esa evidencia.

El modelo de lenguaje redacta y ayuda a interpretar; no crea la fuente, no certifica vigencia y no sustituye la validación jurídica humana.

## 2. Componentes funcionales

### 2.1. Registro de fuentes
- Registrar Gaceta, edición, número, fecha, páginas, identificador GOC y URL oficial.
- Conservar el archivo original sin alteraciones.
- Calcular huella criptográfica del archivo para detectar cambios.
- Registrar fecha de descarga, fecha de verificación y responsable.
- Distinguir fuente primaria de fuente secundaria.
- No promover una copia secundaria a fuente oficial.

### 2.2. Ingesta documental
- Aceptar PDF con texto, PDF escaneado y documentos de texto.
- Extraer texto conservando página y orden.
- Aplicar OCR cuando sea necesario.
- Marcar páginas o segmentos con extracción dudosa.
- Mantener vínculo entre cada fragmento extraído y su archivo/página de origen.
- Permitir revisión humana de OCR y extracción antes de publicar contenido.

### 2.3. Estructuración jurídica
Identificar y almacenar:
- Norma: tipo, número, año, título, organismo emisor y fechas.
- Publicación: Gaceta, edición, número, páginas e identificador.
- Estructura: capítulos, secciones, artículos, apartados, incisos y disposiciones.
- Texto literal por unidad jurídica.
- Materias, sujetos regulados, trámites, requisitos, prohibiciones, competencias y plazos.
- Estado de verificación y vigencia.

La segmentación debe respetar la estructura jurídica. No dividir artículos arbitrariamente en fragmentos que pierdan excepciones, condiciones o remisiones.

### 2.4. Grafo de relaciones normativas
Registrar relaciones explícitas y revisables:
- modifica;
- adiciona;
- deroga;
- sustituye;
- desarrolla;
- complementa;
- remite a;
- condiciona o establece excepción respecto de.

Cada relación debe contener la disposición que la establece, artículo/apartado, fuente y estado de validación. Una relación sugerida por IA no se considera confirmada hasta ser revisada.

### 2.5. Índices de recuperación
Mantener índices complementarios:
- Búsqueda exacta por metadatos y texto.
- Búsqueda de texto completo.
- Búsqueda semántica para conceptos y consultas expresadas en lenguaje cotidiano.
- Filtros por ámbito subjetivo, materia, fecha, estado de vigencia y tipo de norma.

La búsqueda semántica nunca debe reemplazar los filtros jurídicos ni la recuperación de texto literal.

### 2.6. Motor de consulta y respuesta
Flujo esperado:
1. Recibir la pregunta y determinar el tema jurídico.
2. Identificar la fecha relevante para la consulta (actual o histórica).
3. Determinar si se refiere a Mipyme privada y filtrar el ámbito.
4. Buscar normas y artículos candidatos.
5. Expandir la búsqueda mediante relaciones normativas.
6. Comprobar el estado de verificación y vigencia de cada fuente.
7. Recuperar texto literal y contexto suficiente.
8. Elaborar una respuesta separando norma expresa, interpretación y recomendación práctica.
9. Adjuntar referencias exactas.
10. Abstenerse de concluir cuando la evidencia sea insuficiente o contradictoria.

### 2.7. Control jurídico y publicación
Cada documento y regla tendrá estados explícitos:
- capturado;
- extraído;
- pendiente de revisión;
- verificado;
- publicado;
- sustituido;
- derogado;
- cuestionado.

Solo el contenido que cumpla los criterios de publicación podrá utilizarse como fundamento confirmado. El contenido pendiente puede ayudar a localizar material, pero debe mostrarse como no validado.

## 3. Modelo mínimo de datos

Entidades conceptuales iniciales:
- SourceDocument: archivo original y metadatos de publicación.
- LegalInstrument: norma identificada.
- LegalProvision: artículo, apartado, inciso o disposición.
- ProvisionText: texto literal extraído, página y estado de extracción.
- NormativeRelation: relación entre normas o disposiciones.
- LegalConcept: materia, sujeto, actividad, trámite u organismo.
- LegalRule: regla estructurada derivada del texto, con referencia y estado de revisión.
- Deadline: plazo, unidad, carácter hábil/natural/no especificado, evento inicial y sujeto obligado.
- VerificationRecord: comprobación, responsable, fecha, evidencia y resultado.
- IngestionRun: historial de procesamiento, errores y versiones.

Este modelo es conceptual. No implica que ya se haya elegido un motor de base de datos.

## 4. Reglas obligatorias de calidad jurídica

1. Toda afirmación jurídica material debe poder rastrearse a una disposición concreta.
2. La cita debe indicar norma, artículo y apartado; cuando esté disponible, también Gaceta y página.
3. El texto literal nunca se sustituye por un resumen generado.
4. No inferir vigencia por la fecha más reciente encontrada: revisar modificaciones, derogaciones y disposiciones transitorias.
5. No convertir días naturales o no especificados en días hábiles.
6. No aplicar a Mipymes privadas una regla exclusiva de Mipymes estatales, CNA u otro sujeto.
7. No inferir que una relación normativa existe solo porque dos normas tratan el mismo tema.
8. Si fuentes oficiales discrepan o falta el texto primario, advertirlo.
9. Distinguir texto expreso, interpretación, hipótesis y consejo operativo.
10. Registrar la fecha de corte jurídico de cada respuesta.
11. Conservar versiones anteriores para responder consultas sobre períodos pasados.
12. La IA no debe afirmar que una autoridad ha emitido una interpretación auténtica si no existe fuente que lo demuestre.

## 5. Fases de construcción

### Fase 1 — Especificación y prototipo documental
- Aprobar el modelo conceptual.
- Definir estructura de carpetas y metadatos.
- Preparar un expediente piloto completo con una norma.
- Definir criterios de aceptación.

### Fase 2 — Ingesta y extracción
- Incorporar PDF oficiales.
- Extraer texto por página y estructura.
- Aplicar OCR cuando sea necesario.
- Comparar texto extraído con el original.

### Fase 3 — Catálogo y relaciones normativas
- Registrar instrumentos y disposiciones.
- Modelar modificaciones, derogaciones, remisiones y complementos.
- Construir historial temporal de vigencia.

### Fase 4 — Recuperación híbrida
- Habilitar búsqueda exacta, textual y semántica.
- Filtrar por ámbito y vigencia.
- Recuperar pasajes y contexto jurídico.

### Fase 5 — Respuestas fundamentadas
- Conectar el modelo de lenguaje al recuperador.
- Exigir referencias para las afirmaciones jurídicas.
- Añadir abstención, advertencias y control de evidencia.

### Fase 6 — Evaluación jurídica
- Crear preguntas de prueba con respuestas de referencia revisadas.
- Medir recuperación de artículos, precisión de citas, tratamiento de vigencia y abstención ante incertidumbre.
- No publicar como confiable hasta superar los criterios definidos.

## 6. Prueba piloto recomendada

Caso de uso: **¿Cómo se constituye una Mipyme privada en Cuba y qué pasos, documentos, organismos y plazos intervienen?**

Corpus inicial:
- Decreto-Ley 88/2024 en su versión vigente, incluyendo modificaciones verificadas.
- Decreto-Ley 133/2026.
- Resolución INAENE 2/2026.
- Resolución BCC 98/2026.
- Normas oficiales complementarias de notaría, Registro Mercantil y ONAT que resulten aplicables.

La prueba debe verificar que Core:
- reconstruya el flujo del trámite;
- distinga días hábiles de días no calificados;
- cite el artículo exacto;
- detecte autorizaciones especiales;
- no aplique reglas de otros tipos de entidades;
- advierta cuando un requisito o plazo no esté acreditado por fuente verificada.

## 7. Decisiones tecnológicas pendientes

No se eligen todavía lenguaje, framework, base de datos, proveedor de modelos, motor vectorial ni infraestructura. Se decidirán después de aprobar el flujo funcional y los requisitos de calidad, seguridad, costo y mantenimiento.

## 8. Criterio de éxito

Una consulta solo se considera correctamente respondida cuando:
- recupera las disposiciones pertinentes;
- utiliza la versión normativa aplicable a la fecha consultada;
- fundamenta las conclusiones con referencias verificables;
- distingue hechos normativos de interpretación;
- y reconoce expresamente los límites de la evidencia.
