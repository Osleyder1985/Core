# Sistema de plazos, tareas y alertas jurídicas — versión 1

**Estado:** diseño funcional propuesto. No es un calendario jurídico operativo ni calcula plazos reales hasta que cada regla, fuente, vigencia, hecho inicial y calendario aplicable estén verificados.

## 1. Objetivo

Diseñar el componente de Core que convierte normas, procedimientos y eventos del expediente en tareas trazables y alertas fiables. Debe determinar qué actuación corresponde, quién debe realizarla, qué hecho activa el deber o plazo, qué norma lo sustenta, cómo se computa, cuál es el vencimiento y qué evidencia acredita el cumplimiento.

Se integra con el itinerario de constitución, entrevista inteligente, diccionario maestro de datos, matriz de cumplimiento por actividad, generador documental y motor de verificación jurídica.

## 2. Principios de seguridad jurídica

1. No crear un plazo sin fuente o instrucción identificada.
2. No calcular vencimiento si falta el hecho inicial, la unidad de cómputo o la regla aplicable.
3. Distinguir días naturales, hábiles, meses, años, horas y otras unidades.
4. No presumir que todos los organismos usan el mismo calendario laboral.
5. No confundir el plazo de la Administración con el plazo del interesado.
6. No sumar automáticamente plazos sucesivos: cada uno tiene su propio hecho inicial.
7. Distinguir emisión, notificación, recepción, presentación y conocimiento efectivo.
8. No considerar cumplida una tarea por una marca manual cuando se requiere evidencia.
9. Conservar el cálculo histórico y explicar toda recalculación.
10. Si hay duda sobre el cómputo, mostrar incertidumbre y escalar; no presentar una fecha única como segura.

## 3. Tipos de plazo

| Tipo | Descripción |
|---|---|
| LEGAL_SUSTANTIVO | Plazo establecido directamente por norma |
| LEGAL_PROCEDIMENTAL | Plazo dentro de un procedimiento |
| ADMINISTRATIVO | Plazo de actuación de organismo o entidad |
| SUBSANACION | Tiempo concedido para corregir una solicitud |
| VIGENCIA | Periodo de validez de autorización, licencia o documento |
| RENOVACION | Antelación o ventana para solicitar renovación |
| CONTRACTUAL | Plazo derivado de acuerdo válido |
| OPERATIVO | Fecha interna de planificación, no obligación legal |
| ALERTA_EVENTO | Aviso ligado a un evento sin vencimiento calculable |

## 4. Modelo de regla de plazo

Cada regla debe registrar:
- identificador único y título;
- tipo de plazo;
- norma, emisor, número/año, GOC y artículo/apartado;
- estado de cotejo, vigencia y versión;
- sujetos, trámite, territorio y supuesto de aplicación;
- hecho exacto que inicia el cómputo y evidencia que lo demuestra;
- cantidad y unidad (horas, días, días hábiles, meses, años);
- regla de inclusión/exclusión del día inicial y vencimiento;
- calendario aplicable y fuente;
- causas de suspensión, interrupción o prórroga, si existen;
- sujeto obligado, destinatario y evento que acredita cumplimiento;
- evidencia requerida;
- inicio y fin de vigencia;
- nivel de certeza, fecha de revisión y cuestiones abiertas.

## 5. Eventos que pueden iniciar un plazo

Core debe distinguir:
- publicación de una norma;
- entrada en vigor;
- presentación formal de solicitud;
- recepción de expediente por órgano;
- notificación al interesado;
- recepción de requerimiento;
- emisión de resolución;
- inscripción registral;
- certificación bancaria;
- inicio efectivo de actividad;
- contratación o alta de trabajador;
- vencimiento de licencia o autorización;
- cambio de actividad, domicilio o estructura;
- cualquier otro hecho definido por la norma.

No sustituir el hecho inicial escrito en la norma por una fecha más fácil de obtener. Si el texto dice «desde la recepción», la fecha de presentación no sirve automáticamente.

## 6. Motor de cómputo

### 6.1 Secuencia

1. Identificar la regla vigente para la fecha y el supuesto.
2. Comprobar sujeto y ámbito de aplicación.
3. Identificar el evento inicial.
4. Verificar evidencia y fecha/hora del evento.
5. Determinar unidad de tiempo y regla de cómputo.
6. Identificar calendario y días inhábiles aplicables.
7. Aplicar suspensión, interrupción, prórroga o regla de vencimiento, si existen.
8. Calcular fecha u hora resultante.
9. Ejecutar un control independiente del cálculo.
10. Guardar entradas, regla, resultado, versión y nivel de certeza.
11. Crear alertas y tareas relacionadas.
12. Recalcular solo si cambia un dato jurídicamente relevante o se corrige la regla.

### 6.2 Reglas que no deben presumirse

- Si el día del evento se incluye o excluye.
- Si «días» significa naturales o hábiles en ese contexto.
- Qué días son inhábiles para la autoridad y procedimiento concretos.
- Qué ocurre si el vencimiento cae en día no laborable.
- Si el plazo se cuenta por fecha, hora o momento de notificación.
- Si una presentación electrónica fuera de horario se considera recibida ese día o el siguiente.
- Si existe suspensión por requerimiento, fuerza mayor o contingencia.
- Si la norma especial desplaza una regla general.

Si una regla determinante no está comprobada, el estado será CALCULO_PENDIENTE_VERIFICACION.

### 6.3 Estados del cálculo

- CALCULADO_VERIFICADO: entradas y regla completas y revisadas.
- CALCULADO_CON_RESERVA: existe una cuestión menor pendiente; mostrar advertencia.
- RANGO_ESTIMADO: hay más de una interpretación plausible; mostrar escenarios.
- CALCULO_PENDIENTE_VERIFICACION: falta una regla determinante.
- NO_CALCULABLE: no existe evento inicial o duración suficiente.
- NO_APLICA: el supuesto no activa el plazo.

## 7. Modelo de tarea

Cada tarea registra:
- identificador y expediente;
- título y descripción accionable;
- tipo: legal, procedimental, documental, verificación, cita, pago u operativo;
- responsable de seguimiento y sujeto jurídicamente obligado, si son distintos;
- autoridad o destinatario;
- estado: pendiente, en curso, bloqueada, cumplida, vencida, cancelada o en revisión;
- prioridad y motivo;
- fecha de creación y fecha objetivo interna;
- fecha límite jurídica, solo si está verificada;
- regla de plazo vinculada;
- dependencias y tareas predecesoras;
- documentos y evidencias requeridas;
- resultado, fecha de cumplimiento e historial de cambios.

Una tarea interna asignada por Core no transfiere al sistema la responsabilidad jurídica del interesado ni de la autoridad.

## 8. Alertas

### 8.1 Tipos

- NUEVA_TAREA
- PLAZO_PROXIMO
- PLAZO_HOY
- PLAZO_VENCIDO
- DOCUMENTO_POR_VENCER
- BLOQUEO
- CAMBIO_NORMATIVO
- DATO_POR_CONFIRMAR
- REQUIERE_REVISION

### 8.2 Política de avisos

La anticipación (por ejemplo, siete días o un día antes) es una preferencia operativa configurable, no una regla legal. Debe distinguirse de la fecha límite jurídica.

Cada alerta indica qué sucede, por qué se genera, fecha relevante, fuente y regla vinculada, acción recomendada, incertidumbre y quién debe intervenir.

No emitir alertas repetitivas sin valor. Permitir marcar una alerta como atendida sin borrar el historial.

## 9. Dependencias y secuencias

Las tareas forman una red de dependencias, no una suma automática de plazos.

Ejemplo conceptual:
- solicitud presentada;
- órgano recibe y verifica expediente;
- autoridad emite decisión dentro de su plazo;
- notificación al interesado;
- banco realiza actuación desde el evento que la norma bancaria defina;
- aportación de capital dentro del plazo contado desde su propio evento inicial;
- certificación bancaria;
- remisión a notaría;
- escritura pública;
- inscripción registral;
- inscripción tributaria;
- activación de cuenta corriente.

Cada hito conserva fecha de origen y fuente. No calcular una fecha final sumando máximos si hay pausas, dependencias, plazos no hábiles o hechos iniciales distintos.

## 10. Cambios normativos y expedientes en curso

Cuando cambia una norma:
1. identificar fecha de publicación y entrada en vigor;
2. registrar disposiciones transitorias y derogatorias;
3. identificar reglas de plazo afectadas;
4. localizar expedientes y tareas vinculados;
5. determinar si el cambio se aplica al supuesto concreto;
6. conservar el cálculo anterior;
7. producir una nueva evaluación temporal;
8. alertar al responsable si el resultado puede cambiar;
9. no recalcular silenciosamente plazos vencidos o cumplidos.

Para expedientes que atraviesan una reforma, analizar fecha de inicio, estado, actos emitidos, notificaciones y reglas transitorias. No asumir aplicación automática de la norma anterior o nueva.

## 11. Aplicación ilustrativa al procedimiento de creación

Las referencias siguientes son datos de diseño preliminares basados en el análisis documental existente en el repositorio. Antes de activar cálculos reales deben cotejarse los textos oficiales completos, las reglas de cómputo y la vigencia.

| Actuación | Referencia preliminar | Hecho inicial que debe verificarse | Control de Core |
|---|---|---|---|
| Decisión sobre solicitud | Resolución INAENE 2/2026, art. 11: hasta 20 días hábiles | Recepción de solicitud/expediente según texto aplicable | No iniciar desde apertura en Core |
| Información al CAM | Resolución INAENE 2/2026, art. 10: 72 horas | Resultado emitido por DDM | Confirmar naturaleza y cómputo de horas |
| Modificación de determinados datos | Resolución INAENE 2/2026, art. 13: hasta 10 días hábiles | Recepción de solicitud por DDM | Identificar trámite y recibo |
| Aporte de capital | Resolución INAENE 2/2026, art. 17: hasta 5 días hábiles | Evento expresamente indicado en artículo y notificación | No contar desde aprobación si el texto fija otro hito |
| Asignación de notaría | Resolución INAENE 2/2026, art. 21: 1 día hábil | Recepción del expediente por Justicia | Requiere fecha de recepción |
| Otorgamiento de escritura | Resolución INAENE 2/2026, art. 22: hasta 20 días | Recepción del expediente por notaría | Determinar si son días hábiles o naturales según texto |
| Certificación registral | Resolución INAENE 2/2026, art. 25: hasta 15 días hábiles | Presentación/recepción por Registro Mercantil según texto | Guardar asiento o recibo |
| Inscripción tributaria | Resolución INAENE 2/2026, art. 27: hasta 10 días hábiles | Visualización del expediente por ONAT | No usar inscripción mercantil como sustituto automático |

Los plazos y hechos iniciales se extraen de la versión oficial vigente, no de esta tabla sin cotejo. Las actuaciones de bancos, notaría, registro y ONAT pueden estar sujetas a normas complementarias.

## 12. Registro de auditoría

Por cada cálculo, cambio o alerta, conservar:
- regla jurídica y versión;
- fuente y estado de cotejo;
- evento inicial y evidencia;
- zona horaria cuando haya fecha/hora;
- calendario utilizado;
- parámetros de cómputo;
- resultado y nivel de certeza;
- usuario o proceso que realizó el cambio;
- fecha/hora de operación;
- cálculo anterior y motivo de recalculación;
- notificaciones enviadas y estado de entrega, si el canal lo permite.

## 13. Privacidad y control de notificaciones

- Configurar canales de aviso con consentimiento y finalidad claros.
- No incluir números de identidad, datos bancarios ni información sensible en notificaciones externas.
- Permitir ajustar avisos operativos sin alterar plazos legales.
- Restringir acceso al expediente por roles.
- Registrar accesos, exportaciones y cambios.
- No prometer entrega de alertas si el canal no confirma recepción.
- Mostrar que las alertas de Core son apoyo de seguimiento y no sustituyen notificaciones oficiales.

## 14. Pruebas de aceptación

| ID | Escenario | Resultado esperado |
|---|---|---|
| PTA-01 | Regla sin fuente | No crea plazo legal |
| PTA-02 | Fuente secundaria solamente | Cálculo no verificado |
| PTA-03 | Falta hecho inicial | No calcula vencimiento |
| PTA-04 | Norma dice días hábiles | Usa calendario aplicable verificado |
| PTA-05 | Norma solo dice días | No presume naturales o hábiles |
| PTA-06 | Plazo en horas | Verifica regla horaria y evento |
| PTA-07 | Recepción distinta de presentación | Usa evento definido por norma |
| PTA-08 | Vencimiento en inhábil | Aplica regla comprobada o se abstiene |
| PTA-09 | Plazos de autoridades distintas | No los suma mecánicamente |
| PTA-10 | Tarea marcada cumplida sin evidencia | Mantiene pendiente de acreditación si corresponde |
| PTA-11 | Se aporta acuse | Vincula evidencia y evento |
| PTA-12 | Cambio normativo | Identifica tareas afectadas y conserva cálculo anterior |
| PTA-13 | Expediente anterior a reforma | Activa análisis temporal |
| PTA-14 | Fecha aproximada | No produce vencimiento definitivo |
| PTA-15 | Calendario no confirmado | CALCULO_PENDIENTE_VERIFICACION |
| PTA-16 | Prórroga posible pero no concedida | No extiende automáticamente |
| PTA-17 | Suspensión invocada | Requiere base y evidencia |
| PTA-18 | Documento por vencer | Alerta operativa separada del plazo legal |
| PTA-19 | Notificación no entregada | No afirma recepción |
| PTA-20 | Tarea cancelada | Conserva historial y causa |
| PTA-21 | Dos reglas podrían aplicar | Muestra conflicto y escala |
| PTA-22 | Hito completado tarde | Registra fecha real, no borra vencimiento |
| PTA-23 | Cambio de fecha inicial | Recalcula con trazabilidad |
| PTA-24 | Avisos configurables | Cambia anticipación, no plazo jurídico |

## 15. Dependencias antes de implementación

1. Cotejar cada plazo con Gaceta Oficial y normas complementarias.
2. Definir reglas generales de cómputo y excepciones por procedimiento.
3. Identificar calendarios oficiales y días inhábiles por autoridad, cuando sean relevantes.
4. Confirmar eventos iniciales mediante recibos, notificaciones o constancias.
5. Validar reglas con especialista jurídico cubano.
6. Aprobar modelo de eventos, tareas, dependencias y auditoría.
7. Ejecutar PTA-01 a PTA-24 con expedientes ficticios.
8. Probar escenarios de reformas y expedientes pendientes.
9. Solo entonces habilitar cálculo automático y avisos reales.

## 16. Fuentes de partida y cautela

- Decreto-Ley 88/2024, modificado por Decreto-Ley 133/2026.
- Resolución INAENE 2/2026.
- Resolución BCC 98/2026.
- Normas procedimentales, tributarias, registrales, notariales y sectoriales que establezcan plazos adicionales.

Las referencias del repositorio mantienen estados de verificación diferenciados. Fuente primaria de publicación normativa: https://www.gacetaoficial.gob.cu/.

**Límite funcional:** este documento diseña el sistema de plazos y alertas; no significa que Core ya calcule vencimientos ni envíe notificaciones.
