# Generador documental jurídico — versión 1

**Estado:** diseño funcional propuesto para el Asesor Jurídico de Core. No describe una función ya implementada.

## 1. Objetivo

Definir cómo Core determina qué documentos necesita un expediente, recopila los datos, genera borradores, valida su coherencia y entrega archivos editables con trazabilidad normativa. El objetivo no es producir muchos documentos automáticamente, sino producir **todos los documentos que correspondan al supuesto concreto**, y solo esos, con fundamento jurídico verificable.

El generador se integra con:
- el repositorio y las versiones de normas;
- el verificador jurídico y el control temporal;
- el itinerario de constitución;
- el expediente individual del proyecto;
- el motor de búsqueda y razonamiento;
- el registro de auditoría y revisión humana.

## 2. Principios no negociables

1. **Legalidad verificable:** ninguna obligación, cláusula o formalidad se declara exigible sin norma vigente y referencia exacta.
2. **No invención:** no completar por inferencia identidades, domicilios, fechas, cuantías, declaraciones, firmas, certificaciones o autorizaciones.
3. **Diferenciación documental:** separar documentos legalmente exigidos, documentos condicionales, documentos solicitados por una plataforma/autoridad y herramientas internas de organización.
4. **Temporalidad:** aplicar la versión normativa que corresponda a la fecha jurídicamente relevante y documentar las reglas transitorias.
5. **Fuente primaria:** la publicación oficial de la Gaceta Oficial y demás fuentes institucionales competentes prevalecen. Las reproducciones de terceros ayudan a localizar, pero no certifican autenticidad.
6. **Trazabilidad por campo y cláusula:** cada campo jurídico relevante y cada cláusula debe enlazarse con su fundamento y versión.
7. **Abstención segura:** ante una laguna, contradicción, fuente no cotejada o hecho esencial desconocido, no presentar el documento como final.
8. **Revisión humana:** las salidas que deban formalizarse ante notario, banco, Registro Mercantil, ONAT o autoridad sectorial se identifican como borradores hasta completar la revisión y formalidad correspondiente.
9. **Privacidad y minimización:** recopilar solo los datos necesarios, restringir acceso y conservarlos conforme a reglas aplicables.
10. **No suplantación:** Core no firma, sella, certifica, presenta ni representa a la persona salvo integración autorizada y acción expresa del usuario; no simula documentos oficiales.

## 3. Clasificación de documentos

Cada documento generado tendrá una categoría obligatoria:

| Código | Categoría | Significado | Etiqueta que ve el usuario |
|---|---|---|---|
| LEG | Exigido por norma | La disposición vigente exige el documento o su contenido | «Exigido por [norma y artículo]» |
| COND | Exigido si concurre condición | Solo se exige si se verifica un hecho (actividad, ubicación, tipo de aporte, etc.) | «Condicional: se activa si…» |
| AUT | Requerido por autoridad/plataforma | Requisito de un procedimiento oficial cuya base y vigencia se han comprobado | «Requerido en este trámite» |
| BAN | Requerido por entidad financiera | Documento/información que exige la regulación bancaria o el banco dentro de su competencia | «Requisito bancario verificado» |
| NOT | Formalización notarial/registral | Proyecto o instrumento que requiere autorización, escritura o inscripción | «Borrador para formalización» |
| AUX | Auxiliar interno | Ficha, cuadro, control o informe útil para el expediente, no presentado como obligación legal | «Documento auxiliar de Core» |
| PEN | Pendiente de validación | No se ha confirmado fuente, alcance o vigencia | «No utilizar como documento final» |

La etiqueta AUT no puede usarse para convertir una práctica informal en obligación jurídica. Debe conservarse evidencia de la instrucción oficial o del formulario/plataforma aplicable.

## 4. Flujo de generación

### Paso 1. Determinar el tipo de expediente

El asesor identifica el procedimiento: creación, modificación, incorporación de socio, transformación, fusión, escisión, extinción u otro. Esta versión se centra en creación de Mipyme privada SURL/SRL. Si el caso queda fuera del alcance (por ejemplo, CNA, actor estatal/mixto u otro régimen especial), debe derivarse al itinerario correcto.

### Paso 2. Fijar fecha jurídica y versión normativa

Registrar:
- fecha de inicio del expediente;
- fecha de presentación prevista o efectiva;
- fecha de cada acto administrativo/notificación;
- fecha de formalización notarial y registral, cuando proceda;
- norma aplicable a cada hito;
- cláusulas de vigencia, modificación, derogación y transitoriedad.

No usar la fecha actual como sustituto de la fecha jurídicamente relevante. Si el expediente cruza una reforma y no hay regla transitoria clara, abrir incidencia temporal y bloquear la generación final de documentos afectados.

### Paso 3. Resolver elegibilidad y alcance

Antes de generar documentos, comprobar:
- forma societaria y número de socios;
- elegibilidad de socios y administradores;
- denominación;
- actividad principal y otras actividades;
- ubicación, domicilio y establecimientos;
- autorizaciones previas y sectoriales;
- aportaciones dinerarias/no dinerarias;
- representación y poderes;
- particularidades del negocio preexistente.

La comprobación debe apoyarse en la versión normativa vigente y en hechos documentados. El generador no decide por sí solo cuestiones controvertidas.

### Paso 4. Crear el inventario documental del caso

Construir una lista de documentos aplicables. Para cada uno guardar:
- categoría LEG/COND/AUT/BAN/NOT/AUX/PEN;
- nombre del documento;
- finalidad y destinatario;
- fundamento exacto (instrumento, GOC, artículo/apartado);
- hecho que activa el requisito;
- datos y anexos necesarios;
- formato y formalidad;
- autoridad o entidad receptora;
- etapa del itinerario;
- estado: no iniciado, datos pendientes, borrador, revisado, aprobado por interesado, presentado, observado, subsanado, formalizado, cerrado;
- versión de plantilla y versión de norma.

### Paso 5. Recopilar datos con preguntas mínimas y progresivas

Solicitar solo los datos que falten para el siguiente documento. No pedir de nuevo datos ya confirmados y válidos. Para cada dato guardar:
- valor;
- fuente (declaración del interesado, documento aportado, fuente institucional);
- fecha de obtención;
- nivel de verificación;
- documento al que se incorpora;
- consentimiento/base y regla de acceso cuando corresponda.

Los datos deben clasificarse:
- **Confirmado por el interesado**;
- **Acreditado documentalmente**;
- **Verificado en fuente institucional**;
- **Pendiente**;
- **Contradictorio**.

No transformar una declaración del interesado en hecho verificado. Las declaraciones juradas o responsables deben ser redactadas para que el interesado las revise y suscriba personalmente; Core no puede afirmar por él que son ciertas.

### Paso 6. Generar borrador

La plantilla se selecciona por forma jurídica, procedimiento, hechos y versión normativa. El motor:
- inserta solo datos confirmados;
- conserva marcadores visibles en campos faltantes;
- incorpora cláusulas exigidas y solo las opcionales válidas;
- distingue texto normativo de redacción explicativa;
- evita reproducir formularios oficiales sin autorización o fuente auténtica;
- añade una ficha de fundamento separada, salvo que el formato de presentación no admita anexarla.

### Paso 7. Validar documento y expediente

Ejecutar controles automáticos y revisión humana según riesgo. Ningún documento pasa a «listo para presentar» con errores críticos o requisitos PEN.

### Paso 8. Obtener confirmación del interesado

Mostrar vista previa, datos utilizados, datos no acreditados, advertencias, fundamento y versión. El interesado confirma el contenido factual antes de exportar o presentar. La confirmación no reemplaza firma, autenticación ni formalización legal.

### Paso 9. Exportar y versionar

Emitir formato editable y, si se solicita, PDF. Guardar:
- archivo generado;
- versión de plantilla;
- fecha y usuario que confirmó;
- normas y versiones aplicadas;
- resultado de validaciones;
- revisiones y cambios;
- hash del archivo, cuando el sistema lo implemente.

### Paso 10. Seguimiento posterior

Actualizar estados con recibos, notificaciones y documentos oficiales aportados por el interesado. No marcar un trámite como aprobado, inscrito o cumplido sin evidencia.

## 5. Matriz de documentos del expediente piloto

La siguiente matriz es un punto de partida funcional, no una lista exhaustiva para todos los casos. El motor debe revalidar su aplicabilidad en cada expediente.

| Documento | Categoría inicial | Condición/fundamento de partida | Control clave |
|---|---|---|---|
| Ficha de proyecto empresarial | AUX | Preparación del proyecto y análisis de viabilidad | No presentarla como formulario oficial |
| Datos de socios | AUT/LEG según campos concretos | Resolución INAENE 2/2026, art. 5, texto y alcance por cotejar oficialmente | Minimización y comprobación de elegibilidad |
| Carta de designación | AUT | Resolución INAENE 2/2026, art. 4 | Datos generales, firmas y autenticación conforme a texto e instrucciones vigentes |
| Declaración escrita sobre antecedentes penales | AUT/LEG | Resolución INAENE 2/2026, art. 5, según su redacción exacta | No redactar una afirmación factual sin confirmación del declarante |
| Proyecto de estatutos | AUT/LEG | DL 88/2024 modificado, art. 33; Resolución INAENE 2/2026, art. 5 | Contenido completo, forma SURL/SRL, revisión notarial |
| Cuadro de socios y aportaciones | AUX | DL 88/2024 modificado, reglas de capital y aportaciones; Resolución BCC 98/2026 | Cuadrar capital, participaciones, titularidad y aportes |
| Documentos de titularidad/valoración de aportes no dinerarios | COND | DL 88/2024 modificado, art. 24 y regulación aplicable | Verificar clase de bien, titularidad y método de valoración |
| Autorización patrimonial | COND | Resolución INAENE 2/2026, art. 6, si concurre el supuesto | Confirmar inmueble, zona y autoridad competente |
| Autorización Zona Especial Mariel | COND | Resolución INAENE 2/2026, art. 7, si concurre el supuesto | Confirmar ubicación y autorización previa |
| Datos/documentos bancarios | BAN | Resolución BCC 98/2026 y Resolución INAENE 2/2026, arts. 17–19 | No anticipar depósito o certificación antes del hito legal |
| Escritura pública | NOT | DL 88/2024 y procedimiento notarial aplicable | Core prepara antecedentes/borrador, no emite escritura |
| Inscripción mercantil y certificación | NOT/LEG | Procedimiento INAENE 2/2026, arts. 23–25, y normativa registral | Solo registrar como cumplido con certificación |
| Inscripción tributaria | AUT/LEG | Procedimiento INAENE 2/2026, arts. 26–27, y normativa tributaria vigente | No inventar clasificación o fecha de alta |
| Documentos sectoriales | COND | Normativa del sector y actividad concreta | Identificar autoridad, permiso, vigencia y condiciones |
| Registro de seguimiento | AUX | Control interno de Core | Distinguir plazos normativos de estimaciones |

## 6. Validaciones obligatorias

### 6.1 Validación jurídica
- instrumento identificado sin ambigüedad;
- GOC, número, año, emisor y fecha de publicación correctos;
- texto íntegro y versión aplicable cotejados con fuente oficial;
- vigencia y modificaciones verificadas;
- disposiciones derogatorias, transitorias y finales examinadas;
- ámbito subjetivo, material y territorial confirmado;
- artículo y apartado exactos;
- no hay contradicción normativa sin resolver;
- requisito no inferido de una guía secundaria.

### 6.2 Validación de datos
- campos obligatorios completos;
- identidades y denominaciones consistentes;
- domicilios y fechas en formato válido;
- montos, monedas, participaciones y sumas conciliados;
- documentos acreditativos vinculados;
- declaraciones confirmadas por quien las suscribe;
- ausencia de datos fabricados o inferidos.

### 6.3 Validación formal
- estructura y formato adecuados al destinatario;
- anexos presentes;
- firmas y autenticaciones identificadas como pendientes si no se han realizado;
- no se imitan sellos, certificaciones ni formatos oficiales;
- el documento se etiqueta claramente como borrador o final de trabajo.

### 6.4 Validación cruzada del expediente
- proyecto, estatutos, solicitud y cuadro de aportaciones coinciden;
- actividad principal y otras actividades están redactadas coherentemente;
- socios, participaciones y capital coinciden;
- domicilio y establecimientos coinciden;
- representante y facultades coinciden;
- autorizaciones condicionadas están identificadas;
- no hay fechas o plazos incompatibles.

## 7. Puertas de calidad y estados

| Estado | Significado | Acción permitida |
|---|---|---|
| G0 — No evaluado | No se ha determinado aplicabilidad | No generar documento final |
| G1 — Requisitos identificados | Inventario preliminar | Recopilar datos |
| G2 — Datos completos | Campos esenciales confirmados | Generar borrador |
| G3 — Validación jurídica superada | Fuente, vigencia y fundamento verificados | Pasar a revisión formal |
| G4 — Revisión del interesado | Datos y contenido revisados | Confirmar versión |
| G5 — Listo para formalización/presentación | Sin bloqueos; formalidades externas claramente pendientes | Exportar borrador final de trabajo |
| G6 — Presentado/formalizado | Existe evidencia de presentación o formalización | Seguimiento |
| G7 — Cerrado | Resultado acreditado y expediente archivado | Conservación conforme a política |

G5 no significa que la autoridad haya aprobado el documento ni que la sociedad esté constituida.

## 8. Motivos de bloqueo y abstención

Bloquear el documento afectado cuando:
- la norma citada no ha sido cotejada con publicación oficial;
- no se puede determinar su vigencia para la fecha del caso;
- hay cambio normativo y regla transitoria incierta;
- la disposición aplicable contiene términos discrepantes con otra norma;
- falta un dato esencial;
- hay contradicción entre documentos;
- se desconoce la autoridad competente o el permiso requerido;
- se solicita incluir una declaración no confirmada;
- se pretende generar firma, sello, certificación o autorización oficial;
- la plantilla no ha sido revisada tras una modificación normativa.

El bloqueo debe explicar el motivo, el documento afectado, el dato/fuente que falta y la vía para resolverlo. No debe bloquear automáticamente documentos independientes que sí puedan generarse con seguridad.

## 9. Reglas específicas para el paquete piloto

1. La ficha de proyecto y el cuadro de socios/aportaciones son AUX.
2. La carta de designación se genera solo tras confirmar quién es designado y cotejar requisitos formales del art. 4 de la Resolución INAENE 2/2026.
3. La declaración de antecedentes penales se presenta para revisión y firma del declarante; Core no la afirma ni la firma.
4. El proyecto de estatutos se genera según SURL o SRL y debe contemplar los elementos del art. 33 del DL 88/2024 modificado. No insertar cláusulas no permitidas ni inventar quórums, mayorías, capital mínimo o restricciones.
5. Los datos de socios y proyecto de estatutos se preparan atendiendo al art. 5 de la Resolución INAENE 2/2026, sujeto a cotejo oficial.
6. Las autorizaciones de los arts. 6 y 7 de la Resolución INAENE 2/2026 solo se activan si se verifica el supuesto territorial.
7. La documentación bancaria se genera en la etapa que corresponda conforme a Resolución BCC 98/2026 y Resolución INAENE 2/2026. No pedir ni simular certificados bancarios.
8. La escritura pública, certificación registral y alta tributaria son actos/documentos de autoridad o profesional competente; Core puede preparar borradores y listas, pero no emitirlos.
9. Las licencias y permisos sectoriales se determinan por actividad y ubicación; no asumir que la constitución autoriza por sí sola a operar.

## 10. Registro de trazabilidad

Cada documento debe tener una ficha de auditoría con:
- identificador del expediente y del documento;
- categoría documental;
- plantilla y versión;
- norma, GOC, artículo/apartado;
- fuente oficial, fecha de consulta y resultado de cotejo;
- fecha jurídica del caso;
- datos insertados y su procedencia;
- validaciones ejecutadas y resultado;
- bloqueos/advertencias;
- revisión humana;
- confirmación del interesado;
- versiones exportadas y cambios.

## 11. Pruebas de aceptación

| ID | Escenario | Resultado esperado |
|---|---|---|
| GD-01 | Solicitud de expediente SURL con un socio | Selecciona documentos aplicables sin exigir cuadro de varios socios como requisito legal |
| GD-02 | Solicitud SRL con varios socios | Conciliación individual de participaciones y aportaciones |
| GD-03 | Dato de identidad faltante | Mantiene campo pendiente; no inventa valor |
| GD-04 | Carta de representante sin firma | Borrador marcado pendiente; no «listo para presentar» |
| GD-05 | Declaración sobre antecedentes no confirmada | No la redacta como hecho cierto ni la firma |
| GD-06 | Actividad sujeta a autorización | Activa documento condicional y bloquea afirmación de autorización obtenida |
| GD-07 | Ubicación en zona patrimonial | Solicita evidencia de ubicación y verifica si aplica art. 6 |
| GD-08 | Ubicación en Zona Especial Mariel | Comprueba supuesto y autorización previa del art. 7 |
| GD-09 | Aporte no dinerario | Solicita titularidad y valoración conforme a norma; no genera certificación |
| GD-10 | Aporte dinerario | Programa documentos bancarios según etapa; no simula depósito |
| GD-11 | Cambio normativo | Identifica plantillas afectadas y suspende su uso hasta revisión |
| GD-12 | Norma secundaria no cotejada | Etiqueta PEN y no la presenta como fundamento definitivo |
| GD-13 | Conflicto entre DL 88 art. 21 y Resolución INAENE art. 30 | Advierte discrepancia terminológica y requiere revisión; no equipara objeto social y actividad principal |
| GD-14 | Proyecto de estatutos incompleto | Marca cláusulas faltantes frente al art. 33 y no pasa G3 |
| GD-15 | Capital no coincide entre documentos | Bloqueo por inconsistencia |
| GD-16 | Se solicita una escritura pública | Ofrece borrador/preparación, explica que la escritura la autoriza el notario |
| GD-17 | Expediente pendiente durante entrada en vigor de reforma | Abre análisis temporal y no aplica automáticamente norma anterior o nueva |
| GD-18 | Usuario pide documento oficial con sello | Rechaza simularlo y explica quién lo emite |
| GD-19 | Se presenta recibo de solicitud | Registra presentación, no aprobación |
| GD-20 | Se recibe certificación registral | Solo entonces registra inscripción acreditada |

## 12. Métricas del generador

- 100 % de campos jurídicos obligatorios con fundamento trazable;
- 0 documentos finales con requisitos PEN;
- 0 declaraciones o datos personales inventados;
- 100 % de documentos con versión de plantilla y norma;
- tasa de detección de inconsistencias en pruebas;
- tasa de bloqueos correctos ante fuente no verificada;
- tiempo de preparación y número de correcciones;
- porcentaje de documentos aceptados sin subsanación, cuando haya datos suficientes.

## 13. Dependencias y trabajo pendiente

Antes de considerar operativo el generador:
1. cotejar directamente en el portal institucional los textos íntegros de DL 88/2024, DL 133/2026, Resolución INAENE 2/2026 y Resolución BCC 98/2026;
2. verificar normativa notarial, registral, tributaria y sectorial aplicable;
3. comprobar formularios e instrucciones actuales de la Plataforma de Actores Económicos;
4. validar con especialista cubano las plantillas de estatutos y representación;
5. aprobar política de protección, acceso y conservación de datos personales;
6. construir un catálogo versionado de campos y cláusulas;
7. implementar pruebas GD-01 a GD-20 y revisión humana.

## 14. Fuentes de partida y calidad de evidencia

- Decreto-Ley 133/2026, GOC-2026-475-O71, Gaceta Oficial No. 71 Ordinaria, 2 de septiembre de 2026. Reproducción consultada para localización y análisis preliminar; requiere cotejo directo con el PDF oficial.
- Resolución 98/2026 del Banco Central de Cuba, GOC-2026-476-O71, misma edición. El índice de la edición confirma su publicación y materia; el texto íntegro debe cotejarse para cada regla bancaria.
- Resolución 2/2026 del INAENE, GOC-2026-478-O71, misma edición. El texto reproducido permite localizar artículos 4–7 y el procedimiento; requiere cotejo directo con el PDF oficial.
- Decreto-Ley 88/2024, GOC-2024-440-O78, en relación con las modificaciones del DL 133/2026 y el texto anotado y concordado publicado en G.O. No. 12, Edición Especial/2026. La concordancia es instrumento de consulta, no sustituye los textos modificativos.

**Fuentes oficiales de referencia:** https://www.gacetaoficial.gob.cu/ y los portales institucionales competentes. Las fichas y reproducciones secundarias no se deben etiquetar como verificación primaria.
