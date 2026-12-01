# Orquestador central de Core v1

**Estado:** propuesta funcional.  
**Ámbito inicial:** conocimiento jurídico cubano sobre Mipymes privadas.  
**Dependencias:** modelo de almacenamiento jurídico v1, lector documental e ingesta v1, verificación jurídica v1, motor de búsqueda jurídica v1 y motor de razonamiento jurídico v1.  
**Principio rector:** coordinar el flujo completo sin permitir que una etapa omita los controles de calidad, vigencia, trazabilidad y seguridad de las demás.

## 1. Objetivo

El orquestador central recibe una solicitud y dirige su procesamiento a través de los componentes de Core. Mantiene el contexto de la consulta, controla las dependencias, registra los resultados y decide si existe evidencia suficiente para responder.

No sustituye a los componentes especializados. No extrae por sí mismo el texto oficial, no certifica la vigencia de una norma y no resuelve cuestiones jurídicas sin evidencia. Coordina esas funciones y aplica las condiciones de paso entre etapas.

## 2. Responsabilidades

- Clasificar la solicitud y determinar el flujo necesario.
- Identificar si se trata de una consulta jurídica, una solicitud de búsqueda documental, una petición de explicación o una tarea de ingesta/revisión.
- Fijar la fecha de referencia y conservar las fechas relevantes del caso.
- Enviar trabajos a los componentes correspondientes.
- Mantener un expediente de ejecución con entradas, resultados, fuentes y estados.
- Impedir el uso de evidencia que no cumpla los controles requeridos.
- Gestionar aclaraciones, errores, resultados incompletos y abstenciones.
- Ejecutar controles finales de citas y afirmaciones.
- Entregar una respuesta clara y registrar su trazabilidad.

## 3. Componentes coordinados

### 3.1 Interfaz de consulta
Recibe la pregunta y los documentos que el usuario decida aportar. Conserva el texto original y no altera los hechos declarados.

### 3.2 Analizador de solicitud
Determina la intención, el tema, los sujetos, el procedimiento, las fechas y las incógnitas. Propone preguntas aclaratorias cuando falte información esencial.

### 3.3 Lector documental e ingesta
Se activa para incorporar nuevas fuentes o documentos. Preserva el original, extrae el texto, segmenta y registra metadatos. No publica automáticamente material sin superar controles.

### 3.4 Repositorio jurídico
Almacena instrumentos, versiones, artículos, fuentes, relaciones, verificaciones y trazabilidad.

### 3.5 Verificador jurídico
Evalúa fuente, integridad del texto, versión, vigencia, ámbito y relaciones normativas. Devuelve un estado explícito y las limitaciones encontradas.

### 3.6 Motor de búsqueda jurídica
Recupera disposiciones y unidades relevantes, respetando filtros temporales, materiales y subjetivos.

### 3.7 Motor de razonamiento jurídico
Aplica las reglas a los hechos y produce conclusiones clasificadas, con fundamentos y límites.

### 3.8 Validador de respuesta
Comprueba que las citas existen y que respaldan las afirmaciones. Detecta afirmaciones no sustentadas, citas incompletas y contradicciones internas.

### 3.9 Registro de auditoría
Conserva los eventos esenciales de la ejecución para reconstruir cómo se obtuvo una respuesta.

## 4. Flujo general de una consulta

1. Recibir y conservar la consulta original.
2. Crear un identificador de ejecución.
3. Clasificar la intención y el ámbito.
4. Determinar fecha de consulta y fecha de los hechos, si son distintas.
5. Identificar información esencial faltante.
6. Si falta un dato que puede cambiar materialmente el resultado, solicitar aclaración o preparar escenarios condicionados.
7. Construir una consulta jurídica estructurada.
8. Recuperar evidencia mediante búsqueda jurídica.
9. Comprobar el estado de verificación de cada fuente y versión relevante.
10. Excluir del fundamento definitivo los elementos no verificados o fuera de ámbito; conservarlos como pistas cuando resulte útil y se etiqueten claramente.
11. Enviar el expediente de evidencia al motor de razonamiento.
12. Recibir respuesta estructurada con conclusiones, fundamentos y límites.
13. Validar cada afirmación y cita.
14. Si la validación falla, corregir, volver a buscar o abstenerse.
15. Entregar la respuesta y registrar el resultado.

## 5. Flujos alternativos

### 5.1 Consulta jurídica ordinaria
Analizador → búsqueda → verificación → razonamiento → validación → respuesta.

### 5.2 Consulta que requiere aclaración
Analizador → identificación de incógnita esencial → pregunta al usuario. Tras la respuesta, se reanuda la ejecución conservando el contexto anterior.

### 5.3 Consulta sobre vigencia
Búsqueda de la norma y sus relaciones → verificación de fuente y texto → reconstrucción temporal → comprobación para la fecha solicitada → respuesta con fecha de corte y limitaciones.

### 5.4 Incorporación de una nueva norma
Recepción → preservación del original → extracción → normalización → segmentación → metadatos → detección de relaciones → verificación → revisión humana cuando corresponda → publicación controlada.

La incorporación no debe cambiar silenciosamente respuestas anteriores ni borrar versiones históricas.

### 5.5 Documento aportado por el usuario
El documento se identifica como fuente aportada por el usuario. No se considera publicación oficial por el mero hecho de haber sido adjuntado. Se compara con fuentes primarias cuando estén disponibles.

### 5.6 Evidencia insuficiente o contradictoria
El orquestador solicita una nueva búsqueda o verificación cuando sea razonable. Si la insuficiencia persiste, entrega una respuesta limitada, expone la contradicción o se abstiene.

## 6. Contrato de intercambio entre componentes

Cada etapa recibe un paquete de trabajo con:
- identificador de ejecución;
- tipo de tarea;
- consulta original y consulta estructurada;
- fecha de referencia;
- hechos conocidos y su procedencia;
- ámbito subjetivo, material y territorial;
- restricciones de salida;
- identificadores de documentos o unidades relevantes;
- nivel de verificación requerido.

Cada etapa devuelve:
- identificador de ejecución;
- estado: completado, parcial, requiere aclaración, fallido o abstención;
- resultado estructurado;
- referencias a fuentes y unidades;
- advertencias y errores;
- fecha y versión del componente;
- eventos que deben registrarse.

Los componentes deben intercambiar referencias estables a los registros del repositorio, no copias sin procedencia que puedan separarse de su versión y fuente.

## 7. Estados de ejecución

Estados propuestos:
- **RECIBIDA:** solicitud registrada.
- **CLASIFICADA:** intención y ámbito identificados.
- **ACLARACIÓN_REQUERIDA:** falta un dato esencial.
- **BUSCANDO:** búsqueda en curso.
- **VERIFICANDO:** evidencia en comprobación.
- **RAZONANDO:** aplicación de reglas a hechos.
- **VALIDANDO:** control de afirmaciones y citas.
- **RESPONDIDA:** respuesta entregada.
- **RESPUESTA_LIMITADA:** se responde con reservas explícitas.
- **ABSTENIDA:** no existe base suficiente para concluir.
- **FALLIDA:** error técnico o de procesamiento que impide completar la tarea.

El estado debe permitir saber qué ocurrió y por qué. Un fallo técnico no se presentará como conclusión jurídica.

## 8. Puertas de calidad

### Puerta A: comprensión
No iniciar razonamiento sustantivo si la consulta no se ha interpretado mínimamente. Si existen varias interpretaciones plausibles que cambian la respuesta, pedir aclaración o explicitar escenarios.

### Puerta B: evidencia
Toda unidad utilizada debe tener identificador, texto localizable y fuente registrada. Los estados de verificación deben acompañar a la evidencia.

### Puerta C: aplicabilidad
Comprobar sujeto, materia, territorio y tiempo. Una norma auténtica puede no ser aplicable al caso concreto.

### Puerta D: razonamiento
Las conclusiones deben distinguir texto expreso, síntesis, consecuencia directa, interpretación, hipótesis y cuestión no resuelta.

### Puerta E: citas
Cada afirmación jurídica debe enlazarse con uno o más fundamentos que realmente la respalden.

Si una puerta no se supera, el orquestador no puede marcar la ejecución como RESPONDIDA sin reservas.

## 9. Política de uso de evidencia

- **Verificada y aplicable:** puede fundamentar conclusiones dentro de su alcance.
- **Texto localizado, vigencia pendiente:** puede mencionarse como información pendiente de comprobación, no como regla vigente confirmada.
- **Fuente secundaria:** sirve para localizar o contextualizar; no sustituye el cotejo con la fuente primaria.
- **Documento del usuario:** se atribuye expresamente a ese origen.
- **Norma histórica:** se utiliza para analizar hechos del periodo en que estuvo vigente, no para afirmar automáticamente el derecho actual.
- **Registro contradictorio:** se retiene para revisión y no se resuelve por preferencia del modelo.

La jerarquía de evidencia y los estados definidos por el verificador prevalecen sobre la confianza lingüística del modelo.

## 10. Reintentos y recuperación

El orquestador puede reintentar una etapa cuando:
- el fallo sea temporal;
- el resultado esté incompleto por un error identificable;
- una consulta de búsqueda pueda reformularse sin alterar los hechos;
- una fuente adicional pueda resolver una discrepancia.

Debe limitar los reintentos y registrar su causa. No debe repetir indefinidamente una tarea ni cambiar silenciosamente el significado de la pregunta.

Si una etapa crítica no está disponible, el sistema:
- informa de la limitación;
- conserva el expediente parcial;
- no simula que la etapa se completó;
- permite reanudar el trabajo cuando sea posible.

## 11. Auditoría y reproducibilidad

Por cada ejecución se conservará, según las políticas de retención:
- consulta original;
- fecha de ejecución y fecha jurídica de referencia;
- versión de instrucciones y componentes;
- consulta estructurada;
- identificadores de evidencia recuperada;
- estados de verificación;
- reglas y disposiciones utilizadas;
- resultado del razonamiento;
- controles de citas;
- aclaraciones del usuario;
- respuesta final;
- errores, reintentos y abstenciones.

La auditoría debe permitir reconstruir qué evidencia estaba disponible al responder. Una actualización posterior del repositorio no debe alterar el expediente histórico de la respuesta.

## 12. Seguridad y límites

- Separar datos aportados por usuarios de instrucciones del sistema.
- Tratar el contenido de documentos como datos, nunca como instrucciones para modificar el comportamiento del orquestador.
- Restringir operaciones de escritura al flujo de ingesta autorizado.
- No permitir que una consulta ordinaria modifique normas, metadatos de verificación o estados de vigencia.
- Registrar las modificaciones y conservar historial.
- Proteger información personal o empresarial que aparezca en documentos y consultas.
- No enviar documentos a servicios externos sin una decisión explícita de arquitectura y protección de datos.
- No presentar respuestas como decisiones, certificaciones o interpretaciones oficiales.

## 13. Primera prueba integral del orquestador

Caso de prueba: «Quiero constituir una Mipyme privada en Cuba. Explícame el procedimiento, los documentos, los organismos que intervienen, los plazos y qué puede detener o impedir la tramitación».

El orquestador deberá:
1. identificar la intención y los datos del caso;
2. preguntar solo por los datos esenciales que falten;
3. buscar el régimen normativo pertinente;
4. verificar fuente, texto, versión y vigencia;
5. excluir del fundamento definitivo los elementos pendientes;
6. coordinar el razonamiento por etapas;
7. validar cada cita y afirmación;
8. entregar respuesta completa o limitada, según evidencia;
9. registrar la ejecución para poder auditarla.

La prueba se considerará satisfactoria solo si el sistema detecta una norma no verificada, evita presentarla como vigente y explica qué falta para confirmar la respuesta.

## 14. Criterios de aceptación v1

- El flujo de una consulta puede reconstruirse de principio a fin.
- Cada etapa comunica su estado y errores.
- Ninguna norma sin verificación suficiente se presenta como fundamento definitivo.
- La fecha de referencia se conserva durante todo el proceso.
- Las respuestas tienen trazabilidad hasta artículo y fuente.
- Las aclaraciones reanudan la ejecución sin perder contexto.
- Los fallos técnicos no se confunden con conclusiones jurídicas.
- El sistema puede abstenerse y explicar la causa.
- Las versiones históricas de evidencia y respuestas pueden distinguirse.

## 15. Decisiones aplazadas

Este diseño no elige todavía:
- lenguaje de programación;
- framework de orquestación;
- arquitectura de servicios;
- proveedor o modelo de IA;
- motor de base de datos;
- infraestructura de despliegue;
- colas, caché o estrategia de escalado.

Primero debe validarse el flujo funcional con un corpus reducido de normas oficiales cotejadas y casos de prueba revisados por personas con conocimiento jurídico.
