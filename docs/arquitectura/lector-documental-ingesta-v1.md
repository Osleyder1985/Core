# Lector documental de Core: proceso de ingesta v1

**Estado:** propuesta funcional para revisión.  
**Ámbito inicial:** Gaceta Oficial de la República de Cuba y legislación aplicable a Mipymes privadas.  
**Dependencia:** modelo de almacenamiento jurídico v1 aprobado.  
**Principio rector:** automatizar la captura y estructuración, pero no confundir extracción automática con verificación jurídica.

## 1. Objetivo

Convertir una publicación jurídica en registros consultables y trazables:
- conservar el archivo recibido;
- registrar de dónde procede y cuándo se obtuvo;
- extraer texto y páginas;
- reconocer instrumentos y unidades jurídicas;
- identificar posibles relaciones con otras normas;
- someter los resultados a controles de calidad;
- permitir revisión humana;
- publicar únicamente los elementos que cumplan los criterios definidos.

El lector no decide por sí solo que una norma está vigente ni emite interpretaciones jurídicas auténticas.

## 2. Flujo general

1. Descubrimiento de una publicación.
2. Registro de la fuente y del documento candidato.
3. Descarga y conservación del original.
4. Comprobación de integridad y legibilidad.
5. Clasificación del PDF: texto digital, imagen escaneada o mixto.
6. Extracción de texto y OCR cuando sea necesario.
7. Segmentación por páginas y estructura jurídica.
8. Identificación de instrumentos, artículos y disposiciones.
9. Extracción de metadatos, plazos y referencias normativas.
10. Validaciones automáticas.
11. Revisión humana según nivel de riesgo.
12. Publicación en el catálogo y los índices de Core.
13. Registro de auditoría y posibilidad de reprocesamiento.

Cada etapa produce un resultado registrado. Si una etapa falla, el documento queda en estado de error o revisión; no se publica silenciosamente como completo.

## 3. Descubrimiento y registro de fuentes

La fuente primaria de referencia es la Gaceta Oficial de la República de Cuba.

Por cada publicación candidata se registrará:
- sitio o institución de origen;
- URL exacta de la página de publicación;
- URL exacta del archivo, si es distinta;
- número y edición de la Gaceta;
- fecha de publicación;
- fecha y hora de consulta;
- título o descripción visible;
- tipo de archivo;
- identificador oficial visible, si existe;
- estado de acceso;
- observaciones.

La automatización debe respetar las condiciones de acceso del sitio y no eludir controles técnicos. Si no existe un mecanismo estable de descarga, el documento podrá incorporarse mediante carga manual, conservando la referencia a su origen.

La búsqueda en fuentes secundarias puede ayudar a descubrir una norma, pero la procedencia debe quedar identificada y no elevarse a fuente primaria por el hecho de contener una copia.

## 4. Captura y conservación del original

Al recibir un archivo:
- guardar el archivo original sin modificar;
- asignar un identificador interno de ingesta;
- calcular SHA-256;
- registrar nombre, formato, tamaño y fecha de captura;
- conservar URL y metadatos de procedencia;
- comprobar que el archivo abre y que su número de páginas es legible;
- detectar duplicados por hash, sin borrar la procedencia de cada copia.

Si dos archivos tienen el mismo nombre pero distinto hash, no deben tratarse como el mismo documento. Si tienen hash idéntico, pueden compartir el objeto binario conservando registros separados de origen y captura.

## 5. Clasificación y extracción

El sistema clasificará el PDF como:
- **digital:** contiene texto seleccionable;
- **escaneado:** las páginas son imágenes;
- **mixto:** combina texto digital e imágenes.

Tratamiento:
- Digital: extraer texto conservando página y orden.
- Escaneado: ejecutar OCR por página.
- Mixto: extraer texto digital y aplicar OCR únicamente donde falte o sea insuficiente.

Por cada página se conservará:
- número de página del archivo;
- texto extraído;
- método de extracción;
- idioma detectado, si está disponible;
- indicador de calidad o confianza;
- advertencias de rotación, baja resolución, páginas vacías o ilegibles.

El texto OCR es una representación derivada. Nunca sustituye el PDF original ni debe presentarse como transcripción oficial sin cotejo.

## 6. Normalización sin pérdida

Se podrán crear versiones normalizadas para búsqueda:
- corrección de saltos de línea producidos por maquetación;
- unión de palabras partidas al final de línea cuando sea inequívoco;
- normalización de espacios;
- conservación de tildes, signos, numeración y puntuación;
- identificación de encabezados, pies de página y números impresos.

Regla esencial: conservar por separado el texto bruto extraído y el texto normalizado. No corregir silenciosamente cifras, fechas, nombres de organismos, negaciones, referencias legales ni plazos.

Toda corrección manual debe dejar rastro: texto anterior, texto corregido, responsable, fecha y motivo.

## 7. Segmentación jurídica

El lector intentará reconocer:
- título y datos de identificación del instrumento;
- parte, libro, título, capítulo y sección;
- artículos;
- apartados, numerales e incisos;
- disposiciones especiales, transitorias, finales y derogatorias;
- anexos, tablas y formularios.

La segmentación debe aceptar estructuras irregulares y documentos que contengan más de un instrumento.

Cada fragmento debe conservar:
- página inicial y final;
- posición dentro de la página cuando esté disponible;
- unidad superior;
- numeración literal;
- texto bruto y normalizado;
- nivel de confianza;
- estado de revisión.

Si no se puede determinar con seguridad dónde empieza o termina un artículo, el sistema debe marcar el límite como dudoso en vez de inventarlo.

## 8. Identificación y extracción de metadatos

El lector podrá proponer:
- tipo de instrumento;
- número y año;
- título;
- organismo emisor;
- fecha de emisión;
- fecha de publicación;
- fecha de entrada en vigor;
- Gaceta y edición;
- identificador GOC;
- materias;
- sujetos regulados;
- ámbito de aplicación.

Los valores extraídos deben incluir referencia al fragmento y página que los sustentan. Los campos ausentes quedan nulos o pendientes; no se completan por conjetura.

La identidad definitiva del instrumento se confirma mediante cotejo de la publicación y, cuando corresponda, otras fuentes oficiales.

## 9. Detección de relaciones normativas

Se buscarán expresiones como:
- modifica;
- adiciona;
- deroga;
- sustituye;
- deja sin efecto;
- complementa;
- desarrolla;
- se remite a;
- excepto lo dispuesto en.

El lector generará **relaciones candidatas** con:
- norma o disposición origen;
- norma o disposición destino propuesta;
- fragmento exacto que contiene la referencia;
- página;
- tipo de relación propuesto;
- nivel de confianza;
- estado de revisión.

No se considerará confirmada una derogación o modificación solo por similitud textual o una mención indirecta. La relación debe verificarse en el texto normativo aplicable y comprobarse su alcance y efecto temporal.

## 10. Extracción de reglas y plazos

Como fase posterior a la segmentación, el lector podrá proponer reglas jurídicas y plazos:
- sujeto obligado;
- conducta o actuación;
- autoridad u órgano;
- condición;
- cantidad y unidad del plazo;
- días hábiles, naturales o no especificados;
- evento inicial del cómputo;
- excepción;
- fundamento literal.

Cada campo debe enlazarse con la disposición que lo respalda. Cuando el evento inicial, el sujeto o la clase de días no esté expresamente determinado, se marcará como no especificado y no se completará por inferencia silenciosa.

## 11. Controles automáticos de calidad

Antes de permitir la revisión o publicación:
- comparar cantidad de páginas del archivo con páginas procesadas;
- detectar páginas sin texto en documentos que deberían contenerlo;
- detectar páginas duplicadas o fuera de orden;
- comprobar que la numeración de artículos no presenta saltos sospechosos;
- detectar artículos repetidos;
- comprobar que cada fragmento conserva página de origen;
- detectar caracteres de OCR anómalos;
- detectar campos identificativos contradictorios;
- verificar que las relaciones candidatas contienen evidencia textual;
- comprobar que ninguna regla o plazo carece de fundamento.

Estos controles generan alertas, no conclusiones jurídicas automáticas. La ausencia de alertas no equivale a verificación jurídica.

## 12. Estados del proceso

Estados sugeridos:
- detectado;
- registrado;
- descarga pendiente;
- capturado;
- integridad comprobada;
- extracción pendiente;
- extraído;
- OCR pendiente;
- segmentación pendiente;
- estructurado automáticamente;
- control de calidad con alertas;
- pendiente de revisión humana;
- en revisión;
- verificado documentalmente;
- publicado para consulta;
- rechazado;
- error de procesamiento;
- sustituido por nueva captura o versión.

El estado del proceso de ingesta es distinto del estado documental y del estado de vigencia jurídica definidos en el modelo de almacenamiento.

## 13. Revisión humana basada en riesgo

Revisión obligatoria antes de publicar:
- identidad de la norma;
- emisor y fechas;
- entrada en vigor;
- texto de artículos relevantes;
- disposiciones modificativas, derogatorias y transitorias;
- relaciones normativas que alteren vigencia o alcance;
- plazos y excepciones;
- cualquier fragmento con OCR dudoso.

La revisión puede priorizarse por impacto. Una errata en un encabezado no tiene el mismo riesgo que confundir «hábiles» con «naturales», omitir una negación o alterar una cifra.

La interfaz futura deberá mostrar PDF y texto extraído en paralelo, con página y fragmento resaltados, para facilitar el cotejo.

## 14. Publicación e indexación

Solo tras superar los controles requeridos:
- guardar los instrumentos y unidades en el catálogo;
- vincularlos a su fuente y archivo original;
- conservar texto bruto y normalizado;
- registrar versión y fecha aplicable cuando estén verificadas;
- publicar relaciones confirmadas;
- indexar texto para búsqueda exacta y semántica;
- aplicar filtros por tipo, organismo, fecha, materia, ámbito y estado;
- registrar qué versión del proceso generó cada dato.

Los elementos pendientes pueden mantenerse en un área de trabajo restringida para revisión, pero no deben aparecer como fundamento jurídico confirmado.

## 15. Reprocesamiento y auditoría

Cada ejecución tendrá:
- identificador de proceso;
- documento de entrada y hash;
- versión del extractor y OCR;
- configuración relevante;
- fecha y duración;
- etapas ejecutadas;
- resultados y alertas;
- errores;
- cambios respecto a ejecuciones anteriores.

Un cambio de OCR o de reglas de segmentación puede requerir reprocesar documentos. El reprocesamiento no debe borrar la extracción anterior ni las revisiones humanas: debe crear una nueva ejecución y permitir comparar resultados.

## 16. Primera prueba piloto

Se propone utilizar una publicación oficial que contenga la Resolución INAENE 2/2026, una vez obtenida y cotejada directamente con la Gaceta Oficial.

Objetivos de la prueba:
1. Capturar el PDF y registrar su procedencia.
2. Calcular y conservar su hash.
3. Extraer todas las páginas.
4. Segmentar los 32 artículos y las disposiciones finales que correspondan, comprobando el contenido real del ejemplar.
5. Mantener la numeración y páginas de origen.
6. Identificar referencias a otras normas como candidatas.
7. Detectar plazos y sujetos obligados como propuestas.
8. Comparar los resultados con el expediente preliminar existente.
9. Registrar errores y correcciones.
10. Publicar únicamente el contenido cotejado.

La cifra de artículos es un objetivo de comprobación del piloto, no una premisa que el lector deba imponer al documento.

## 17. Criterios de aceptación del piloto

- El archivo original puede recuperarse y su hash coincide.
- Todas las páginas están contabilizadas.
- El texto extraído puede rastrearse hasta una página concreta.
- Los artículos y disposiciones se segmentan sin pérdida silenciosa.
- Las dudas de OCR y estructura quedan señaladas.
- Las relaciones normativas aparecen como candidatas hasta ser verificadas.
- Los plazos no se completan con supuestos.
- La revisión humana queda registrada.
- Puede repetirse el proceso sin duplicar ni borrar historia.
- El sistema distingue «extraído», «verificado documentalmente» y «vigente».

## 18. Fuera del alcance de esta versión

Todavía no se seleccionan:
- lenguaje de programación;
- librería PDF u OCR;
- base de datos;
- motor de búsqueda;
- proveedor de modelos de IA;
- infraestructura de alojamiento;
- estrategia de automatización de descargas.

Estas decisiones se tomarán después de validar el flujo y conocer los formatos reales de las publicaciones, los recursos disponibles y las condiciones técnicas de acceso.

## 19. Riesgos que el diseño debe controlar

- OCR que cambie números, fechas, negaciones o plazos.
- PDF incompleto o con páginas faltantes.
- copias secundarias confundidas con publicaciones oficiales.
- varias normas dentro de un mismo archivo.
- normas modificativas que no se detecten por una búsqueda literal simple.
- versiones consolidadas que se presenten erróneamente como oficiales.
- texto normalizado que pierda diferencias jurídicamente relevantes.
- extracción automática confundida con vigencia o interpretación jurídica.

La respuesta segura ante evidencia insuficiente es detener la publicación de ese dato y solicitar revisión, no rellenar el vacío.
