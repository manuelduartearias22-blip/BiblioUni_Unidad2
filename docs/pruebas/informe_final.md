
# Informe final de calidad y pruebas de software — BiblioUni

**Institución:** Uniempresarial  
**Asignatura:** Pruebas de Software  
**Unidad 3:** Implementación de pruebas  
**Actividad:** Suite de pruebas completa e informe final de calidad de BiblioUni  
**Estudiante:** Manuel Enrique Duarte Arias  
**Docente:** William Arturo Gil Rativa  
**Fecha:** 4 de diciembre de 2026  
**Repositorio:** [BiblioUni_Unidad2](https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2)

---

## Tabla de contenido

1. [Resumen ejecutivo](#1-resumen-ejecutivo)
2. [Objetivos](#2-objetivos)
3. [Alcance de las pruebas](#3-alcance-de-las-pruebas)
4. [Herramientas y metodología](#4-herramientas-y-metodología)
5. [Estadísticas de ejecución](#5-estadísticas-de-ejecución)
6. [Resultados de las pruebas MockMvc](#6-resultados-de-las-pruebas-mockmvc)
7. [Cobertura de código con JaCoCo](#7-cobertura-de-código-con-jacoco)
8. [Resultados de Postman](#8-resultados-de-postman)
9. [Integración continua con GitHub Actions](#9-integración-continua-con-github-actions)
10. [Registro y trazabilidad de defectos](#10-registro-y-trazabilidad-de-defectos)
11. [Indicadores adicionales de calidad](#11-indicadores-adicionales-de-calidad)
12. [Análisis crítico del proceso](#12-análisis-crítico-del-proceso)
13. [Lecciones aprendidas](#13-lecciones-aprendidas)
14. [Recomendaciones de mejora](#14-recomendaciones-de-mejora)
15. [Conclusiones](#15-conclusiones)
16. [Referencias](#16-referencias)

---

## 1. Resumen ejecutivo

El presente informe consolida los resultados del proceso de implementación, automatización y evaluación de las pruebas de software del proyecto BiblioUni, desarrollado como parte de la Unidad 3 de la asignatura Pruebas de Software.

La estrategia de aseguramiento de la calidad comprendió pruebas unitarias, pruebas de API REST, validaciones de contrato, medición de cobertura de código y automatización mediante integración continua.

Se utilizaron JUnit 5, Mockito, MockMvc, Maven, Postman, JaCoCo y GitHub Actions para evaluar las funcionalidades implementadas en los módulos de materiales, préstamos y multas.

**Tabla 1. Resumen ejecutivo de los resultados de calidad.**

| Indicador | Resultado |
|---|---:|
| Pruebas automatizadas Maven | 55 |
| Pruebas exitosas | 55 |
| Fallos | 0 |
| Errores | 0 |
| Pruebas omitidas | 0 |
| Tasa de éxito | 100 % |
| Solicitudes ejecutadas en Postman | 30 |
| Validaciones exitosas en Postman | 73 |
| Validaciones fallidas en Postman | 0 |
| Cobertura global de instrucciones | 98 % |
| Cobertura global de ramas | 100 % |
| Cobertura de la capa de servicios | 100 % |
| Integración continua | Exitosa |

*Nota. Elaboración propia a partir de los resultados obtenidos mediante Maven, JaCoCo, Postman y GitHub Actions.*

Los resultados evidencian el cumplimiento del umbral mínimo de cobertura establecido para la capa de servicios y una ejecución satisfactoria de las pruebas implementadas. No obstante, estos resultados no garantizan la ausencia absoluta de defectos fuera del alcance evaluado.

---

## 2. Objetivos

### 2.1. Objetivo general

Evaluar la calidad funcional y técnica del sistema BiblioUni mediante la implementación de una suite de pruebas automatizadas, pruebas de contrato, medición de cobertura e integración continua.

### 2.2. Objetivos específicos

- Implementar pruebas de API REST mediante MockMvc para los controladores de materiales y préstamos.
- Verificar operaciones HTTP GET, POST, PUT y DELETE.
- Validar respuestas HTTP, estructuras JSON y restricciones de entrada.
- Implementar una colección Postman con al menos 20 solicitudes.
- Alcanzar una cobertura mínima del 60 % en la capa de servicios.
- Automatizar la ejecución de pruebas mediante GitHub Actions.
- Identificar y documentar deficiencias de validación y riesgos residuales.
- Consolidar los resultados, indicadores y lecciones aprendidas del proceso.

---

## 3. Alcance de las pruebas

Las pruebas se concentraron en las funcionalidades disponibles en la implementación académica de BiblioUni.

**Tabla 2. Alcance funcional de las pruebas.**

| Módulo | Funcionalidades evaluadas |
|---|---|
| Materiales | Consulta, creación, actualización, eliminación y disponibilidad. |
| Préstamos | Solicitudes de préstamo y validación de condiciones de negocio. |
| Multas | Consulta y cálculo según los escenarios implementados. |
| API REST | Códigos HTTP, estructura JSON y validación de solicitudes. |
| Servicios | Reglas de negocio, escenarios positivos y negativos. |
| Integración continua | Compilación, ejecución de pruebas y generación de reportes. |

*Nota. Elaboración propia con base en las funcionalidades implementadas en el repositorio.*

### 3.1. Exclusiones

No se realizaron pruebas exhaustivas de seguridad, concurrencia, carga, estrés, persistencia en bases de datos externas ni compatibilidad entre navegadores.

Estas exclusiones delimitan la interpretación de los resultados y representan oportunidades para futuras iteraciones.

---

## 4. Herramientas y metodología

**Tabla 3. Herramientas utilizadas durante el proceso de pruebas.**

| Herramienta | Aplicación |
|---|---|
| Java 21 | Lenguaje y entorno de ejecución. |
| Spring Boot 3.5.7 | Desarrollo de servicios y controladores REST. |
| JUnit 5 | Implementación de pruebas automatizadas. |
| Mockito | Simulación de dependencias. |
| MockMvc | Evaluación de solicitudes y respuestas HTTP. |
| Maven | Compilación, ejecución y verificación de pruebas. |
| JaCoCo 0.8.13 | Medición de cobertura de código. |
| Postman | Pruebas funcionales y de contrato de API. |
| Git | Control de versiones y trazabilidad de cambios. |
| GitHub Actions | Automatización de integración continua. |
| Visual Studio Code | Desarrollo y documentación. |

*Nota. Elaboración propia a partir de la configuración tecnológica del proyecto.*

### 4.1. Metodología aplicada

El proceso comprendió las siguientes etapas:

1. Revisión de las pruebas existentes.
2. Identificación de escenarios funcionales y negativos.
3. Implementación de pruebas unitarias y de API.
4. Ejecución de pruebas mediante Maven.
5. Evaluación de cobertura mediante JaCoCo.
6. Ampliación de escenarios para mejorar la cobertura.
7. Configuración de integración continua.
8. Implementación y ejecución de pruebas de contrato en Postman.
9. Revisión de hallazgos y documentación de resultados.

Se utilizaron técnicas de partición de equivalencia, valores límite, pruebas negativas y verificación de reglas de negocio.

---

## 5. Estadísticas de ejecución

La ejecución final de la suite automatizada se realizó mediante el comando:

```bash
mvn clean verify
```

El proceso finalizó satisfactoriamente con el resultado `BUILD SUCCESS`.

**Tabla 4. Resultados generales de la ejecución automatizada.**

| Resultado | Cantidad | Porcentaje |
|---|---:|---:|
| Pruebas exitosas | 55 | 100 % |
| Fallos | 0 | 0 % |
| Errores | 0 | 0 % |
| Pruebas omitidas | 0 | 0 % |
| Total | 55 | 100 % |

*Nota. Resultados registrados por Maven Surefire durante la ejecución final.*

**Figura 1. Ejecución final de las 55 pruebas automatizadas.**

![Ejecución Maven](evidencia_u3_32_maven_verify_final_55_pruebas.png)

*Nota. Captura propia de la ejecución exitosa de Maven.*

### 5.1. Distribución de las pruebas

**Tabla 5. Distribución de pruebas por clase.**

| Clase de prueba | Cantidad | Tipo |
|---|---:|---|
| MaterialServiceTest | 14 | Unitaria de servicio |
| PrestamoServiceTest | 6 | Unitaria de servicio |
| MaterialControllerTest | 3 | Prueba de controlador preexistente |
| MaterialControllerApiTest | 16 | API REST con MockMvc |
| PrestamoControllerApiTest | 16 | API REST con MockMvc |
| Total | 55 | Suite automatizada |

*Nota. La clasificación diferencia las pruebas de servicios, las pruebas preexistentes del controlador y las nuevas pruebas de API.*

Las pruebas parametrizadas se contabilizan según sus ejecuciones individuales.

**Figura 2. Distribución de las pruebas automatizadas.**

![Distribución de pruebas](evidencia_u3_33_distribucion_55_pruebas.png)

*Nota. Captura propia de los resultados de Maven.*

### 5.2. Tasa de éxito

La tasa de éxito se calculó mediante la siguiente fórmula:

**Tasa de éxito = (Pruebas exitosas / Pruebas ejecutadas) × 100**

Tasa de éxito = (55 / 55) × 100 = **100 %**

Este resultado indica que todos los escenarios incluidos en la ejecución final cumplieron sus resultados esperados.

---

## 6. Resultados de las pruebas MockMvc

Las pruebas de API REST permitieron verificar el comportamiento de los controladores mediante solicitudes HTTP simuladas, aislando las dependencias de la capa de servicios con Mockito.

**Tabla 6. Distribución de las nuevas pruebas de API REST.**

| Controlador | Operación evaluada | Pruebas |
|---|---|---:|
| MaterialController | GET | 3 |
| MaterialController | POST | 8 |
| MaterialController | PUT | 3 |
| MaterialController | DELETE | 2 |
| PrestamoController | GET de multas | 9 |
| PrestamoController | POST de solicitudes | 7 |
| Total | | 32 |

*Nota. Elaboración propia a partir de las ejecuciones de las clases MaterialControllerApiTest y PrestamoControllerApiTest.*

### 6.1. Validaciones realizadas

- Consulta de recursos existentes e inexistentes.
- Creación de materiales válidos.
- Rechazo de materiales duplicados.
- Rechazo de identificadores inválidos.
- Rechazo de títulos vacíos.
- Actualización de materiales.
- Validación de coincidencia entre identificadores.
- Eliminación de recursos.
- Solicitudes de préstamo.
- Escenarios de consulta de multas.
- Verificación de estructuras JSON.
- Verificación de códigos de respuesta HTTP.

**Tabla 7. Códigos HTTP evaluados.**

| Código | Significado |
|---|---|
| 200 | Solicitud procesada correctamente. |
| 201 | Recurso creado correctamente. |
| 204 | Operación exitosa sin contenido. |
| 400 | Solicitud inválida. |
| 404 | Recurso no encontrado. |
| 409 | Conflicto con el estado del recurso. |

*Nota. Los códigos HTTP se verificaron de acuerdo con el comportamiento esperado de cada operación.*

**Figura 3. Implementación de pruebas MockMvc para materiales.**

![MockMvc materiales](evidencia_u3_04_mockmvc_materiales.png)

**Figura 4. Implementación de pruebas MockMvc para préstamos.**

![MockMvc préstamos](evidencia_u3_05_mockmvc_prestamos.png)

*Nota. Capturas propias del proceso de implementación y ejecución de pruebas de API.*

---

## 7. Cobertura de código con JaCoCo

JaCoCo permitió identificar las instrucciones, ramas, líneas y métodos ejecutados durante las pruebas automatizadas.

El requisito académico establecía una cobertura mínima del 60 % en la capa de servicios. El resultado alcanzado fue del 100 %.

**Tabla 8. Cobertura de código por paquete.**

| Paquete | Instrucciones | Ramas |
|---|---:|---:|
| com.bibliouni | 37 % | No aplica |
| com.bibliouni.servicio | 100 % | 100 % |
| com.bibliouni.controlador | 100 % | 100 % |
| com.bibliouni.modelo | 100 % | No aplica |
| Cobertura global | 98 % | 100 % |

*Nota. Los porcentajes corresponden al reporte generado por JaCoCo. Los paquetes sin ramas evaluables se identifican como no aplicables.*

**Figura 5. Reporte global de cobertura JaCoCo.**

![Cobertura global](evidencia_u3_34_jacoco_cobertura_global.png)

### 7.1. Cobertura de la capa de servicios

**Tabla 9. Cobertura por clase de servicio.**

| Clase | Instrucciones | Ramas | Líneas |
|---|---:|---:|---:|
| MaterialService | 100 % | 100 % | 100 % |
| PrestamoService | 100 % | 100 % | 100 % |
| Total servicios | 100 % | 100 % | 100 % |

*Nota. Resultados obtenidos del reporte de cobertura de la capa de servicios.*

**Figura 6. Cobertura de las clases de servicio.**

![Cobertura servicios](evidencia_u3_35_jacoco_cobertura_servicios.png)

### 7.2. Indicadores globales de cobertura

**Tabla 10. Elementos de código cubiertos.**

| Elemento | Total | Cubiertos | No cubiertos |
|---|---:|---:|---:|
| Instrucciones | 334 | 329 | 5 |
| Ramas | 22 | 22 | 0 |
| Líneas | 97 | 96 | 1 |
| Métodos | 28 | 27 | 1 |

*Nota. Datos obtenidos del reporte final de JaCoCo.*

### 7.3. Interpretación de los resultados

La cobertura de la capa de servicios superó en 40 puntos porcentuales el requisito mínimo establecido.

El 100 % de cobertura de ramas indica que todas las ramas identificadas por JaCoCo fueron ejecutadas al menos una vez. Sin embargo, la cobertura estructural no demuestra por sí sola que se hayan evaluado todas las combinaciones posibles de datos ni todas las condiciones de negocio.

La cobertura global inferior al 100 % se concentra en el paquete principal de la aplicación.

---

## 8. Resultados de Postman

Se implementó una colección denominada BiblioUni API - Unidad 3, organizada por recursos y configurada mediante la variable `base_url`.

**URL base:**

```text
http://localhost:8080
```

La aplicación se inició mediante:

```bash
mvn spring-boot:run
```

La colección exportada se encuentra disponible en:

[BiblioUni.postman_collection.json](BiblioUni.postman_collection.json)

**Tabla 11. Resultados de ejecución de Postman.**

| Indicador | Resultado |
|---|---:|
| Solicitudes ejecutadas | 30 |
| Iteraciones | 1 |
| Validaciones exitosas | 73 |
| Validaciones fallidas | 0 |
| Validaciones omitidas | 0 |
| Errores de ejecución | 0 |
| Tasa de éxito | 100 % |
| Duración total | 4,159 segundos |
| Tiempo promedio de respuesta | 47 ms |

*Nota. Resultados obtenidos mediante Postman Collection Runner en el entorno local.*

**Figura 7. Colección de pruebas de API REST.**

![Colección Postman](evidencia_u3_26_postman_coleccion_importada.png)

**Figura 8. Resultados finales de Postman Collection Runner.**

![Resultados Postman](evidencia_u3_29_postman_resultados_exitosos.png)

**Figura 9. Detalle de las pruebas de contrato ejecutadas.**

![Detalle Postman](evidencia_u3_30_postman_runner_grid.png)

*Nota. Capturas propias de la configuración y ejecución de la colección Postman.*

### 8.1. Validación de contratos

Las pruebas de contrato incluyeron, según el escenario:

- Verificación del código de respuesta HTTP.
- Verificación del tipo de contenido JSON.
- Validación de estructuras y propiedades de respuesta.
- Comprobación de tipos de datos.
- Evaluación de respuestas ante solicitudes inválidas.
- Validación de respuestas sin contenido cuando corresponde.

### 8.2. Interpretación

Las 30 solicitudes superaron en 10 el requisito mínimo de 20 solicitudes.

Las 73 validaciones exitosas evidencian que las respuestas obtenidas cumplieron las comprobaciones definidas en la colección.

El tiempo promedio de 47 ms constituye una referencia del comportamiento local observado. No debe interpretarse como una prueba formal de rendimiento, capacidad o escalabilidad.

---

## 9. Integración continua con GitHub Actions

Se configuró un workflow de integración continua denominado:

**BiblioUni CI - Suite de pruebas**

El archivo de configuración se encuentra en:

[.github/workflows/tests.yml](../../.github/workflows/tests.yml)

El workflow automatiza:

1. Descarga del código fuente.
2. Configuración del entorno Java 21.
3. Gestión de dependencias Maven.
4. Compilación y ejecución de pruebas.
5. Verificación de cobertura.
6. Generación de reportes.
7. Publicación de artefactos.

**Tabla 12. Resultados de integración continua.**

| Componente | Resultado |
|---|---|
| Compilación | Exitosa |
| Pruebas automatizadas | 55 exitosas |
| Verificación de cobertura | Exitosa |
| Reporte JaCoCo | Generado |
| Reportes Surefire | Generados |
| Artefactos | Publicados |
| Estado del workflow | Success |

*Nota. Elaboración propia a partir de los resultados de GitHub Actions.*

**Figura 10. Ejecución exitosa del workflow.**

![GitHub Actions](evidencia_u3_23_github_actions_validacion_final.png)

**Figura 11. Artefactos generados mediante integración continua.**

![Artefactos](evidencia_u3_22_github_actions_artifacts_sin_advertencias.png)

### 9.1. Artefactos disponibles

| Artefacto | Contenido |
|---|---|
| reporte-jacoco | Reporte HTML y archivos de cobertura. |
| resultados-pruebas | Reportes de ejecución de Maven Surefire. |

La automatización facilita la detección temprana de regresiones y permite reproducir las verificaciones en un entorno independiente del equipo local.

[Consultar ejecuciones de GitHub Actions](https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2/actions)

---

## 10. Registro y trazabilidad de defectos

Durante la revisión técnica del código se identificaron deficiencias relacionadas con la validación de los datos de entrada del módulo de materiales.

La implementación original del método crearMaterial verificaba que el objeto no fuera nulo y que no existiera un identificador duplicado. Sin embargo, no comprobaba todas las restricciones de los atributos individuales.

### 10.1. Registro de hallazgos

**Tabla 13. Registro de defectos y deficiencias de validación.**

| ID | Descripción | Severidad propuesta | Estado |
|---|---|---|---|
| DEF-001 | Ausencia de validación de identificadores nulos, negativos o iguales a cero. | Alta | Corregido en la API; pendiente de validación directa en servicios. |
| DEF-002 | Ausencia de validación de títulos nulos, vacíos o compuestos por espacios. | Media | Corregido en la API; pendiente de validación directa en servicios. |
| DEF-003 | Ausencia de una restricción de longitud máxima para el título. | Media | Restricción implementada; pendiente de confirmación específica mediante prueba de valor límite. |

*Nota. Los hallazgos se sustentan en la comparación del código original con las modificaciones del commit c769d81. La severidad corresponde a una valoración técnica del impacto potencial.*

### 10.2. Descripción e impacto

#### DEF-001. Identificadores inválidos

La ausencia de validación del identificador podía permitir el almacenamiento de valores incompatibles con las restricciones actuales del modelo.

Un identificador nulo podía ocasionar excepciones durante las búsquedas posteriores, debido al uso del método equals sobre el identificador almacenado.

**Corrección implementada:**

- @NotNull
- @Positive
- @Valid en el controlador.

#### DEF-002. Títulos inválidos

La ausencia de validación del título permitía que la capa de servicios recibiera objetos con información descriptiva incompleta.

**Corrección implementada:**

- @NotBlank
- @Valid en el controlador.

#### DEF-003. Longitud máxima del título

El modelo original no establecía un límite máximo para la longitud del título. La versión actual incorpora una restricción de 200 caracteres como regla de validación.

**Corrección implementada:**

- @Size(max = 200)
- @Valid en el controlador.

La ausencia previa de esta restricción se considera una deficiencia frente a la regla actual. No se dispone de evidencia suficiente para afirmar que el límite de 200 caracteres fuera un requisito formal de la versión anterior.

### 10.3. Matriz de trazabilidad

**Tabla 14. Relación entre hallazgos, correcciones y pruebas.**

| ID | Corrección | Verificación | Resultado |
|---|---|---|---|
| DEF-001 | @NotNull y @Positive | rechazarIdentificadoresInvalidos() | HTTP 400 para 0, -1 y -100. |
| DEF-002 | @NotBlank | rechazarTitulosInvalidos() | HTTP 400 para títulos vacíos y espacios. |
| DEF-003 | @Size(max = 200) | Validación declarativa del modelo | Pendiente de confirmar mediante prueba específica. |

*Nota. Las pruebas MockMvc verificadas para DEF-001 y DEF-002 comprueban adicionalmente que el servicio no sea invocado ante solicitudes inválidas.*

**Figura 12. Código original de la capa de servicios.**

![Código original](evidencia_u3_37_validaciones_codigo_original.png)

**Figura 13. Pruebas parametrizadas de validación.**

![Pruebas de regresión](evidencia_u3_38_pruebas_regresion_validaciones.png)

**Figura 14. Historial de commits del proyecto.**

![Historial de commits](evidencia_u3_36_historial_commits.png)

[Consultar commit de implementación de la suite](https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2/commit/c769d8190e6aa642e3d2312a1276891b536c54fa)

### 10.4. Limitaciones del registro

Los hallazgos fueron identificados mediante revisión comparativa del código y análisis de las pruebas implementadas.

No se dispone de registros históricos de ejecución fallida para los tres hallazgos. Por tanto, no se atribuyen artificialmente resultados RED que no hayan sido documentados.

Las restricciones declarativas del modelo se aplican en la API mediante @Valid. Una invocación directa al servicio podría omitir dichas validaciones, lo que representa un riesgo residual que debe considerarse en futuras mejoras.

---

## 11. Indicadores adicionales de calidad

Con el propósito de complementar los resultados de ejecución, se calcularon indicadores relacionados con el crecimiento de la suite, el cumplimiento de objetivos y la cobertura.

**Tabla 15. Indicadores complementarios de calidad.**

| Indicador | Cálculo | Resultado |
|---|---|---:|
| Tasa de éxito Maven | 55 / 55 × 100 | 100 % |
| Tasa de éxito Postman | 73 / 73 × 100 | 100 % |
| Tasa de fallos Maven | 0 / 55 × 100 | 0 % |
| Cobertura de ramas | 22 / 22 × 100 | 100 % |
| Cobertura de líneas | 96 / 97 × 100 | 98,97 % |
| Cumplimiento de cobertura mínima | 100 / 60 × 100 | 166,67 % |
| Cumplimiento de solicitudes Postman | 30 / 20 × 100 | 150 % |
| Crecimiento de la suite respecto a Unidad 2 | (55 - 15) / 15 × 100 | 266,67 % |
| Validaciones Postman por solicitud | 73 / 30 | 2,43 |

*Nota. Cálculos propios a partir de los resultados registrados en las unidades 2 y 3.*

### 11.1. Crecimiento de la suite de pruebas

La suite evolucionó de 15 pruebas automatizadas en la Unidad 2 a 55 pruebas en la Unidad 3, lo que representa un incremento absoluto de 40 ejecuciones y un crecimiento relativo del 266,67 %.

### 11.2. Cumplimiento de objetivos cuantitativos

**Tabla 16. Evaluación de los criterios cuantitativos.**

| Criterio | Meta | Resultado | Evaluación |
|---|---:|---:|---|
| Controladores evaluados con MockMvc | 2 | 2 | Cumplido |
| Solicitudes Postman | 20 | 30 | Superado |
| Cobertura de servicios | 60 % | 100 % | Superado |
| Ejecución exitosa de CI | Exitosa | Exitosa | Cumplido |
| Pruebas parametrizadas | 2 | Al menos 2 | Cumplido |

*Nota. Elaboración propia con base en los objetivos de la actividad y las evidencias de ejecución.*

### 11.3. Interpretación de los indicadores

Los resultados reflejan un incremento en la amplitud de las verificaciones automatizadas y el cumplimiento de las metas cuantitativas.

No se calcula una tasa de efectividad de detección de defectos, debido a que no se dispone de información sobre defectos escapados a producción. Tampoco se presenta una densidad formal de defectos por líneas de código, al no contar con una medición específica de las líneas de código fuente y un inventario completo de defectos confirmados.

---

## 12. Análisis crítico del proceso

La implementación de la suite de pruebas permitió fortalecer la confiabilidad de las funcionalidades evaluadas y establecer mecanismos de verificación reproducibles.

**Tabla 17. Análisis crítico del proceso de aseguramiento de calidad.**

| Aspecto | Fortaleza | Limitación |
|---|---|---|
| Pruebas unitarias | Aislamiento de reglas de negocio. | No reproducen todas las interacciones reales. |
| MockMvc | Verificación de contratos HTTP y validaciones. | Las dependencias simuladas pueden ocultar defectos de integración. |
| JaCoCo | Identificación de código no ejecutado. | La cobertura no garantiza la calidad de las aserciones. |
| Postman | Evaluación de la API en ejecución. | Los resultados corresponden al entorno local. |
| GitHub Actions | Ejecución automatizada y reproducible. | La colección Postman no forma parte del workflow actual. |
| Git | Trazabilidad de modificaciones. | No todos los hallazgos cuentan con evidencias históricas RED. |
| Validación de datos | Restricciones declarativas en el modelo. | Posibilidad de omitir validaciones mediante llamadas directas al servicio. |

*Nota. Elaboración propia a partir de la evaluación técnica del proceso.*

### 12.1. Riesgos residuales

**Tabla 18. Riesgos residuales y acciones recomendadas.**

| Riesgo | Impacto potencial | Acción recomendada |
|---|---|---|
| Validación insuficiente en servicios | Inconsistencia de datos | Incorporar validaciones defensivas. |
| Ausencia de pruebas exhaustivas de seguridad | Exposición a vulnerabilidades | Implementar pruebas de seguridad. |
| Ausencia de pruebas de concurrencia | Inconsistencia en operaciones simultáneas | Evaluar escenarios concurrentes. |
| Cobertura estructural sin evaluación de mutaciones | Defectos no detectados | Incorporar pruebas de mutación. |
| Ejecución manual de Postman | Regresiones de contrato no detectadas automáticamente | Integrar Newman en GitHub Actions. |
| Ausencia de pruebas formales de rendimiento | Capacidad desconocida bajo carga | Incorporar pruebas de carga y estrés. |

*Nota. Los riesgos corresponden a escenarios potenciales fuera del alcance de las verificaciones realizadas.*

El análisis demuestra que una tasa de éxito del 100 % debe interpretarse dentro del alcance de las pruebas implementadas y no como una garantía absoluta de calidad.

---

## 13. Lecciones aprendidas

### 13.1. Aspectos que funcionaron adecuadamente

- La separación entre controladores y servicios facilitó las pruebas aisladas.
- Mockito permitió simular dependencias y controlar escenarios.
- MockMvc facilitó la evaluación de solicitudes HTTP sin desplegar un servidor completo.
- Las pruebas parametrizadas redujeron la duplicación de código.
- JaCoCo permitió identificar áreas que requerían pruebas adicionales.
- Postman complementó las verificaciones automatizadas mediante solicitudes reales.
- GitHub Actions proporcionó un mecanismo reproducible de integración continua.
- Git permitió conservar la trazabilidad de las modificaciones.

### 13.2. Aspectos por mejorar

- Diseñar pruebas negativas desde las primeras etapas de desarrollo.
- Documentar los defectos inmediatamente después de su detección.
- Conservar evidencias de pruebas fallidas y posteriores correcciones.
- Incorporar pruebas de valores límite y entradas nulas de manera sistemática.
- Validar reglas de negocio en todas las capas correspondientes.
- Automatizar las pruebas de contrato dentro del workflow.
- Complementar la cobertura estructural con pruebas de mutación.

### 13.3. Reflexión técnica

La experiencia permitió comprender que la calidad del software no depende exclusivamente del número de pruebas ni del porcentaje de cobertura alcanzado.

Una estrategia efectiva requiere combinar pruebas funcionales, análisis de riesgos, trazabilidad, automatización y evaluación crítica de los resultados.

La incorporación temprana de estas prácticas facilita la identificación de inconsistencias y reduce el riesgo de regresiones durante la evolución del sistema.

---

## 14. Recomendaciones de mejora

**Tabla 19. Plan de mejora continua.**

| Acción | Prioridad | Indicador propuesto |
|---|---|---|
| Incorporar validaciones defensivas en servicios. | Alta | Rechazo de entradas inválidas mediante pruebas unitarias. |
| Completar pruebas de entradas nulas y longitud máxima. | Alta | Cobertura de los casos límite definidos. |
| Automatizar Postman mediante Newman. | Alta | Ejecución de contratos en cada integración. |
| Establecer protección de la rama main. | Alta | Integraciones sujetas a verificaciones exitosas. |
| Incorporar pruebas de mutación. | Media | Medición del porcentaje de mutantes eliminados. |
| Implementar pruebas de seguridad. | Media | Registro y tratamiento de vulnerabilidades. |
| Incorporar pruebas de rendimiento. | Media | Medición de latencia y capacidad bajo carga. |
| Mantener un registro formal de defectos. | Alta | Trazabilidad entre defecto, prueba y corrección. |

*Nota. Las acciones corresponden a recomendaciones futuras y no se presentan como funcionalidades ya implementadas.*

---

## 15. Conclusiones

1. La implementación de la suite automatizada de BiblioUni permitió ejecutar satisfactoriamente 55 pruebas, sin fallos, errores ni omisiones, alcanzando una tasa de éxito del 100 %.

2. Las 32 nuevas pruebas de API REST mediante MockMvc permitieron evaluar operaciones GET, POST, PUT y DELETE, así como escenarios positivos, negativos y restricciones de entrada.

3. La cobertura del 100 % en la capa de servicios superó en 40 puntos porcentuales el requisito académico mínimo del 60 %. La cobertura global alcanzó el 98 % de instrucciones y el 100 % de ramas.

4. La colección Postman permitió ejecutar 30 solicitudes y 73 validaciones exitosas, superando el requisito mínimo establecido y complementando las pruebas automatizadas de API.

5. La configuración de GitHub Actions permitió automatizar la compilación, ejecución de pruebas, verificación de cobertura y publicación de reportes, fortaleciendo la reproducibilidad del proceso.

6. La revisión comparativa del código permitió identificar deficiencias de validación y establecer su trazabilidad con las restricciones implementadas. Se reconocieron las limitaciones de la evidencia histórica y los riesgos residuales de la capa de servicios.

7. El proceso desarrollado demuestra la importancia de integrar las actividades de aseguramiento de calidad durante el ciclo de vida del software, combinando pruebas automatizadas, documentación, control de versiones y mejora continua.

En conclusión, BiblioUni presenta resultados satisfactorios dentro del alcance funcional evaluado y dispone de una base técnica que facilita futuras ampliaciones de su estrategia de calidad.

---

## 16. Referencias

Apache Software Foundation. (s. f.). *Maven Surefire Plugin*. https://maven.apache.org/surefire/maven-surefire-plugin/

GitHub. (s. f.). *GitHub Actions documentation*. https://docs.github.com/en/actions

International Software Testing Qualifications Board. (2024). *Certified Tester Foundation Level syllabus* (Version 4.0.1). https://istqb.org/

JaCoCo. (s. f.). *JaCoCo Java Code Coverage Library*. https://www.jacoco.org/jacoco/

JUnit Team. (s. f.). *JUnit 5 user guide*. https://junit.org/junit5/docs/current/user-guide/

Mockito. (s. f.). *Mockito framework*. https://site.mockito.org/

Postman. (s. f.). *Postman Learning Center*. https://learning.postman.com/

Spring. (s. f.). *MockMvc*. https://docs.spring.io/spring-framework/reference/testing/mockmvc.html

Uniempresarial. (s. f.). *Pruebas de software. Unidad 3: Implementación de pruebas* [Material académico].

Uniempresarial. (s. f.). *Suite de pruebas completa e informe final de calidad de BiblioUni* [Guía de actividad académica].

Duarte Arias, M. E. (2026). *BiblioUni_Unidad2* [Repositorio de código fuente]. GitHub. https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2

---

**Fin del informe final de calidad — BiblioUni, Unidad 3.**
