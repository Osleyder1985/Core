# Acta base de la Fase 0 — alcance y línea base del piloto Core v1

**Estado:** línea base propuesta para revisión y aprobación. Este documento organiza las decisiones funcionales ya desarrolladas. No declara cerrada la Fase 0 mientras no se aprueben expresamente los puntos que requieren decisión del responsable del proyecto y no se asignen las revisiones pendientes.

## 1. Objetivo de la Fase 0

Fijar una base común para comenzar la construcción de Core sin alterar el alcance esencial del proyecto, duplicar documentos ni adelantar decisiones tecnológicas. La Fase 0 debe dejar identificados:
- propósito y límites del piloto;
- componentes incluidos y excluidos;
- documentos de referencia;
- decisiones aprobadas, propuestas y pendientes;
- responsabilidades que deben asignarse;
- condiciones para iniciar el trabajo sobre el corpus jurídico.

## 2. Propósito del producto

Core será una plataforma especializada en conocimiento y orientación jurídica cubana sobre Mipymes privadas. Su núcleo será una base jurídica versionada, verificable y trazable, conectada con herramientas para consultar normas y acompañar la preparación de un expediente de creación y primeros trámites.

El modo Asesor Jurídico digital será una función de Core. La entrevista sobre el proyecto empresarial se realizará dentro de ese modo, no en conversaciones generales ajenas a Core.

Core será una herramienta de orientación asistida por IA. No será autoridad administrativa, notaría, registro, banco, despacho ni representante del usuario; no emitirá autorizaciones ni garantizará decisiones institucionales.

## 3. Alcance propuesto del primer piloto

### 3.1 Materia jurídica

Delimitar el primer corpus al régimen de:
- creación y constitución de Mipymes privadas;
- formas societarias y estatutos;
- socios, aportaciones, administración y representación;
- procedimiento administrativo de creación y modificaciones iniciales;
- inscripción mercantil y tributaria en lo necesario para el itinerario inicial;
- obligaciones iniciales directamente relacionadas con el comienzo de operaciones;
- reglas sectoriales solo cuando sean necesarias para evaluar actividades incluidas en los casos piloto y exista fuente suficiente.

No se pretende cubrir desde el inicio todo el Derecho cubano, todas las formas de gestión no estatal ni todas las ramas tributarias, laborales, financieras, aduaneras, comerciales o sectoriales.

### 3.2 Funciones incluidas

1. Consulta jurídica sobre el corpus piloto con fecha de referencia y citas.
2. Visualización de fuente, artículo, versión y estado de verificación.
3. Advertencia de incertidumbre y abstención cuando la evidencia no alcance.
4. Entrevista conversacional del Asesor Jurídico digital.
5. Expediente del proyecto con procedencia y estado de cada dato.
6. Itinerario de constitución con etapas, dependencias y pendientes.
7. Evaluación preliminar de actividades económicas dentro del corpus verificado.
8. Preparación de borradores documentales no oficiales.
9. Gestión de tareas y plazos únicamente cuando la regla, el evento inicial y el método de cómputo estén comprobados.
10. Historial y auditoría básicos de consultas, cambios y documentos.

### 3.3 Funciones excluidas del primer piloto

- presentación automática de solicitudes en plataformas oficiales;
- integración directa con bancos, notarías, Registro Mercantil u ONAT;
- firma electrónica, autenticación o certificación oficial;
- representación ante autoridades;
- dictámenes jurídicos profesionales vinculantes;
- cobertura exhaustiva de todas las actividades económicas;
- cálculo automático de cualquier plazo cuyo método no esté verificado;
- envío de notificaciones legales con garantía de recepción;
- asesoramiento integral de materias no incluidas en el corpus piloto;
- automatización de decisiones administrativas.

## 4. Usuarios y escenarios del piloto

### Usuario principal
Persona que necesita comprender los requisitos jurídicos para crear una Mipyme privada y organizar la preparación de su expediente.

### Escenarios mínimos
- consulta sobre un requisito jurídico concreto;
- comparación de la regla aplicable antes y después de una reforma;
- inicio de expediente y entrevista gradual;
- detección de datos faltantes o contradictorios;
- análisis de una o varias actividades económicas;
- preparación de borradores a partir de datos declarados y acreditados;
- seguimiento de tareas y plazos validados;
- consulta que debe terminar en abstención por falta de fuente o información.

El piloto debe usar primero expedientes ficticios. Cualquier prueba con datos reales requiere autorización, finalidad definida y controles de privacidad.

## 5. Documentos de diseño que forman la línea base

Los siguientes documentos existentes constituyen referencias de diseño. Su inclusión en esta lista no significa que estén implementados ni que su contenido jurídico haya sido validado.

### 5.1 Arquitectura e ingeniería
- `docs/arquitectura/motor-conocimiento-juridico.md`
- `docs/arquitectura/modelo-almacenamiento-juridico-v1.md`
- `docs/arquitectura/lector-documental-ingesta-v1.md`
- `docs/arquitectura/verificacion-juridica-v1.md`
- `docs/arquitectura/motor-busqueda-juridica-v1.md`
- `docs/arquitectura/motor-razonamiento-juridico-v1.md`
- `docs/arquitectura/orquestador-central-v1.md`
- `docs/arquitectura/generador-documental-juridico-v1.md`
- `docs/arquitectura/diccionario-maestro-datos-expediente-v1.md`
- `docs/arquitectura/matriz-cumplimiento-juridico-actividad-economica-v1.md`
- `docs/arquitectura/sistema-plazos-tareas-alertas-juridicas-v1.md`
- `docs/arquitectura/prototipo-funcional-v1.md`
- `docs/arquitectura/matriz-concordancias-dl-88-2024-v1.md`
- `docs/arquitectura/arquitectura-maestra-integracion-core-v1.md`

### 5.2 Funcionalidades del Asesor
- `docs/funcionalidades/asesor-juridico-creacion-mipyme-privada.md`
- `docs/funcionalidades/entrevista-inteligente-asesor-juridico-v1.md`
- `docs/funcionalidades/itinerario-constitucion-mipyme-privada-v1.md`

### 5.3 Pruebas y planificación
- `docs/pruebas/protocolo-pruebas-juridicas-funcionales-core-v1.md`
- `docs/planificacion/cierre-corpus-piloto-v1.md`
- `docs/planificacion/plan-maestro-construccion-core-v1.md`

### 5.4 Base jurídica y plantillas
- `knowledge_base/legislacion/cuba/mipymes_privadas/inventario-normativo-preliminar.md`
- `knowledge_base/legislacion/cuba/mipymes_privadas/resolucion-inaene-2-2026.md`
- `docs/plantillas/expediente-creacion-mipyme-privada/`

Los modelos documentales son plantillas de trabajo no oficiales. Deben cotejarse con la normativa aplicable y revisarse antes de cualquier uso formal.

## 6. Estado de los documentos y del conocimiento jurídico

| Área | Estado de la línea base | Condición para uso operativo |
|---|---|---|
| Diseño funcional | Documentado en el repositorio | Resolver discrepancias y aprobar alcance |
| Modelo de almacenamiento | Aprobado funcionalmente como diseño | Implementar y probar |
| Ingesta y extracción | Diseñado | Implementar y medir calidad |
| Verificación jurídica | Diseñada | Cotejar instrumentos con Gaceta Oficial |
| Búsqueda y razonamiento | Diseñados | Implementar y aprobar pruebas |
| Asesor e itinerario | Diseñados | Implementar con corpus y datos controlados |
| Generador documental | Diseñado | Validar plantillas y reglas; implementar |
| Plazos y alertas | Diseñados | Verificar reglas y cómputos antes de activar |
| Inventario normativo | Preliminar | Completar cotejo y estado de vigencia |
| Concordancias DL 88/2024 | Matriz de trabajo | Cotejo primario y revisión jurídica |
| Protocolo de pruebas | Documentado | Crear gold standard y ejecutar pruebas |
| Software ejecutable | No acreditado por esta documentación | Construcción técnica pendiente |

## 7. Decisiones de alcance

| Decisión | Propuesta para el piloto | Estado |
|---|---|---|
| Jurisdicción | República de Cuba | Definida como ámbito del proyecto |
| Sujeto principal | Mipymes privadas | Definido como foco inicial |
| Primer recorrido | Creación y primeros trámites | Propuesto como caso de uso prioritario |
| Corpus | Normas esenciales de constitución y funcionamiento inicial | Pendiente de lista cerrada |
| Actividades económicas | Solo casos con fuentes sectoriales suficientes | Propuesto |
| Usuarios de prueba | Casos sintéticos primero | Propuesto |
| Documentos | Borradores no oficiales | Definido como límite |
| Integraciones institucionales | Fuera del primer piloto | Propuesto |
| Cálculo de plazos | Solo reglas verificadas | Regla obligatoria |
| Tecnologías | No decidir en Fase 0 | Pendiente para evaluación posterior |
| Despliegue | Entorno controlado de prueba | Pendiente de diseño técnico |
| Operación y mantenimiento | Requiere responsables definidos | Pendiente |

## 8. Responsabilidades que deben asignarse

No se asignan nombres ni se presume disponibilidad de profesionales. Antes de iniciar Fase 1 deben identificarse responsables para:

| Función | Responsabilidad |
|---|---|
| Responsable del producto | Aprobar alcance, prioridades y cambios |
| Revisión jurídica principal | Cotejar fuentes y aprobar criterios jurídicos |
| Revisión jurídica sectorial | Revisar actividades reguladas cuando se incluyan |
| Responsable técnico | Evaluar arquitectura e implementación |
| Seguridad y privacidad | Definir controles, permisos y tratamiento de datos |
| Pruebas y calidad | Mantener casos, evidencias, defectos y regresión |

En un equipo pequeño pueden acumularse funciones, pero los criterios jurídicos críticos deben recibir revisión competente y documentada.

## 9. Registro de decisiones pendientes

1. Aprobar expresamente el alcance del piloto descrito en este documento.
2. Cerrar la lista de instrumentos jurídicos esenciales para el primer corpus.
3. Definir quién realizará el cotejo directo con la Gaceta Oficial.
4. Definir quién revisará los casos jurídicos gold standard.
5. Determinar las actividades económicas concretas que se incluirán en el piloto.
6. Establecer el responsable de producto y el responsable técnico.
7. Aprobar el tratamiento de datos, retención y acceso para pruebas con usuarios.
8. Determinar los recursos y disponibilidad antes de fijar calendario.
9. Resolver las discrepancias detectadas entre documentos de diseño, si las hubiera.
10. Decidir las tecnologías solo después de traducir requisitos a criterios comparables y realizar pruebas de concepto.

## 10. Criterios de salida de la Fase 0

La Fase 0 podrá declararse cerrada cuando:
- el alcance del piloto esté aprobado;
- los documentos de referencia estén identificados y versionados;
- las funciones incluidas y excluidas estén aceptadas;
- las responsabilidades de revisión estén asignadas;
- las decisiones pendientes tengan responsable y vía de resolución;
- el plan de corpus de Fase 1 tenga una lista priorizada de instrumentos;
- las reglas de no implementación prematura y no validación jurídica sin fuente primaria estén aceptadas.

## 11. Puerta de entrada a la Fase 1

Una vez aprobada la Fase 0, comenzar la selección y cotejo del corpus jurídico. Para cada instrumento:
1. localizar publicación oficial en la Gaceta Oficial;
2. conservar archivo original y metadatos;
3. verificar integridad y texto íntegro;
4. identificar modificaciones, derogaciones y disposiciones transitorias;
5. registrar publicación y entrada en vigor;
6. cotejar unidades normativas relevantes;
7. preparar preguntas y casos de prueba;
8. obtener revisión jurídica antes de elevar su estado de verificación.

Fuente institucional prioritaria: https://www.gacetaoficial.gob.cu/.

## 12. Control de cambios

Toda modificación del alcance, funciones incluidas, corpus o criterios de aceptación debe registrarse con fecha, motivo, autor, impacto sobre pruebas y aprobación. Los documentos especializados continúan siendo la fuente detallada de sus respectivos módulos; esta acta fija el alcance del piloto y no los reemplaza.

**Conclusión:** este documento deja preparada una línea base para la Fase 0. La Fase 0 sigue abierta hasta la aprobación de las decisiones indicadas en los apartados 7, 8 y 9. No se afirma que el corpus esté cotejado ni que el software esté implementado.
