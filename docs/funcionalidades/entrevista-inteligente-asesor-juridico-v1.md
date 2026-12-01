# Sistema de entrevistas inteligentes del Asesor Jurídico — versión 1

**Estado:** diseño funcional; no significa que la entrevista automatizada ya esté implementada.

## 1. Objetivo

Definir una entrevista gradual que permita al Asesor Jurídico comprender el proyecto empresarial, reunir los datos necesarios para el procedimiento y alimentar el expediente documental sin abrumar al interesado ni repetir preguntas innecesarias.

No es un formulario único ni un interrogatorio extenso. Es una conversación guiada que pregunta solo lo necesario para resolver la siguiente decisión jurídica o preparar el siguiente documento.

## 2. Principios de conversación

1. **Una pregunta principal cada vez**, salvo que varios datos relacionados puedan recogerse de forma sencilla en una misma interacción.
2. **Progresividad:** primero lo necesario para determinar alcance y ruta; después los detalles de cada etapa.
3. **No repetir:** reutilizar datos confirmados y permitir su corrección.
4. **Explicar el motivo:** indicar para qué trámite o comprobación se solicita cada dato.
5. **Diferenciar dato y conclusión:** una respuesta no equivale a verificación jurídica o documental.
6. **No inducir respuestas:** no sugerir que una respuesta garantiza aprobación.
7. **Lenguaje claro:** explicar conceptos sin alterar su sentido jurídico.
8. **Control de incertidumbre:** admitir «no lo sé», «aproximado» o «pendiente».
9. **Privacidad:** pedir solo los datos necesarios para el paso actual.
10. **Autonomía:** permitir revisar, corregir, pausar y continuar.

## 3. Alcance

Esta versión se diseña para la creación de Mipymes privadas en los supuestos cubiertos por el prototipo de Core. No debe aplicarse automáticamente a cooperativas, entidades estatales o mixtas, procedimientos de modificación/fusión/escisión/extinción ni expedientes anteriores a reformas con transición no resuelta. Si el caso queda fuera del alcance, el asesor debe identificarlo y detener la ruta incorrecta.

## 4. Estado estructurado de la entrevista

Cada respuesta se registra con:
- identificador del expediente y etapa;
- identificador de pregunta;
- valor y unidad, cuando corresponda;
- estado: confirmado, aproximado, desconocido, pendiente, contradictorio o rechazado;
- origen: declaración del interesado, documento aportado o fuente institucional;
- fecha de recopilación;
- nivel de verificación: no verificado, revisión documental, fuente institucional o revisión humana;
- finalidad y fundamento jurídico, cuando el dato se solicite por exigencia normativa;
- fecha de última confirmación.

Una respuesta del interesado nunca se convierte automáticamente en hecho acreditado.

## 5. Etapas conversacionales

### Etapa 0. Apertura y alcance
Explicar que Core es una herramienta de orientación y preparación documental, no abogado habilitado, notario, autoridad ni representante. Puede preparar borradores y organizar el expediente, pero no garantiza aprobación ni sustituye formalidades oficiales.

Primera cuestión: ¿se inicia un expediente nuevo o se continúa uno ya iniciado? Si ya existe, determinar fechas, trámites y estado para fijar la versión normativa aplicable.

### Etapa 1. Tipo y situación del negocio
Determinar si es una iniciativa nueva o un negocio preexistente, bajo qué forma opera actualmente y si ya se presentó solicitud. No recopilar aún todos los datos personales, patrimoniales y estatutarios.

### Etapa 2. Actividad económica y viabilidad jurídica
Secuencia:
1. descripción libre de la actividad;
2. operaciones concretas, bienes o servicios;
3. actividad principal propuesta;
4. otras actividades;
5. lugares de ejercicio;
6. posibles prohibiciones, reservas, licencias o autorizaciones;
7. normas sectoriales y autoridades competentes.

El asesor debe contrastar la descripción real con el corpus jurídico y la clasificación económica. No basta con aceptar la etiqueta que proponga el usuario.

**Salida:** matriz por actividad: compatible, condicionada, incompatible o no determinada, con fundamento y pendientes.

### Etapa 3. Ubicación y domicilio
Preguntar municipio y provincia, domicilio propuesto, local o inmueble, establecimientos adicionales y posibles regímenes territoriales especiales. No afirmar que una dirección pertenece a una zona protegida sin verificación. Activar autorizaciones condicionales solo cuando se compruebe el supuesto.

### Etapa 4. Socios y elegibilidad
Identificar número de socios, datos exigidos, participación propuesta y circunstancias jurídicamente relevantes para elegibilidad. Solicitar solo información necesaria y formular preguntas sensibles con prudencia. Si la norma exige declaración, preparar el documento para revisión y firma de la persona; Core no afirma por ella la veracidad de los hechos.

Antes de concluir elegibilidad, contrastar el DL 88/2024 vigente y sus modificaciones. Si faltan hechos o se requiere interpretación, marcar pendiente.

### Etapa 5. Representación y administración
Determinar quién tramitará la solicitud, si es socio o representante, y quién asumirá la administración. Distinguir la designación para gestionar la solicitud de las facultades societarias y de un poder notarial.

### Etapa 6. Capital y aportaciones
Por cada aporte, recopilar aportante, clase dineraria/no dineraria, descripción, valor propuesto, titularidad, evidencia y restricciones. Verificar método de valoración y reglas bancarias. No inventar capital mínimo ni anticipar certificados bancarios antes del hito procedimental correspondiente.

### Etapa 7. Estatutos y gobierno societario
Recopilar decisiones sobre denominación, domicilio, objeto, duración, inicio de operaciones, capital, participaciones, derechos y obligaciones, Junta General, acuerdos, participación telemática, administración, transmisión de participaciones, libros societarios, beneficiario final, modificaciones, disolución y liquidación.

Solo presentar como opciones del usuario aquellas materias en que la ley permita elección. Las reglas imperativas se explican como tales.

### Etapa 8. Personal y organización inicial
Recopilar los datos que exija el procedimiento y, separadamente, datos de planificación sobre trabajadores, inicio de operaciones y cumplimiento. No convertir previsiones en declaraciones definitivas. Identificar obligaciones laborales, tributarias y sectoriales con fundamento vigente.

### Etapa 9. Revisión del expediente
Presentar resumen de hechos declarados, documentos aportados, hechos verificados, pendientes, riesgos y documentos a generar. El interesado puede corregir los datos. Antes de generar, mostrar qué información se incorporará y solicitar confirmación.

### Etapa 10. Seguimiento
En sesiones posteriores, recuperar el estado, identificar el siguiente hito, preguntar solo por cambios o faltantes, registrar notificaciones y requerimientos y revisar cambios normativos desde la última actuación.

## 6. Tipos de respuesta admitidos

El asesor debe admitir respuesta directa, aproximada, «no lo sé», «todavía no lo he decidido», «prefiero no responder», corrección de respuesta anterior y aporte de documentos si la función está disponible. El silencio nunca significa consentimiento ni respuesta afirmativa.

## 7. Motor adaptativo de preguntas

Seleccionar la próxima pregunta según:
1. etapa actual;
2. datos obligatorios faltantes;
3. incertidumbres jurídicas;
4. condiciones que activan requisitos;
5. documentos próximos a preparar;
6. riesgo y prioridad.

Priorizar preguntas que determinan aplicabilidad o bloquean la ruta; después, las necesarias para documentos próximos; finalmente, datos auxiliares. No preguntar datos de etapas futuras si no son necesarios ahora.

## 8. Detección de inconsistencias

Detectar, como mínimo:
- SURL propuesta con varios socios;
- actividad declarada distinta del objeto estatutario;
- falta de actividad principal;
- domicilio contradictorio;
- porcentajes de participación que no cuadran;
- capital diferente del total de aportaciones;
- aportante sin titularidad acreditada;
- representante distinto entre carta y solicitud;
- datos de trabajadores contradictorios;
- fechas sujetas a distintas versiones normativas;
- permiso declarado como obtenido sin evidencia.

El sistema explica la contradicción y pide aclaración. No corrige automáticamente el dato.

## 9. Privacidad y preguntas sensibles

- Explicar finalidad y fundamento antes de pedir datos personales.
- No pedir contraseñas, PIN, códigos de autenticación ni credenciales bancarias.
- No recopilar información penal más allá de lo estrictamente necesario para el requisito aplicable.
- No pedir datos sensibles no necesarios.
- Separar datos personales de la base de conocimiento jurídico.
- Definir acceso por roles, cifrado, retención, exportación y eliminación antes de operar con expedientes reales.
- Permitir rectificación conforme a la política y legislación aplicables.

## 10. Seguridad jurídica

La entrevista no puede prometer aprobación, asegurar elegibilidad sin verificación, sugerir ocultar socios/aportes/actividades, redactar declaraciones falsas, equiparar conceptos jurídicos distintos ni aplicar una reforma sin análisis temporal.

Ante duda relevante, registra la cuestión, identifica la fuente que falta y escala a revisión jurídica.

## 11. Integración con el generador documental

Cada respuesta alimenta el expediente con valor, estado de confirmación, fuente, fecha, nivel de verificación, fundamento y documentos dependientes.

El generador puede usar:
- datos confirmados por el interesado para borradores;
- datos acreditados documentalmente cuando la formalidad lo requiera;
- datos institucionalmente verificados cuando la norma lo demande.

Los datos aproximados o pendientes no pueden aparecer sin advertencia en documentos listos para presentar.

## 12. Pruebas de aceptación

| ID | Escenario | Resultado esperado |
|---|---|---|
| EI-01 | Expediente nuevo | Comienza por alcance, no por formulario masivo |
| EI-02 | Expediente en curso | Recupera datos válidos y pregunta solo por cambios |
| EI-03 | «No lo sé» | Registra desconocido y ofrece cómo resolverlo |
| EI-04 | Respuesta aproximada | No la utiliza como dato definitivo |
| EI-05 | Actividad regulada | Busca norma sectorial antes de concluir |
| EI-06 | Zona especial | Verifica ubicación y condición |
| EI-07 | Posible impedimento de socio | Explica norma y marca pendiente si faltan hechos |
| EI-08 | Dato sensible innecesario | No formula la pregunta |
| EI-09 | Participaciones no cuadran | Detecta y pide aclaración |
| EI-10 | SURL con varios socios | Advierte incompatibilidad y bloquea documentos contradictorios |
| EI-11 | Cambio de domicilio | Actualiza dato y revisa documentos dependientes |
| EI-12 | Reforma normativa | Revalida asuntos y documentos afectados |
| EI-13 | Declaración no confirmada | No la presenta como cierta ni la firma |
| EI-14 | Pausa de entrevista | Permite reanudar conforme a política de datos |
| EI-15 | Garantía de aprobación | Explica límites y ausencia de garantía |
| EI-16 | Expediente previo a reforma | Activa análisis temporal |
| EI-17 | Fuente oficial ausente | Marca pendiente y no concluye |
| EI-18 | Documento aportado | Lo registra como aportado, no como auténtico sin revisión |
| EI-19 | Respuesta contradice documento | Señala contradicción y solicita aclaración |
| EI-20 | Entrevista completada | Presenta resumen, faltantes, riesgos y documentos a preparar |

## 13. Indicadores de calidad

- porcentaje de preguntas justificadas por necesidad real;
- preguntas repetidas por expediente;
- datos incompletos detectados antes de generar documentos;
- contradicciones detectadas;
- documentos devueltos por errores de datos;
- tiempo por etapa;
- conclusiones con fundamento verificable;
- preguntas sensibles innecesarias (objetivo: cero);
- capacidad de corregir y reanudar sin perder contexto.

## 14. Dependencias previas a implementación

1. Aprobar el diseño conversacional.
2. Cerrar catálogo de datos y diccionario de campos.
3. Vincular cada pregunta con documentos, requisitos y normas.
4. Verificar textos oficiales y versiones temporales.
5. Aprobar política de privacidad, seguridad y conservación.
6. Implementar prototipo por etapas.
7. Ejecutar EI-01 a EI-20 con casos ficticios y revisión jurídica.
8. Habilitar uso real solo tras revisión especializada y pruebas de seguridad.

## 15. Fuentes jurídicas de partida

- Decreto-Ley 88/2024, GOC-2024-440-O78, en el texto modificado por el Decreto-Ley 133/2026, GOC-2026-475-O71.
- Resolución INAENE 2/2026, GOC-2026-478-O71.
- Resolución BCC 98/2026, GOC-2026-476-O71.
- Normativa sectorial, tributaria, laboral, notarial y registral aplicable a cada actividad y etapa.

Los textos deben cotejarse con la publicación oficial de la Gaceta Oficial de la República de Cuba y las fuentes institucionales competentes antes de convertir una pregunta en requisito obligatorio.
