# Diccionario maestro de datos del expediente — versión 1

**Estado:** diseño funcional propuesto. No representa una base de datos implementada ni certifica que todos los campos sean exigidos por ley.

## 1. Propósito

Establecer un catálogo único y controlado de los datos que Core puede recopilar, verificar, reutilizar y presentar en el expediente de creación de una Mipyme privada. Cada dato tendrá definición, finalidad, fuente, momento de recopilación, nivel de verificación, documentos dependientes y reglas de validación.

El principio central es: **recopilar una sola vez, reutilizar con trazabilidad y volver a confirmar cuando cambie o caduque**.

El diccionario conecta la entrevista inteligente, el expediente digital, el itinerario jurídico-operativo, el generador documental, el verificador jurídico y la auditoría.

## 2. Reglas generales

1. Ningún campo se marca como obligatorio legal sin norma vigente, artículo/apartado y fuente verificada.
2. Los campos se clasifican como LEGAL, CONDICIONAL, PROCEDIMENTAL, OPERATIVO o AUXILIAR.
3. Cada dato registra origen y nivel de verificación; una respuesta conversacional no es prueba documental.
4. No se solicita un dato antes de que exista una finalidad concreta.
5. Los datos desconocidos, aproximados o contradictorios permanecen explícitamente marcados.
6. Los documentos finales no incorporan datos aproximados ni campos pendientes sin advertencia visible.
7. Los datos personales se minimizan, protegen y conservan según la legislación aplicable y una política aprobada antes de operar.
8. No se almacenan contraseñas, PIN, códigos de autenticación ni credenciales bancarias.
9. La corrección de un dato alerta a todos los documentos que lo utilizan; no reescribe silenciosamente documentos ya emitidos.
10. Cada campo tiene historial de cambios y fecha de última confirmación.

## 3. Clasificación de datos

| Código | Tipo | Uso |
|---|---|---|
| LEGAL | Dato requerido expresamente por norma | Se recopila por obligación jurídica identificada |
| CONDICIONAL | Dato necesario si se cumple una condición | Se pregunta solo cuando el supuesto se activa |
| PROCEDIMENTAL | Dato exigido por procedimiento o plataforma | Requiere evidencia de la instrucción vigente |
| OPERATIVO | Dato necesario para ejecutar o seguir una etapa | No presentarlo como obligación legal sin fuente |
| AUXILIAR | Dato útil para análisis, planificación o control interno | Opcional, con finalidad explicada |

La clasificación corresponde al uso concreto. Un mismo dato puede ser auxiliar en la ficha de proyecto y procedimental en una solicitud oficial.

## 4. Estados y niveles de verificación

**Estado del valor:** CONFIRMADO_INTERESADO, APROXIMADO, DESCONOCIDO, PENDIENTE, NO_APLICA, RECHAZADO, CONTRADICTORIO o CADUCADO.

**Nivel de verificación:**
- V0_DECLARADO: informado por el interesado.
- V1_DOCUMENTO_APORTADO: existe archivo aportado, aún no autenticado o validado.
- V2_DOCUMENTO_REVISADO: revisión de legibilidad, integridad y correspondencia; no equivale a certificación de autenticidad.
- V3_FUENTE_INSTITUCIONAL: cotejado en fuente institucional competente.
- V4_REVISION_PROFESIONAL: revisión documentada por profesional competente.

No elevar automáticamente el nivel por el transcurso del tiempo o por reutilizar un dato.

## 5. Metadatos obligatorios de cada campo

Cada definición debe contener:
- identificador estable y nombre legible;
- definición precisa;
- tipo de dato y formato;
- clasificación y finalidad;
- fundamento jurídico (instrumento, GOC, artículo/apartado y versión), si aplica;
- etapa de recopilación y sujeto al que se refiere;
- condición de activación;
- regla de validación y valores permitidos;
- origen y nivel de verificación;
- sensibilidad y regla de conservación;
- documentos que utilizan el dato;
- fecha de última confirmación, versión e historial de cambios.

## 6. Catálogo maestro inicial

Las categorías legales son provisionales hasta cotejar cada requisito con la publicación oficial vigente.

### 6.1 Expediente y control temporal

| ID | Campo | Tipo | Clasificación inicial | Regla |
|---|---|---|---|---|
| EXP-001 | Identificador del expediente | UUID | OPERATIVO | Único y no reutilizable |
| EXP-002 | Tipo de procedimiento | Enumeración | PROCEDIMENTAL | Creación, modificación, transformación, fusión, escisión, extinción u otro |
| EXP-003 | Fecha de apertura en Core | Fecha | OPERATIVO | Distinguir de presentación oficial |
| EXP-004 | Fecha de presentación oficial | Fecha/hora | PROCEDIMENTAL | Solo con recibo o evidencia |
| EXP-005 | Estado del trámite | Enumeración | OPERATIVO | No inferir aprobación |
| EXP-006 | Fecha jurídica relevante | Fecha | OPERATIVO | Puede variar según la cuestión |
| EXP-007 | Versión normativa aplicada | Relación a norma | LEGAL | Guardar vigencia, GOC y artículo |
| EXP-008 | Incidencia temporal | Texto/estado | LEGAL | Activar si hay reforma o transición dudosa |

### 6.2 Personas socias

| ID | Campo | Tipo | Clasificación inicial | Regla |
|---|---|---|---|---|
| SOC-001 | Identificador interno de persona | UUID | OPERATIVO | Separado de identificadores oficiales |
| SOC-002 | Nombres y apellidos | Texto | PROCEDIMENTAL | Según documento válido |
| SOC-003 | Documento de identidad y número | Texto protegido | PROCEDIMENTAL | Solo si el trámite lo requiere |
| SOC-004 | Fecha de nacimiento | Fecha | CONDICIONAL | Solo si es necesaria para una comprobación |
| SOC-005 | Nacionalidad | Texto/código | LEGAL/CONDICIONAL | Aplicar regla vigente; no inferir |
| SOC-006 | Residencia o domicilio relevante | Dirección | LEGAL/CONDICIONAL | Diferenciar residencia, domicilio y contacto |
| SOC-007 | Municipio y provincia | Texto/catálogo | PROCEDIMENTAL | Validar catálogo territorial |
| SOC-008 | Medio de contacto | Texto | OPERATIVO | No sustituye domicilio legal |
| SOC-009 | Condición y rol | Enumeración | OPERATIVO | Socio, representante, administrador u otro rol |
| SOC-010 | Circunstancia de elegibilidad declarada | Estado restringido | LEGAL/CONDICIONAL | No recopilar detalles excesivos |
| SOC-011 | Declaración requerida | Archivo/estado | PROCEDIMENTAL | Preparar para revisión y firma del declarante |
| SOC-012 | Evidencia de identidad | Archivo | PROCEDIMENTAL | Aportado/revisado; no presumir autenticidad |

### 6.3 Estructura societaria y participaciones

| ID | Campo | Tipo | Clasificación inicial | Regla |
|---|---|---|---|---|
| SOCI-001 | Forma societaria propuesta | Enumeración | LEGAL/OPERATIVO | SURL o SRL según marco vigente |
| SOCI-002 | Número de socios | Entero | PROCEDIMENTAL | Coherente con forma societaria |
| SOCI-003 | Participación de cada socio | Porcentaje/valor | OPERATIVO | Suma y distribución deben cuadrar |
| SOCI-004 | Derechos asociados a participación | Texto estructurado | LEGAL/OPERATIVO | No contradecir norma |
| SOCI-005 | Restricciones de transmisión | Texto estructurado | LEGAL/OPERATIVO | Conforme a DL 88 vigente |
| SOCI-006 | Reglas mortis causa | Texto estructurado | LEGAL/OPERATIVO | Validar cláusulas exigidas y permitidas |

### 6.4 Denominación, objeto y actividad

| ID | Campo | Tipo | Clasificación inicial | Regla |
|---|---|---|---|---|
| ACT-001 | Denominación propuesta | Texto | PROCEDIMENTAL | Sujeta a comprobación y aprobación |
| ACT-002 | Actividad descrita libremente | Texto | AUXILIAR | No equivale a objeto autorizado |
| ACT-003 | Actividad principal propuesta | Texto/código | LEGAL/PROCEDIMENTAL | Debe ser inequívoca |
| ACT-004 | Otras actividades propuestas | Lista | PROCEDIMENTAL | Validar compatibilidad y alcance |
| ACT-005 | Productos y servicios concretos | Lista/texto | OPERATIVO | Detallar operaciones reales |
| ACT-006 | Clasificación económica | Código/versión | PROCEDIMENTAL | Guardar nomenclador y versión |
| ACT-007 | Restricción sectorial detectada | Relación a norma | CONDICIONAL | Citar artículo y autoridad |
| ACT-008 | Licencia o autorización requerida | Relación/estado | CONDICIONAL | No marcar obtenida sin evidencia |
| ACT-009 | Inicio previsto de operaciones | Fecha | OPERATIVO | Diferenciar fecha prevista y efectiva |

### 6.5 Domicilio, locales y establecimientos

| ID | Campo | Tipo | Clasificación inicial | Regla |
|---|---|---|---|---|
| DOM-001 | Domicilio social propuesto | Dirección | PROCEDIMENTAL | Consistencia entre documentos |
| DOM-002 | Municipio y provincia | Texto/catálogo | PROCEDIMENTAL | No confundir con domicilio de socios |
| DOM-003 | Título o fundamento de uso del inmueble | Enumeración/archivo | CONDICIONAL | Según supuesto y norma |
| DOM-004 | Dirección de establecimiento | Dirección | CONDICIONAL | Un registro por establecimiento |
| DOM-005 | Zona patrimonial o priorizada | Estado | CONDICIONAL | Solo tras verificación |
| DOM-006 | Zona Especial de Desarrollo Mariel | Estado | CONDICIONAL | Verificar límites y autoridad |
| DOM-007 | Autorización territorial | Archivo/estado | CONDICIONAL | No sustituir autorización oficial |

### 6.6 Representación y administración

| ID | Campo | Tipo | Clasificación inicial | Regla |
|---|---|---|---|---|
| REP-001 | Persona designada para gestionar solicitud | Relación a persona | PROCEDIMENTAL | Distinguir de administrador |
| REP-002 | Alcance de designación | Texto | PROCEDIMENTAL | No ampliar facultades sin fundamento |
| REP-003 | Carta de designación | Archivo/estado | PROCEDIMENTAL | Firmas/autenticación según regla verificada |
| ADM-001 | Administrador propuesto | Relación a persona | LEGAL/OPERATIVO | Verificar elegibilidad |
| ADM-002 | Facultades de administración | Texto estructurado | LEGAL/OPERATIVO | Consistentes con norma y estatutos |
| ADM-003 | Representación de la sociedad | Texto estructurado | LEGAL/OPERATIVO | Distinguir del representante del trámite |

### 6.7 Capital y aportaciones

| ID | Campo | Tipo | Clasificación inicial | Regla |
|---|---|---|---|---|
| CAP-001 | Capital social total propuesto | Decimal/moneda | LEGAL/OPERATIVO | No inventar mínimo |
| CAP-002 | Socio aportante | Relación a persona | OPERATIVO | Debe existir en catálogo de socios |
| CAP-003 | Tipo de aportación | Enumeración | LEGAL/CONDICIONAL | Dineraria/no dineraria |
| CAP-004 | Importe y moneda | Decimal/moneda | LEGAL/PROCEDIMENTAL | Verificar moneda y canal admitidos |
| CAP-005 | Descripción del bien o derecho | Texto | CONDICIONAL | Solo para aporte no dinerario |
| CAP-006 | Titularidad del bien o derecho | Archivo/estado | CONDICIONAL | Acreditar titularidad |
| CAP-007 | Valoración propuesta | Decimal/método | CONDICIONAL | Según legislación aplicable |
| CAP-008 | Restricción o autorización especial | Relación/estado | CONDICIONAL | Verificar régimen del bien |
| CAP-009 | Evidencia de depósito | Archivo | PROCEDIMENTAL | Solo tras depósito efectivo |
| CAP-010 | Certificación bancaria | Archivo | PROCEDIMENTAL | Solo emitida por entidad competente |
| CAP-011 | Conciliación de capital | Resultado calculado | OPERATIVO | Aportaciones deben cuadrar con capital |

### 6.8 Estatutos y gobierno societario

| ID | Campo | Tipo | Clasificación inicial | Regla |
|---|---|---|---|---|
| EST-001 | Duración de la sociedad | Texto/fecha | LEGAL/OPERATIVO | Según regla vigente y decisión permitida |
| EST-002 | Inicio de operaciones | Fecha/condición | LEGAL/OPERATIVO | Coherente con DL 88 vigente |
| EST-003 | Reglas de convocatoria | Texto estructurado | LEGAL/OPERATIVO | No inventar formalidades |
| EST-004 | Reuniones telemáticas | Booleano/regla | LEGAL/OPERATIVO | Conforme a ley |
| EST-005 | Voto a distancia | Booleano/regla | LEGAL/OPERATIVO | Procedimiento permitido |
| EST-006 | Junta General y competencias | Texto estructurado | LEGAL/OPERATIVO | Coherencia normativa |
| EST-007 | Mayorías y quórum | Texto estructurado | LEGAL/OPERATIVO | No asumir porcentajes |
| EST-008 | Libros societarios | Enumeración/soporte | LEGAL | Papel/electrónico según norma |
| EST-009 | Beneficiario final | Relación/persona | LEGAL/PROCEDIMENTAL | Identificar y actualizar según norma |
| EST-010 | Disolución y liquidación | Texto estructurado | LEGAL/OPERATIVO | Ajustar a norma vigente |

### 6.9 Trabajadores y cumplimiento inicial

| ID | Campo | Tipo | Clasificación inicial | Regla |
|---|---|---|---|---|
| TRA-001 | Número previsto de trabajadores | Entero | AUXILIAR/PROCEDIMENTAL | Diferenciar previsión y cifra efectiva |
| TRA-002 | Número efectivo de trabajadores | Entero | LEGAL/PROCEDIMENTAL | Actualizar al inicio y variaciones |
| TRA-003 | Puestos y funciones | Lista | AUXILIAR | Planificación, no requisito universal |
| TRA-004 | Fecha prevista de contratación | Fecha | AUXILIAR | No confundir con alta efectiva |
| TRA-005 | Obligaciones laborales detectadas | Relación a norma | CONDICIONAL | Citar norma y hecho activador |
| TRA-006 | Obligaciones de seguridad social | Relación a norma | CONDICIONAL | Citar norma y hecho activador |

### 6.10 Documentos, evidencias y trámites

| ID | Campo | Tipo | Clasificación inicial | Regla |
|---|---|---|---|---|
| DOC-001 | Tipo de documento | Enumeración | OPERATIVO | LEGAL/CONDICIONAL/PROCEDIMENTAL/BAN/NOT/AUX/PEN |
| DOC-002 | Estado del documento | Enumeración | OPERATIVO | Borrador, revisado, firmado, presentado, observado o formalizado |
| DOC-003 | Fecha de emisión | Fecha | OPERATIVO | Distinguir de fecha de carga |
| DOC-004 | Emisor | Persona/entidad | OPERATIVO | Identificar autoridad o persona |
| DOC-005 | Evidencia de presentación | Archivo/recibo | PROCEDIMENTAL | Acredita presentación, no aprobación |
| DOC-006 | Requerimiento o subsanación | Texto/archivo | PROCEDIMENTAL | Guardar fecha y plazo |
| DOC-007 | Resultado oficial | Texto/archivo | PROCEDIMENTAL | No inferir resultado |
| DOC-008 | Versión de plantilla | Texto | OPERATIVO | Reproducibilidad |
| DOC-009 | Normas aplicadas | Relación | LEGAL | Instrumento, GOC, artículo y versión |
| DOC-010 | Confirmación del interesado | Fecha/estado | OPERATIVO | No equivale a firma legal |

## 7. Relaciones entre entidades

El modelo conceptual mínimo:
- un expediente tiene una o varias personas;
- una persona puede asumir roles distintos (socio, representante del trámite, administrador o beneficiario final);
- un expediente tiene una o varias actividades;
- una actividad puede activar autorizaciones;
- una sociedad tiene participaciones y aportaciones vinculadas a socios;
- una aportación puede tener documentos probatorios;
- un documento consume campos y se apoya en normas versionadas;
- un trámite tiene hitos, plazos, notificaciones y evidencias;
- cada cambio de campo puede afectar documentos y validaciones.

No duplicar los datos personales de una persona en cada rol: reutilizar la entidad persona con roles separados.

## 8. Validaciones cruzadas

1. Forma SURL y número de socios compatibles.
2. Participaciones coherentes y sumas conciliadas.
3. Suma de aportaciones igual al capital declarado.
4. Identidad del aportante coincidente con la persona socia.
5. Aportes no dinerarios con evidencia de titularidad y valoración aplicable.
6. Actividad principal coherente en ficha, solicitud y estatutos.
7. Otras actividades compatibles con la legislación.
8. Domicilio consistente entre proyecto, solicitud y estatutos.
9. Representante del trámite y administrador como roles distintos.
10. Datos de trabajadores identificados como previstos o efectivos.
11. Cada hito asociado a norma vigente y regla transitoria.
12. Ningún permiso marcado como obtenido sin evidencia.
13. Cambios de datos marcan documentos derivados como potencialmente desactualizados.

## 9. Matriz de consumo por documentos

| Documento | Grupos de datos |
|---|---|
| Ficha de proyecto | EXP, ACT, DOM, CAP, TRA y auxiliares |
| Carta de designación | REP e identificación estrictamente requerida |
| Declaración exigida | Datos del declarante y contenido exacto; no autocompletar afirmaciones no confirmadas |
| Proyecto de estatutos | SOC, SOCI, ACT, DOM, CAP, ADM y EST |
| Cuadro de socios/aportaciones | SOC, SOCI y CAP |
| Solicitud en plataforma | Solo campos exigidos por plataforma y norma vigente |
| Expediente bancario | CAP y datos que exija la regulación bancaria |
| Lista de comprobación | EXP, ACT, DOM, SOC, CAP, DOC y autorizaciones |
| Registro de seguimiento | EXP, DOC, hitos, fechas, requerimientos y resultados |
| Matriz sectorial | ACT, DOM y autorizaciones condicionales |

La matriz es orientativa; verificar formularios y normas vigentes antes de poblar una solicitud.

## 10. Gestión de cambios

Cuando cambia un campo:
1. conservar el valor anterior;
2. registrar quién cambió el dato, cuándo y por qué;
3. pedir confirmación cuando afecte un dato confirmado;
4. localizar documentos dependientes;
5. marcar borradores afectados como desactualizados;
6. no alterar archivos ya presentados;
7. generar una nueva versión cuando corresponda.

No imponer caducidades arbitrarias. Reconfirmar datos de contacto, domicilio, actividad, socios y representantes cuando el cambio del expediente o una presentación crítica lo requiera.

## 11. Protección de datos

Antes de usar expedientes reales, definir y aprobar:
- base jurídica y finalidad de cada tratamiento;
- aviso de privacidad;
- acceso por roles y mínimo privilegio;
- cifrado en tránsito y reposo;
- registro de accesos y exportaciones;
- plazos de conservación y eliminación;
- rectificación;
- copias de seguridad y respuesta a incidentes;
- separación de datos ficticios de prueba y datos reales.

Los plazos de conservación no se inventan: deben verificarse con legislación cubana aplicable y obligaciones de archivo.

## 12. Pruebas de aceptación

| ID | Escenario | Resultado esperado |
|---|---|---|
| DM-01 | Usuario responde dato nuevo | Se crea con origen, fecha y estado |
| DM-02 | Dato aportado mediante archivo | Se marca V1, no verificado institucionalmente |
| DM-03 | Documento revisado | Se eleva solo al nivel realmente comprobado |
| DM-04 | Socio también representante | Se reutiliza persona y se crea rol separado |
| DM-05 | Cambia domicilio | Se marcan documentos derivados para revisión |
| DM-06 | Capital y aportaciones no cuadran | Bloqueo de validación |
| DM-07 | Participaciones no suman | Alerta y aclaración |
| DM-08 | Campo condicional no aplica | No se solicita documento asociado |
| DM-09 | Fuente legal pendiente | No se etiqueta como requisito confirmado |
| DM-10 | Se modifica norma | Se identifican campos y plantillas afectados |
| DM-11 | Usuario corrige dato | Historial conserva valor anterior y causa |
| DM-12 | Documento presentado | No se altera el archivo presentado |
| DM-13 | Fecha aproximada | No se usa como fecha oficial |
| DM-14 | Se solicita credencial bancaria | El sistema rechaza recopilarla |
| DM-15 | Dato personal sin finalidad | No se solicita |
| DM-16 | Campo alimenta varios documentos | Reutilización coherente y trazable |
| DM-17 | Dato no confirmado | Solicita reconfirmación antes de uso crítico |
| DM-18 | Persona con varios roles | Los roles permanecen diferenciados |
| DM-19 | Actividad activa permiso condicional | Crea tarea y requisito con fuente |
| DM-20 | Expediente cruza reforma | Conserva hitos y activa análisis temporal |

## 13. Dependencias antes de implementación

1. Cotejar normas con la Gaceta Oficial y fuentes institucionales.
2. Verificar campos exactos exigidos por la plataforma vigente.
3. Revisar el catálogo con especialista jurídico cubano.
4. Aprobar política de protección y conservación de datos.
5. Definir catálogos oficiales de territorio, actividades, monedas y estados con versión y fuente.
6. Convertir el catálogo a esquema técnico solo después de aprobar requisitos funcionales.
7. Ejecutar DM-01 a DM-20 con expedientes ficticios.
8. Integrar el catálogo con entrevista, generador, búsqueda jurídica y auditoría.

## 14. Fuentes normativas de partida

- Decreto-Ley 88/2024, GOC-2024-440-O78, modificado por Decreto-Ley 133/2026, GOC-2026-475-O71.
- Resolución INAENE 2/2026, GOC-2026-478-O71.
- Resolución BCC 98/2026, GOC-2026-476-O71.
- Normativa laboral, tributaria, notarial, registral, sectorial y de protección de datos aplicable.

La clasificación jurídica de cada campo permanece provisional hasta cotejar texto íntegro, vigencia, alcance y procedimiento en fuentes oficiales. Fuente primaria de referencia: https://www.gacetaoficial.gob.cu/.
