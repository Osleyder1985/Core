# Modelo de almacenamiento jurídico de Core

**Estado:** modelo de datos v1 aprobado funcionalmente por el usuario el 30 de noviembre de 2026.  
**Alcance:** legislación cubana; primera aplicación a Mipymes privadas.  
**Principio:** conservar la fuente original, estructurar las disposiciones y mantener la historia normativa sin sobrescribir versiones anteriores.

## 1. Unidad fundamental: el instrumento jurídico

Cada ley, decreto-ley, decreto, resolución u otra disposición se registra como un **instrumento jurídico** independiente.

Campos mínimos:
- Identificador interno estable.
- Tipo de norma.
- Número y año.
- Título oficial exacto.
- Organismo emisor.
- Fecha de aprobación o emisión.
- Fecha de publicación.
- Fecha de entrada en vigor, si está determinada.
- Fecha de fin de vigencia, si corresponde.
- Gaceta Oficial: número, edición, fecha y páginas.
- Identificador oficial GOC, si existe.
- Ámbito territorial.
- Ámbito subjetivo: Mipyme privada, estatal, CNA, TCP, general u otros.
- Materias.
- Estado de verificación documental.
- Estado de vigencia jurídica.
- Fecha de corte de la comprobación.

El identificador interno no cambia aunque cambie el estado de vigencia. Número y año no deben usarse como identificador único por sí solos: pueden existir normas de organismos distintos con igual numeración.

## 2. Fuente y archivo original

La fuente se registra por separado del instrumento porque una norma puede tener varias copias, formatos o ubicaciones.

Campos de la fuente:
- Identificador de fuente.
- Instrumento al que corresponde.
- Tipo de fuente: primaria oficial, copia digital, repositorio secundario, referencia bibliográfica.
- Institución o sitio que aloja el documento.
- URL.
- Nombre original del archivo.
- Formato y tamaño.
- Fecha de descarga.
- Huella SHA-256.
- Estado de autenticidad/verificación.
- Observaciones sobre integridad, legibilidad y calidad.

Regla: el PDF original se conserva sin editar. Las correcciones de OCR o normalizaciones se almacenan como derivados, nunca sustituyen el archivo original.

## 3. Estructura de una norma

Cada instrumento se descompone en unidades jurídicas jerárquicas:
- Parte o libro.
- Título.
- Capítulo.
- Sección.
- Artículo.
- Apartado o numeral.
- Inciso o letra.
- Disposición especial, transitoria, final o derogatoria.
- Anexo.

Cada unidad tendrá:
- Identificador estable.
- Instrumento y versión textual a la que pertenece.
- Identificador de unidad superior.
- Tipo y numeración literal.
- Orden en el documento.
- Texto literal.
- Página o rango de páginas.
- Coordenadas del fragmento en el PDF cuando se disponga.
- Estado de extracción.
- Estado de revisión humana.

No se debe asumir que todas las normas usan la misma jerarquía. El modelo debe aceptar artículos sin apartados, incisos anidados, anexos y disposiciones sin numeración.

## 4. Versiones y vigencia temporal

Core no debe reemplazar el texto anterior cuando una norma se modifica.

Se conservarán:
1. El texto tal como fue publicado originalmente.
2. Cada disposición modificativa.
3. La versión consolidada de trabajo, cuando pueda reconstruirse.
4. La fecha o intervalo temporal en que cada redacción resulta aplicable.
5. La evidencia normativa que produce el cambio.

La versión consolidada debe etiquetarse como:
- consolidación oficial, si la autoridad publicó una versión con ese carácter;
- consolidación editorial, si se reconstruyó a partir de normas modificativas;
- consolidación pendiente, si existen dudas.

Nunca presentar una consolidación editorial como texto oficial.

## 5. Relaciones normativas

Una relación es un registro independiente entre dos instrumentos o unidades jurídicas.

Campos:
- Disposición origen.
- Disposición destino.
- Tipo de relación: modifica, adiciona, deroga, sustituye, desarrolla, complementa, remite, exceptúa o interpreta.
- Unidad exacta que establece la relación.
- Fecha de efecto, si consta.
- Alcance total o parcial.
- Texto que sustenta la relación.
- Estado de verificación.
- Revisor y fecha de revisión.

Las relaciones inferidas por el modelo se guardan como propuestas y nunca se mezclan con relaciones confirmadas.

## 6. Reglas jurídicas estructuradas

Además del texto, Core podrá guardar reglas extraídas para facilitar consultas prácticas.

Ejemplo conceptual:
- Sujeto: aspirantes a socios fundadores de una Mipyme privada.
- Acción: presentar solicitud de creación.
- Autoridad: Dirección de Desarrollo Municipal.
- Condición: solicitud por la plataforma prevista.
- Plazo: el expresamente establecido en el artículo aplicable.
- Excepciones: las que recoja la norma.
- Fundamento: instrumento, artículo y apartado.
- Texto de respaldo: fragmento literal.
- Estado: pendiente de revisión o verificado.

Una regla no puede existir sin fundamento. Si no se identifica artículo y texto de respaldo, no se publica como regla jurídica.

## 7. Plazos

Los plazos se almacenan como datos tipados:
- cantidad;
- unidad (horas, días, meses, años);
- clase (hábiles, naturales, no especificados);
- evento que inicia el cómputo;
- sujeto obligado;
- actuación debida;
- posibilidad de suspensión o interrupción, si la norma lo establece;
- referencia exacta;
- observaciones de cómputo.

No se calcula una fecha límite automáticamente si el evento inicial o la regla de cómputo no están suficientemente determinados.

## 8. Estados separados

No mezclar calidad documental con vigencia jurídica.

### Estado documental
- registrado;
- archivo obtenido;
- texto extraído;
- OCR pendiente de revisión;
- revisado;
- fuente oficial cotejada.

### Estado jurídico
- pendiente de análisis;
- vigente;
- vigente con modificaciones;
- parcialmente derogado;
- derogado;
- sin vigencia por plazo;
- aplicación temporal agotada;
- estado incierto.

La norma puede estar documentalmente cotejada y aun así tener su vigencia pendiente de investigación.

## 9. Esquema relacional conceptual

Entidades:
- InstrumentoJuridico
- FuenteDocumental
- VersionNormativa
- UnidadJuridica
- RelacionNormativa
- ReglaJuridica
- PlazoJuridico
- Materia
- SujetoRegulado
- Verificacion
- ProcesoIngestion

Relaciones principales:
- Un instrumento puede tener varias fuentes.
- Un instrumento tiene una o varias versiones.
- Una versión contiene unidades jurídicas jerárquicas.
- Una unidad puede fundamentar varias reglas y plazos.
- Una relación normativa conecta dos instrumentos o unidades.
- Una verificación documenta la comprobación de una fuente, unidad, regla o relación.
- Un proceso de ingesta produce extracciones que siempre apuntan al archivo y página de origen.

## 10. Ejemplo de estructura JSON conceptual

Este ejemplo ilustra la forma de representar una disposición. No es todavía un contrato técnico definitivo ni un archivo de datos cargado:

```json
{
  "instrument_id": "CU-RES-INAENE-2-2026",
  "instrument_type": "resolucion",
  "number": "2",
  "year": 2026,
  "issuer": "INAENE",
  "title": "Título oficial pendiente de cotejo literal",
  "publication": {
    "gazette_number": "71",
    "edition": "ordinaria",
    "publication_date": "2026-09-02",
    "goc_id": "GOC-2026-478-071"
  },
  "document_status": "secondary_copy_pending_official_check",
  "legal_status": "pending_verification",
  "versions": [
    {
      "version_id": "CU-RES-INAENE-2-2026-ORIGINAL",
      "version_kind": "published_original",
      "effective_from": null,
      "effective_to": null,
      "provisions": [
        {
          "provision_id": "CU-RES-INAENE-2-2026-ART-11",
          "unit_type": "article",
          "number": "11",
          "literal_text": null,
          "page_start": null,
          "page_end": null,
          "review_status": "pending_official_collation"
        }
      ]
    }
  ],
  "relations": [],
  "verification_records": []
}
```

Los valores nulos son intencionales: Core no debe inventar fechas, textos o estados que aún no se hayan comprobado.

## 11. Ejemplo de cómo quedará una consulta

Pregunta: «¿Cuánto tiempo tiene la Dirección de Desarrollo Municipal para decidir sobre una solicitud de creación?»

Core deberá:
1. Buscar la regla por tema y sujeto.
2. Recuperar el artículo de la norma aplicable.
3. Comprobar la versión temporal de ese artículo.
4. Recuperar el texto literal y su referencia.
5. Responder con el plazo y aclarar desde qué evento se cuenta.
6. Advertir si el texto oficial o la vigencia no están verificados.

La respuesta no debe basarse solo en el resumen guardado en el expediente.

## 12. Criterios para aprobar el modelo

- Se puede identificar una norma sin ambigüedad.
- Se puede abrir la fuente original y localizar la página.
- Se puede recuperar el texto literal de un artículo.
- Se puede reconstruir qué redacción era aplicable en una fecha.
- Se pueden registrar modificaciones parciales sin borrar el texto anterior.
- Se distingue una relación confirmada de una inferida.
- Cada regla y plazo tiene fundamento trazable.
- Se separa estado documental de estado jurídico.
- Se puede filtrar por ámbito de Mipyme privada.
- Una consulta sin evidencia suficiente produce una advertencia, no una respuesta inventada.

## 13. Decisiones todavía abiertas

No se ha elegido base de datos, formato definitivo de intercambio, tecnología de búsqueda, motor vectorial ni lenguaje de implementación. Esas decisiones se tomarán cuando se apruebe el modelo funcional y se conozcan el volumen documental, las necesidades de consulta y los recursos disponibles.
