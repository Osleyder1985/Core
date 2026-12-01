# Motor de búsqueda jurídica de Core v1

**Estado:** propuesta funcional.  
**Ámbito inicial:** legislación cubana aplicable a Mipymes privadas.  
**Dependencias:** modelo de almacenamiento jurídico v1, lector documental e ingesta v1 y mecanismo de verificación jurídica v1.  
**Principio rector:** recuperar disposiciones jurídicamente pertinentes y verificables, no solo textos parecidos a las palabras de la consulta.

## 1. Objetivo

El motor recibe una pregunta en lenguaje cotidiano y devuelve un conjunto pequeño, ordenado y trazable de disposiciones que puedan fundamentar una respuesta.

Debe:
- reconocer el tema, la acción, el sujeto, la autoridad, el territorio y la fecha relevantes;
- encontrar referencias exactas a normas y artículos;
- localizar disposiciones por conceptos y significado;
- recuperar artículos relacionados por concordancias normativas;
- filtrar por ámbito de aplicación y situación jurídica;
- conservar el texto literal y su localizador;
- informar cuando la evidencia sea insuficiente, contradictoria o no esté verificada.

La búsqueda no decide por sí sola el sentido jurídico definitivo. Prepara evidencia para el proceso de análisis y respuesta.

## 2. Principios de diseño

1. **Primero la pertinencia jurídica:** una coincidencia textual no basta para considerar aplicable una disposición.
2. **Trazabilidad:** todo resultado debe apuntar a norma, versión, artículo, apartado, fuente y página.
3. **Separación entre recuperación y conclusión:** encontrar una norma no equivale a demostrar que resuelve el caso.
4. **Filtros antes de ordenar:** los límites de fecha, sujeto y ámbito deben aplicarse antes de presentar resultados como aplicables.
5. **Texto literal preservado:** los fragmentos recuperados no se reescriben.
6. **Incertidumbre visible:** el sistema no oculta falta de cobertura, contradicciones ni estados pendientes.
7. **Historial temporal:** las consultas deben poder resolverse para una fecha pasada o actual.

## 3. Entrada de consulta

El analizador de consultas intentará identificar:
- intención: informarse, localizar artículo, calcular plazo, conocer requisitos, comparar normas, analizar un caso;
- sujeto: Mipyme privada, socio, representante, trabajador, autoridad, banco, ONAT u otro;
- acción: constituir, modificar, contratar, tributar, pagar, inscribir, solicitar, etc.;
- objeto: actividad, domicilio, capital, licencia, cuenta bancaria, obligación, trámite;
- autoridad u organismo mencionado;
- materia jurídica;
- territorio, si importa;
- fecha de referencia;
- restricciones expresas;
- referencias exactas: número de norma, año, artículo, Gaceta.

El analizador podrá proponer estos campos con confianza asociada. No debe completar datos que el usuario no haya dado cuando puedan cambiar el resultado. Si falta un dato esencial, Core hará una pregunta concreta o explicará las alternativas.

## 4. Preparación de la consulta

Antes de buscar:
- normalizar espacios y variantes ortográficas sin alterar nombres ni cifras;
- conservar la consulta original;
- detectar números de normas, artículos, fechas y organismos;
- reconocer expresiones temporales como «actualmente», «cuando se publicó» o una fecha específica;
- identificar términos cotidianos y posibles conceptos jurídicos equivalentes;
- extraer condiciones y excepciones expresadas por el usuario.

Ejemplo:
«¿Cuánto demora el municipio en aprobar una Mipyme?»

Conceptos candidatos:
- procedimiento: creación o autorización;
- sujeto: Mipyme privada;
- autoridad: Dirección de Desarrollo Municipal;
- dato buscado: plazo de decisión;
- unidad: días;
- evento inicial del cómputo: por identificar en el texto normativo.

El sistema no debe convertir «cuánto demora» en una fecha límite calculada si no conoce el evento inicial y las reglas de cómputo.

## 5. Cuatro canales de recuperación

### A. Búsqueda exacta

Busca coincidencias de:
- número y año de norma;
- título;
- organismo emisor;
- número de artículo o apartado;
- identificador GOC;
- expresiones literales;
- referencias cruzadas.

Debe permitir localizar rápidamente una cita exacta y evitar confundir normas de igual número emitidas por organismos distintos.

### B. Búsqueda de texto completo

Busca palabras y frases en:
- títulos;
- artículos;
- apartados;
- disposiciones transitorias y finales;
- anexos;
- metadatos y materias.

Debe conservar coincidencias y fragmentos con su ubicación. Se contemplan variantes de acentuación o errores de OCR como apoyo, sin alterar el texto fuente.

### C. Búsqueda semántica

Busca disposiciones que expresan una idea similar aunque utilicen palabras diferentes.

Ejemplo:
- consulta: «¿Qué tengo que hacer para abrir una empresa privada?»;
- conceptos posibles: constitución de Mipyme, solicitud de creación, documentación exigida, autorización, escritura pública e inscripción registral.

La similitud semántica solo propone candidatos. No acredita vigencia, ámbito ni aplicabilidad.

### D. Recuperación por relaciones normativas

Expande la búsqueda hacia:
- normas que modifican la disposición encontrada;
- disposiciones que la desarrollan o complementan;
- normas que la derogan o sustituyen;
- artículos a los que remite;
- disposiciones transitorias que condicionan su aplicación;
- reglas relacionadas con el mismo procedimiento o sujeto.

Solo las relaciones confirmadas pueden utilizarse como hechos jurídicos establecidos. Las relaciones candidatas se muestran como pendientes.

## 6. Filtros jurídicos

Antes de ordenar los resultados como fundamentos aplicables, el motor debe aplicar, cuando la información esté disponible:
- fecha de consulta o fecha del caso;
- estado de vigencia para esa fecha;
- ámbito subjetivo;
- condición de Mipyme privada;
- materia;
- territorio;
- tipo de instrumento;
- nivel de verificación documental y jurídica;
- versión aplicable;
- existencia de derogación o modificación parcial;
- excepciones y disposiciones transitorias.

Los filtros no deben eliminar silenciosamente una norma histórica que el usuario pidió consultar. En ese caso se recupera como antecedente y se etiqueta claramente como histórica.

Si el ámbito de aplicación de una norma está pendiente, el motor debe devolverla como candidata con advertencia, no como fundamento confirmado.

## 7. Ordenación de resultados

Los candidatos se ordenarán considerando:
- coincidencia exacta con la referencia solicitada;
- correspondencia con intención, sujeto y acción;
- relevancia del artículo frente al documento completo;
- coincidencia semántica;
- relación normativa confirmada;
- vigencia para la fecha consultada;
- adecuación al ámbito de Mipyme privada;
- nivel de verificación;
- calidad del texto y localizador.

No se utilizará una única puntuación opaca para decidir aplicabilidad. El resultado debe mostrar por qué aparece y qué limitaciones tiene.

Una norma no debe ocupar el primer lugar solo por ser reciente si una disposición anterior sigue siendo la regla directamente aplicable y no ha sido sustituida.

## 8. Construcción del conjunto de evidencia

Para cada consulta, el motor preparará un expediente temporal de resultados con:
- pregunta original;
- interpretación estructurada de la consulta;
- fecha jurídica de referencia;
- filtros aplicados;
- disposiciones recuperadas;
- texto literal de cada fragmento;
- instrumento, artículo y apartado;
- Gaceta, página y fuente;
- versión y estado de vigencia;
- relaciones normativas relevantes;
- nivel de verificación;
- advertencias y contradicciones;
- motivos de inclusión o exclusión.

Este conjunto de evidencia será la entrada del motor de razonamiento y generación de respuestas.

## 9. Tratamiento de modificaciones y versiones

Cuando se recupere un artículo:
1. identificar la versión original;
2. buscar eventos normativos posteriores;
3. determinar si existe una redacción modificada o sustituida;
4. comprobar la fecha de efecto;
5. seleccionar la versión aplicable a la fecha de la consulta;
6. conservar la redacción anterior como antecedente;
7. mostrar la cadena de modificaciones que sustenta la selección.

Si la reconstrucción de la versión aplicable no es segura, el motor no debe presentar un texto consolidado como definitivo. Debe mostrar la norma original y las modificaciones localizadas, indicando que falta confirmar la redacción aplicable.

## 10. Consultas con varios pasos o materias

Algunas preguntas requieren recuperar más de una disposición.

Ejemplo: «¿Qué pasos debe seguir una Mipyme privada desde la solicitud hasta la inscripción?»

El motor deberá agrupar evidencia por etapas del procedimiento:
- solicitud;
- revisión y decisión;
- autorizaciones adicionales, si proceden;
- trámites notariales;
- inscripción;
- trámites tributarios y bancarios;
- licencias y continuidad de permisos, cuando corresponda.

Cada etapa debe tener sus fundamentos propios. No se debe asumir que una secuencia es universal si existen vías distintas, excepciones o supuestos especiales.

## 11. Consultas por plazos

Para preguntas de plazo, recuperar:
- disposición que establece el plazo;
- sujeto obligado;
- actuación que debe realizar;
- cantidad y unidad;
- clase de días;
- evento inicial;
- reglas de suspensión, interrupción o excepción;
- fecha de vigencia de esa redacción.

El motor distinguirá:
- plazo para que una autoridad actúe;
- plazo para que el interesado presente documentos;
- plazo para que otra entidad complete una etapa;
- plazo total estimado del procedimiento.

No sumará plazos de etapas diferentes como si constituyeran un plazo legal total, salvo que la norma lo establezca expresamente. Tampoco calculará vencimientos si faltan datos esenciales.

## 12. Respuesta cuando no hay resultados suficientes

El motor debe distinguir:
- no se encontró una disposición;
- se encontró una disposición, pero no se verificó;
- hay texto, pero falta determinar vigencia;
- hay normas contradictorias o relaciones pendientes;
- la pregunta no aporta un dato esencial;
- el tema parece estar fuera del alcance documental disponible.

En estos casos puede:
- explicar qué buscó;
- presentar resultados preliminares etiquetados;
- indicar qué evidencia falta;
- pedir una aclaración concreta;
- abstenerse de una conclusión categórica.

No debe inventar artículos, completar citas ni atribuir una regla a una norma por similitud temática.

## 13. Ejemplos de comportamiento esperado

### Consulta A: referencia exacta
«¿Qué establece el artículo 11 de la Resolución INAENE 2/2026?»

Acción:
- localizar el instrumento por emisor, tipo, número y año;
- recuperar artículo 11 y su página;
- verificar texto y versión;
- informar estado documental y jurídico;
- citar la fuente.

### Consulta B: lenguaje cotidiano
«¿Cuánto tiempo tiene el municipio para responder mi solicitud?»

Acción:
- detectar autoridad, procedimiento y plazo;
- buscar texto completo y semántico;
- recuperar artículos procedimentales;
- localizar el evento inicial del cómputo;
- revisar excepciones y vigencia;
- preguntar qué solicitud es si no puede determinarse el procedimiento.

### Consulta C: historia normativa
«¿Qué decía la norma antes de su modificación?»

Acción:
- identificar fecha histórica;
- reconstruir versión anterior;
- localizar norma modificativa;
- mostrar ambos textos con fechas de efecto y referencias.

### Consulta D: ámbito de aplicación
«¿Esta exención tributaria se aplica a mi Mipyme privada?»

Acción:
- recuperar la disposición fiscal;
- identificar beneficiarios expresos;
- comprobar condiciones, exclusiones y ámbito subjetivo;
- no extrapolar beneficios dirigidos a Mipymes estatales;
- abstenerse si la condición del contribuyente o el alcance normativo no están claros.

## 14. Evaluación del motor

Se construirá un conjunto de preguntas de prueba con respuestas jurídicas previamente cotejadas.

Métricas y controles:
- recuperación de la disposición correcta entre los primeros resultados;
- precisión de los resultados mostrados;
- cobertura de artículos y disposiciones transitorias relevantes;
- exactitud de filtros de vigencia;
- exactitud del ámbito subjetivo;
- trazabilidad completa de citas;
- capacidad de detectar relaciones normativas;
- tasa de resultados sin fundamento;
- tasa de abstención correcta ante evidencia insuficiente;
- consistencia al consultar distintas fechas.

No se considerará exitoso un motor que responda mucho si lo hace con fundamentos incorrectos. La precisión jurídica y la trazabilidad prevalecen sobre la fluidez.

## 15. Primera batería de pruebas

1. «¿Qué pasos se requieren para constituir una Mipyme privada?»
2. «¿Qué documentos acompañan la solicitud de creación?»
3. «¿Qué plazo tiene la autoridad para decidir?»
4. «¿Qué ocurre si la solicitud presenta defectos?»
5. «¿Qué trámites siguen a la aprobación?»
6. «¿Qué artículos regulan el capital inicial y su depósito?»
7. «¿Qué cambia cuando se modifica el domicilio?»
8. «¿Qué permisos se mantienen para un negocio preexistente?»
9. «¿Qué normas posteriores modificaron el régimen aplicable?»
10. «¿Qué disposición estaba vigente en una fecha histórica determinada?»

Las respuestas de referencia deberán ser revisadas contra la Gaceta Oficial antes de usarse como patrón de evaluación.

## 16. Arquitectura lógica de la búsqueda

La secuencia funcional será:

1. recibir consulta y fecha de referencia;
2. analizar intención, sujeto, acción y materia;
3. ejecutar búsqueda exacta y textual;
4. ejecutar búsqueda semántica;
5. expandir mediante relaciones normativas confirmadas;
6. aplicar filtros de fecha, ámbito y verificación;
7. ordenar candidatos explicando los motivos;
8. construir conjunto de evidencia;
9. detectar insuficiencias o contradicciones;
10. entregar evidencia al motor de razonamiento.

La implementación podrá ejecutar algunos canales en paralelo, pero los filtros jurídicos y la comprobación temporal deben formar parte del resultado final.

## 17. Límites y decisiones pendientes

Este documento define comportamiento funcional, no una selección tecnológica. Quedan pendientes:
- motor de búsqueda de texto;
- tecnología de búsqueda semántica y embeddings;
- almacenamiento de índices;
- estrategia de actualización incremental;
- lenguaje y framework;
- proveedor de modelo de lenguaje;
- infraestructura y despliegue.

La selección se hará después de probar el diseño con documentos reales y medir la calidad de recuperación.
