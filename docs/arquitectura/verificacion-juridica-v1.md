# Mecanismo de verificación jurídica de Core v1

**Estado:** propuesta funcional.  
**Ámbito inicial:** legislación cubana aplicable a Mipymes privadas.  
**Dependencias:** modelo de almacenamiento jurídico v1 y lector documental e ingesta v1.  
**Principio rector:** ninguna conclusión sobre autenticidad, exactitud o vigencia se considera confirmada sin evidencia identificable y una cadena de verificación auditable.

## 1. Propósito

Este mecanismo determina qué puede afirmar Core sobre cada documento y disposición, con qué nivel de confianza y sobre qué evidencia.

Debe responder por separado:
1. ¿La fuente es oficial y corresponde a la publicación identificada?
2. ¿El texto extraído reproduce correctamente el contenido publicado?
3. ¿Qué situación jurídica tiene la disposición para una fecha determinada?
4. ¿Qué normas posteriores modifican, adicionan, sustituyen, derogan o condicionan su aplicación?
5. ¿Qué puntos siguen sin poder determinarse?

La IA puede localizar indicios, proponer relaciones y señalar contradicciones. La confirmación debe apoyarse en fuentes y controles verificables.

## 2. Tres dimensiones independientes

### A. Verificación de fuente
Estados propuestos:
- fuente no identificada;
- fuente secundaria identificada;
- fuente oficial localizada;
- publicación oficial cotejada;
- autenticidad o integridad cuestionada.

### B. Verificación textual
Estados propuestos:
- extracción automática pendiente de cotejo;
- cotejo parcial;
- cotejo completo;
- discrepancia detectada;
- ilegible o no verificable.

### C. Verificación jurídica
Estados propuestos:
- análisis pendiente;
- vigencia comprobada para una fecha;
- vigencia con modificaciones comprobadas;
- derogación total comprobada;
- derogación parcial comprobada;
- aplicación temporal agotada;
- efectos condicionados o transitorios;
- situación incierta por falta de evidencia.

Estos estados no se sustituyen unos a otros. Por ejemplo, «publicación oficial cotejada» no significa «vigente».

## 3. Jerarquía y tratamiento de fuentes

Core priorizará:
1. Publicación de la Gaceta Oficial de la República de Cuba.
2. Otras publicaciones o repositorios institucionales oficiales, cuando resulten pertinentes.
3. Copias de repositorios secundarios, bases académicas o publicaciones informativas, solo como apoyo para localizar o contrastar.

Cada fuente conserva su clase y procedencia. Una copia alojada fuera del dominio oficial no se transforma en fuente primaria por reproducir el encabezado de la Gaceta.

Cuando no pueda accederse al ejemplar oficial:
- registrar la limitación;
- conservar la copia secundaria y su procedencia;
- permitir análisis preliminar claramente etiquetado;
- impedir que el sistema declare cotejo oficial o certeza jurídica basada únicamente en esa copia.

## 4. Verificación de identidad de la publicación

El revisor comprobará, cuando esos datos estén presentes:
- número y edición de la Gaceta;
- fecha de publicación;
- identificador GOC;
- número y año del instrumento;
- título oficial;
- organismo emisor;
- páginas donde aparece;
- correspondencia entre portada, índice y texto.

Las discrepancias se registran expresamente. No se resuelven eligiendo automáticamente el dato más frecuente.

La identificación interna de Core debe ser estable y no depender solo del número de la norma.

## 5. Cotejo del texto

El cotejo debe realizarse por página y por unidad jurídica.

Controles:
- número y orden de páginas;
- encabezados y pies;
- título y datos del instrumento;
- numeración de artículos;
- apartados e incisos;
- cifras, fechas y porcentajes;
- nombres de organismos y sujetos;
- negaciones y excepciones;
- plazos y unidades de tiempo;
- referencias a otras disposiciones;
- disposiciones transitorias, finales y derogatorias;
- anexos y tablas.

Las diferencias entre OCR y fuente se clasifican:
- error tipográfico de extracción;
- pérdida de carácter o acento;
- confusión de cifra o letra;
- salto u orden incorrecto;
- omisión de texto;
- estructura mal segmentada;
- diferencia real entre dos versiones documentales;
- discrepancia no resuelta.

Las correcciones deben guardar el texto original extraído, el texto corregido, la evidencia visual o documental, quién corrigió, cuándo y por qué.

## 6. Detección de normas relacionadas

El sistema buscará relaciones en:
- cláusulas expresas de modificación o derogación;
- disposiciones finales y transitorias;
- remisiones dentro del articulado;
- referencias en normas posteriores;
- textos oficiales de modificaciones y versiones concordadas;
- otras fuentes institucionales pertinentes.

Cada relación candidata debe incluir:
- disposición que produce el efecto;
- disposición afectada;
- tipo de relación propuesto;
- cita literal que la sustenta;
- fuente, página y ubicación;
- fecha de publicación de la norma modificativa;
- fecha de efecto, si está expresamente establecida;
- alcance propuesto: total, parcial o por determinar;
- estado de verificación;
- notas sobre contradicciones o interpretación pendiente.

## 7. Tipos de relaciones y reglas de confirmación

### Modifica
Confirmar qué texto o elemento cambia y desde cuándo produce efecto. No marcar toda la norma como modificada si el cambio afecta solo artículos o apartados concretos.

### Adiciona
Identificar el nuevo contenido, su ubicación y su fecha de efecto.

### Sustituye
Conservar la redacción anterior y registrar la nueva redacción, el ámbito sustituido y el momento en que opera el reemplazo.

### Deroga
Determinar si la derogación es total o parcial y comprobar la disposición que la establece. No inferir una derogación expresa a partir de una mera referencia posterior.

### Complementa o desarrolla
Registrar que una norma contiene reglas adicionales o desarrolla otra, sin asumir que modifica o deroga el texto base.

### Remite
Registrar la remisión y el objeto al que conduce. Comprobar si la remisión es estática o dinámica cuando el texto y el contexto permitan determinarlo; de lo contrario, dejarlo pendiente.

### Exceptúa o condiciona
Identificar el supuesto concreto, los sujetos y el alcance de la excepción o condición.

### Relación implícita o posible incompatibilidad
No declarar automáticamente derogación tácita, prevalencia o pérdida de vigencia. Elevar a revisión jurídica, registrar las normas implicadas y explicar por qué existe una posible tensión.

## 8. Determinación de vigencia por fecha

La vigencia no se guarda como una etiqueta única e inmutable. Core debe responder para una fecha de consulta determinada.

Para ello examinará:
- fecha de publicación;
- cláusula de entrada en vigor;
- plazo entre publicación y vigencia;
- disposiciones transitorias;
- modificaciones posteriores y sus fechas de efecto;
- derogaciones expresas;
- límites temporales;
- condiciones de aplicación;
- ámbito material, territorial y subjetivo;
- disposiciones de continuidad o conservación de efectos.

Si la norma establece que entra en vigor cierto número de días después de su publicación, el sistema debe registrar la regla y verificar el cómputo aplicable antes de fijar una fecha concreta. No debe asumir si el día inicial se incluye cuando la norma o la regla aplicable no permiten determinarlo.

La vigencia de una norma y la aplicabilidad de un artículo a un sujeto o caso concreto son preguntas distintas.

## 9. Línea temporal normativa

Para cada instrumento se construirá una secuencia de eventos:
- publicación;
- entrada en vigor;
- modificación;
- adición;
- sustitución;
- derogación total o parcial;
- vencimiento;
- inicio o fin de un régimen transitorio;
- publicación de texto concordado u oficial consolidado.

Cada evento apunta a la disposición que lo establece y a la evidencia que permite fecharlo.

Las versiones anteriores se conservan. La consulta histórica debe poder reconstruir qué texto estaba vigente en una fecha pasada, siempre que exista evidencia suficiente.

## 10. Verificación de ámbito de aplicación

Antes de utilizar una disposición en una respuesta sobre Mipymes privadas, Core comprobará:
- sujetos a los que se dirige;
- tipo de actor económico;
- carácter privado o estatal, cuando sea relevante;
- actividad o sector regulado;
- territorio;
- condiciones y excepciones;
- fecha del supuesto consultado.

No se extrapolarán automáticamente reglas aplicables a Mipymes estatales, cooperativas, trabajadores por cuenta propia u otros sujetos a Mipymes privadas.

Cuando el ámbito no esté claro, la respuesta debe exponer la duda y evitar presentar la norma como aplicable sin matices.

## 11. Registro de verificación

Cada comprobación guardará:
- identificador del registro;
- objeto comprobado: fuente, instrumento, versión, artículo, relación, regla o plazo;
- pregunta o criterio de verificación;
- resultado;
- evidencia exacta;
- fuente y localizador;
- responsable o revisor;
- fecha;
- método: automático, cotejo humano o revisión jurídica;
- observaciones;
- estado anterior y estado resultante.

Los registros son históricos. Una verificación nueva no borra una anterior; puede corregirla o dejar constancia de que una conclusión previa quedó superada.

## 12. Niveles de publicación y uso

### Nivel 0 — Detectado
Solo existe una referencia o mención. No usar como fundamento.

### Nivel 1 — Capturado
Existe un archivo y procedencia registrada. Puede iniciar extracción, no permite afirmar autenticidad oficial.

### Nivel 2 — Extraído
Existe texto estructurado, aún no cotejado. Solo uso interno de revisión.

### Nivel 3 — Cotejado documentalmente
Identidad y texto cotejados con la publicación oficial disponible. La vigencia puede seguir pendiente.

### Nivel 4 — Verificado jurídicamente
Se han revisado vigencia, relaciones normativas y ámbito para una fecha determinada, con evidencia registrada.

### Nivel 5 — Aprobado para respuestas
El contenido cumple controles de calidad, trazabilidad y revisión definidos para su nivel de riesgo. Puede fundamentar respuestas dentro del ámbito verificado.

Un instrumento puede tener unidades con niveles distintos. Por ejemplo, algunos artículos pueden estar cotejados y otros pendientes. El nivel de aprobación debe asignarse por unidad cuando corresponda, no solo al PDF completo.

## 13. Reglas de abstención

Core debe abstenerse de dar una conclusión categórica cuando:
- no se ha localizado una fuente oficial y la cuestión depende de exactitud literal;
- existe discrepancia entre versiones;
- falta la disposición que supuestamente modifica o deroga;
- no se ha determinado la fecha de efecto;
- el alcance de una derogación parcial es incierto;
- hay tensión entre normas que exige interpretación jurídica;
- el ámbito subjetivo no está claro;
- el texto está incompleto o el OCR es dudoso en una parte decisiva.

La abstención no significa silencio: Core puede explicar qué se encontró, qué falta y qué documento permitiría resolverlo.

## 14. Aplicación piloto: Resolución INAENE 2/2026

La verificación piloto deberá:
1. localizar el ejemplar correspondiente en la Gaceta Oficial;
2. cotejar número, edición, fecha, identificador y páginas;
3. comprobar el texto íntegro y la cantidad real de artículos y disposiciones;
4. revisar las cláusulas de entrada en vigor;
5. cotejar cada artículo relevante con el expediente preliminar;
6. identificar normas citadas y normas posteriores que la afecten;
7. verificar por separado cada relación modificativa o derogatoria;
8. revisar plazos, eventos iniciales y sujetos obligados;
9. registrar resultados y discrepancias;
10. asignar nivel de publicación por unidad jurídica.

El expediente preliminar existente se considera material de trabajo, no prueba de verificación.

## 15. Criterios de aceptación

El mecanismo se considera funcionalmente adecuado si:
- cada dato tiene procedencia;
- cada artículo cotejado tiene localizador de página;
- las diferencias quedan documentadas;
- fuente, texto y vigencia tienen estados independientes;
- las relaciones normativas tienen evidencia y alcance;
- la línea temporal permite reconstruir versiones;
- la aplicabilidad a Mipymes privadas se comprueba expresamente;
- las incertidumbres son visibles;
- las respuestas pueden citar artículo, apartado, norma, Gaceta y fecha de comprobación;
- una revisión posterior puede corregir una conclusión sin borrar el historial.

## 16. Límites y decisiones pendientes

Este diseño no sustituye la interpretación auténtica de las autoridades ni el asesoramiento jurídico profesional. Core debe distinguir entre:
- texto expreso;
- consecuencia que se desprende directamente del texto;
- interpretación razonada;
- cuestión controvertida o no resuelta.

No se eligen aún tecnologías, motores de reglas ni proveedores de IA. Primero debe validarse el procedimiento con documentos reales y casos de prueba.

