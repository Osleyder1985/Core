# Motor de razonamiento jurídico de Core v1

**Estado:** propuesta funcional.  
**Ámbito inicial:** legislación cubana aplicable a Mipymes privadas.  
**Dependencias:** modelo de almacenamiento jurídico v1, lector documental e ingesta v1, mecanismo de verificación jurídica v1 y motor de búsqueda jurídica v1.  
**Principio rector:** toda conclusión debe derivarse de evidencia normativa identificable, distinguir texto expreso de razonamiento y mostrar los límites de lo que puede afirmarse.

## 1. Objetivo

El motor de razonamiento recibe:
- la pregunta del usuario;
- la fecha relevante;
- el ámbito y los hechos conocidos del caso;
- el conjunto de disposiciones recuperadas por el motor de búsqueda;
- los estados de verificación y las relaciones normativas disponibles.

Su función es construir una respuesta comprensible y jurídicamente trazable, no sustituir a una autoridad competente ni crear derecho.

Debe:
- determinar qué cuestiones jurídicas plantea la consulta;
- identificar los sujetos, hechos, condiciones y fechas relevantes;
- extraer reglas de las disposiciones aplicables;
- relacionar regla general, excepciones, requisitos y consecuencias;
- detectar vacíos, contradicciones y hechos desconocidos;
- formular conclusiones proporcionales a la evidencia;
- citar los fundamentos concretos;
- abstenerse de afirmaciones categóricas cuando la evidencia no alcance.

## 2. Principios no negociables

1. Ninguna conclusión jurídica sin fundamento recuperable.
2. El texto literal y el análisis del sistema se almacenan y muestran por separado.
3. La IA no inventa normas, artículos, autoridades, requisitos, plazos ni excepciones.
4. Una disposición no se aplica a una Mipyme privada solo porque mencione «Mipyme»; debe comprobarse el ámbito subjetivo y material.
5. La fecha de la consulta y la fecha de los hechos pueden cambiar la norma aplicable.
6. Las modificaciones parciales no se tratan como derogaciones totales.
7. La relación entre normas debe tener evidencia y alcance comprobados.
8. Los hechos no aportados por el usuario no se presumen.
9. Las interpretaciones discutibles se identifican como tales.
10. La respuesta debe exponer incertidumbre relevante y no ocultarla con lenguaje seguro.

## 3. Preparación del caso

El sistema construirá una ficha interna con:
- pregunta original;
- objetivo práctico del usuario;
- sujetos involucrados;
- hechos expresamente aportados;
- hechos desconocidos;
- actividad o materia;
- territorio, cuando sea relevante;
- fechas de los hechos y fecha de consulta;
- procedimiento o relación jurídica;
- documentos mencionados;
- preguntas jurídicas que deben resolverse.

No debe convertir una suposición del modelo en un hecho. Cada hecho se etiqueta como:
- aportado por el usuario;
- extraído de documento aportado;
- obtenido de una fuente normativa;
- inferido como hipótesis;
- desconocido o pendiente.

Si falta un dato esencial que pueda cambiar la respuesta, el sistema debe formular una pregunta concreta o presentar escenarios condicionados.

## 4. Descomposición de la consulta en cuestiones jurídicas

Una consulta compleja se divide en preguntas más pequeñas.

Ejemplo: «Quiero crear una Mipyme privada. ¿Qué tengo que hacer y cuánto demora?»

Cuestiones:
1. ¿Qué régimen regula la creación de una Mipyme privada?
2. ¿Quién puede presentar la solicitud?
3. ¿Qué información y documentos se exigen?
4. ¿Qué autoridad recibe y decide?
5. ¿Qué plazo tiene cada organismo?
6. ¿Qué ocurre si hay defectos o causas de denegación?
7. ¿Qué trámites siguen a la aprobación?
8. ¿Qué inscripciones y trámites fiscales, notariales, registrales y bancarios son necesarios?
9. ¿Qué excepciones o vías especiales pueden aplicar?

Cada cuestión debe resolverse con sus propias disposiciones y no con una cita general al documento completo.

## 5. Representación de una regla jurídica

Para razonar, cada regla se representará conceptualmente con:
- sujeto o destinatario;
- conducta, derecho, obligación o prohibición;
- objeto;
- autoridad competente;
- condición o supuesto de hecho;
- consecuencia jurídica;
- excepciones;
- plazo y evento inicial, si existen;
- ámbito territorial y material;
- periodo temporal de aplicación;
- fundamento exacto;
- estado de verificación;
- tipo de afirmación: expresa o derivada.

Las reglas estructuradas por IA se consideran propuestas hasta que superen la revisión definida. El motor puede utilizar reglas pendientes para explorar hipótesis internas, pero no presentarlas como fundamento confirmado.

## 6. Clasificación de afirmaciones

Toda respuesta distinguirá, cuando corresponda:

### A. Texto expreso
Lo que una disposición dice literalmente. Se acompaña de cita y referencia.

### B. Síntesis fiel
Resumen del contenido de una o varias disposiciones que no añade una condición nueva. Se citan los fundamentos.

### C. Consecuencia directa
Conclusión que se desprende necesariamente de combinar disposiciones verificadas, sin resolver una controversia interpretativa significativa. Se explica el razonamiento.

### D. Interpretación razonada
Lectura posible del texto a partir de su contexto, estructura y relaciones normativas. Se identifica como interpretación del sistema, no como criterio oficial.

### E. Hipótesis condicionada
Resultado que solo sería aplicable si se confirma un hecho o condición que aún se desconoce.

### F. Cuestión no resuelta
Punto que no puede concluirse por falta de norma, evidencia, claridad o por existir una controversia que requiere autoridad o asesoramiento especializado.

No se presentará una interpretación razonada como texto expreso ni una hipótesis como hecho probado.

## 7. Secuencia de razonamiento

1. Recibir el expediente de evidencia del buscador.
2. Confirmar fecha y ámbito de la consulta.
3. Verificar que las disposiciones candidatas tienen texto, fuente y localizador.
4. Comprobar versión y estado jurídico para la fecha relevante.
5. Identificar sujetos, supuestos, condiciones y excepciones.
6. Construir reglas jurídicas vinculadas a cada disposición.
7. Comparar las reglas con los hechos conocidos.
8. Detectar requisitos acumulativos, alternativos y condicionales.
9. Examinar concordancias y posibles conflictos normativos.
10. Resolver cada cuestión o marcarla como pendiente.
11. Comprobar que cada afirmación de la respuesta tenga fundamento.
12. Generar respuesta con citas, advertencias y pasos prácticos cuando proceda.

## 8. Reglas, excepciones y condiciones

El motor debe distinguir:
- requisitos acumulativos: deben cumplirse todos;
- requisitos alternativos: basta una de las vías previstas;
- condiciones suspensivas o previas;
- excepciones expresas;
- prohibiciones;
- facultades discrecionales;
- obligaciones sujetas a plazo;
- consecuencias por incumplimiento.

No debe transformar una facultad de la autoridad en una obligación automática ni una posibilidad en un derecho garantizado.

Cuando una excepción esté prevista, se debe comprobar si los hechos del caso encajan realmente en ella. No se generaliza una excepción más allá de su texto y ámbito.

## 9. Análisis de procedimientos y secuencias

Para procedimientos administrativos o de constitución, Core puede construir una secuencia de etapas:
- actuación del interesado;
- recepción por la autoridad;
- revisión;
- subsanación, si procede;
- decisión;
- notificación;
- actuaciones de otros organismos;
- inscripción y formalización;
- obligaciones posteriores.

Cada etapa tendrá:
- responsable;
- acto requerido;
- condición de inicio;
- plazo expreso, si existe;
- documento o resultado;
- fundamento normativo;
- dependencia de etapas anteriores;
- excepciones;
- nivel de verificación.

No se afirmará que todos los pasos son obligatorios para todos los casos si existen vías, supuestos o excepciones diferentes.

## 10. Cálculo y explicación de plazos

El motor debe identificar:
- quién debe actuar;
- qué actuación debe realizar;
- cantidad y unidad;
- días hábiles, naturales o no especificados;
- evento que inicia el cómputo;
- reglas especiales de suspensión o interrupción;
- fecha de vigencia de la disposición.

Distinguirá plazo legal de duración estimada. No sumará automáticamente plazos de organismos distintos para afirmar un plazo total del procedimiento.

Si falta el evento inicial, calendario aplicable u otra regla necesaria, explicará el plazo tal como está escrito y dirá por qué no puede calcular una fecha límite fiable.

## 11. Relaciones entre normas y posibles conflictos

Cuando dos o más disposiciones sean relevantes:
- comprobar jerarquía y competencia normativa solo con base en datos verificables;
- identificar especialidad, generalidad y ámbito de cada norma;
- comprobar fechas de publicación y efecto;
- revisar derogaciones, modificaciones y transitorias;
- identificar si existe incompatibilidad real o solo regulan aspectos distintos;
- no declarar derogación tácita de forma automática.

Si la solución exige interpretación jurídica controvertida, el motor debe presentar las disposiciones y la tensión detectada, explicar las alternativas y abstenerse de afirmar una solución definitiva.

## 12. Tratamiento de información incompleta

El motor clasificará cada elemento decisivo:
- confirmado;
- probable, pendiente de cotejo;
- desconocido;
- contradictorio;
- no aplicable.

Si el usuario no aporta un dato decisivo, podrá:
- preguntar por ese dato;
- presentar escenarios condicionales;
- explicar qué documento o hecho permitiría decidir.

No debe completar por intuición la forma societaria, actividad, municipio, situación fiscal, fecha del trámite ni condición del solicitante.

## 13. Generación de respuesta

Estructura recomendada, adaptada a la complejidad:
1. respuesta breve y directa;
2. explicación de la regla aplicable;
3. pasos, requisitos o consecuencias;
4. plazos y eventos iniciales;
5. excepciones y condiciones;
6. fundamentos normativos precisos;
7. advertencias sobre vigencia o hechos pendientes;
8. fecha de comprobación.

Cada fundamento debe identificar:
- tipo, número y año de la norma;
- organismo emisor;
- artículo, apartado o disposición;
- Gaceta, edición y fecha;
- página o localizador;
- versión y fecha de aplicación;
- estado de verificación.

Cuando una conclusión combine varios artículos, debe indicar qué aporta cada uno.

## 14. Control de citas y afirmaciones

Antes de entregar la respuesta, un validador comprobará:
- que cada cita existe en el catálogo;
- que la referencia corresponde al texto citado;
- que el artículo pertenece a la norma identificada;
- que la página y fuente son correctas;
- que la versión es aplicable a la fecha indicada;
- que el ámbito incluye al sujeto del caso;
- que la afirmación no excede el alcance del texto;
- que no se citan normas pendientes como si estuvieran verificadas.

Las afirmaciones sin soporte suficiente se eliminan, reformulan como hipótesis o se marcan como no resueltas.

## 15. Límites de autoridad y seguridad

Core:
- no emite decisiones administrativas;
- no concede licencias ni autorizaciones;
- no sustituye la interpretación auténtica de los órganos competentes;
- no garantiza resultados de trámites;
- no presenta su razonamiento como jurisprudencia o criterio oficial;
- no debe fabricar documentos, certificados o citas;
- no debe aconsejar ocultar información o incumplir obligaciones.

En casos de alto impacto, contradicción normativa, sanciones, litigios o incertidumbre relevante, debe recomendar comprobar el criterio con la autoridad competente o un profesional del Derecho.

## 16. Ejemplo de respuesta estructurada

Consulta hipotética: «¿Cuánto tiempo tiene una autoridad para decidir una solicitud?»

El motor no responderá solo con un número. Deberá comprobar:
- qué procedimiento es;
- cuál autoridad debe decidir;
- qué artículo establece el plazo;
- desde qué hecho comienza;
- si son días hábiles o naturales;
- si existe suspensión o subsanación;
- qué versión estaba vigente en la fecha del caso.

Respuesta conceptual:
«La disposición X establece un plazo de [cantidad y unidad] para [actuación de la autoridad]. El cómputo comienza desde [evento, si está expresamente identificado]. La regla se encuentra en el artículo [número], apartado [si procede], de [norma], publicada en [Gaceta]. No puedo determinar la fecha exacta de vencimiento sin confirmar [dato faltante].»

Los corchetes representan campos que deben completarse solo con evidencia verificada; nunca son valores para inventar.

## 17. Evaluación del razonamiento

Se construirá un conjunto de casos revisados por personas con conocimiento jurídico.

Cada caso tendrá:
- consulta;
- hechos conocidos y desconocidos;
- fecha de referencia;
- normas y artículos pertinentes;
- respuesta de referencia;
- razonamiento esperado;
- excepciones;
- advertencias obligatorias;
- criterios de abstención.

Se evaluará:
- exactitud de la regla identificada;
- aplicación correcta al sujeto;
- tratamiento de fechas y versiones;
- detección de excepciones;
- exactitud de plazos;
- calidad y precisión de citas;
- distinción entre texto e interpretación;
- reconocimiento de incertidumbre;
- ausencia de afirmaciones sin fundamento.

La fluidez de la respuesta no compensará un error jurídico.

## 18. Primera prueba integral

Caso de prueba:
«Quiero constituir una Mipyme privada en Cuba. Explícame el procedimiento, los documentos, los organismos que intervienen, los plazos y qué puede detener o impedir la tramitación.»

El motor deberá:
1. aclarar los hechos que puedan cambiar el procedimiento;
2. recuperar el régimen aplicable a Mipymes privadas;
3. usar solo versiones y artículos verificados para la fecha de referencia;
4. separar etapas y organismos;
5. distinguir plazos expresos de duración total;
6. identificar defectos, suspensiones, denegaciones y excepciones;
7. fundamentar cada paso;
8. advertir cualquier extremo no verificado.

La Resolución INAENE 2/2026 y las normas relacionadas solo podrán usarse como fundamento definitivo después del cotejo oficial y la verificación de sus efectos.

## 19. Límites y decisiones pendientes

Este documento define comportamiento funcional. No selecciona:
- modelo de lenguaje;
- proveedor;
- framework de agentes;
- motor de reglas;
- base de datos;
- lenguaje de programación;
- infraestructura.

La implementación se decidirá después de probar el flujo completo con un corpus jurídico pequeño y validado.
