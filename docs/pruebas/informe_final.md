# Informe final de calidad y pruebas de software — BiblioUni

**Institución:** Uniempresarial  
**Asignatura:** Pruebas de Software  
**Unidad 3:** Implementación de pruebas  
**Actividad:** Suite de pruebas completa e informe final de calidad de BiblioUni  
**Estudiante:** Manuel Enrique Duarte Arias  
**Docente:** William Arturo Gil Rativa  
**Fecha:** 5 de diciembre de 2026\
**Repositorio:** [BiblioUni_Unidad2](https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2)

---

## Tabla de contenido

1. [Resumen ejecutivo](#1-resumen-ejecutivo)
2. [Objetivos](#2-objetivos)
    - [2.1. Objetivo general](#21-objetivo-general)
    - [2.2. Objetivos específicos](#22-objetivos-específicos)
3. [Alcance de las pruebas](#3-alcance-de-las-pruebas)
    - [3.1. Exclusiones](#31-exclusiones)
4. [Herramientas y metodología](#4-herramientas-y-metodología)
    - [4.1. Metodología aplicada](#41-metodología-aplicada)
    - [4.2. Metodología de captura y reutilización de datos](#42-metodología-de-captura-y-reutilización-de-datos)
    - [4.3. Metodología de verificación de cobertura de endpoints](#43-metodología-de-verificación-de-cobertura-de-endpoints)
5. [Estadísticas de ejecución](#5-estadísticas-de-ejecución)
    - [5.1. Distribución de las pruebas](#51-distribución-de-las-pruebas)
    - [5.2. Tasa de éxito](#52-tasa-de-éxito)
6. [Resultados de las pruebas MockMvc](#6-resultados-de-las-pruebas-mockmvc)
    - [6.1. Validaciones realizadas](#61-validaciones-realizadas)
7. [Cobertura de código con JaCoCo](#7-cobertura-de-código-con-jacoco)
    - [7.1. Cobertura de la capa de servicios](#71-cobertura-de-la-capa-de-servicios)
    - [7.2. Indicadores globales de cobertura](#72-indicadores-globales-de-cobertura)
    - [7.3. Interpretación de los resultados](#73-interpretación-de-los-resultados)
8. [Resultados de Postman](#8-resultados-de-postman)
    - [8.1. Validación de contratos](#81-validación-de-contratos)
    - [8.2. Interpretación](#82-interpretación)
    - [8.3. Ejecución automatizada de la colección mediante Newman](#83-ejecución-automatizada-de-la-colección-mediante-newman)
    - [8.4. Reutilización dinámica de datos y cobertura de endpoints OpenAPI](#84-reutilización-dinámica-de-datos-y-cobertura-de-endpoints-openapi)
9. [Integración continua con GitHub Actions](#9-integración-continua-con-github-actions)
    - [9.1. Artefactos disponibles](#91-artefactos-disponibles)
10. [Registro y trazabilidad de defectos](#10-registro-y-trazabilidad-de-defectos)
    - [10.1. Registro de hallazgos](#101-registro-de-hallazgos)
    - [10.2. Descripción e impacto](#102-descripción-e-impacto)
    - [10.3. Matriz de trazabilidad](#103-matriz-de-trazabilidad)
    - [10.4. Limitaciones del registro](#104-limitaciones-del-registro)
11. [Indicadores adicionales de calidad](#11-indicadores-adicionales-de-calidad)
    - [11.1. Crecimiento de la suite de pruebas](#111-crecimiento-de-la-suite-de-pruebas)
    - [11.2. Cumplimiento de objetivos cuantitativos](#112-cumplimiento-de-objetivos-cuantitativos)
    - [11.3. Interpretación de los indicadores](#113-interpretación-de-los-indicadores)
12. [Análisis crítico del proceso](#12-análisis-crítico-del-proceso)
    - [12.1. Riesgos residuales](#121-riesgos-residuales)
    - [12.2. Análisis de reproducibilidad, trazabilidad y cobertura funcional](#122-análisis-de-reproducibilidad-trazabilidad-y-cobertura-funcional)
    - [12.3. Análisis de la gestión de defectos y configuración](#123-análisis-de-la-gestión-de-defectos-y-configuración)
    - [12.4. Valoración integral de los resultados](#124-valoración-integral-de-los-resultados)
13. [Lecciones aprendidas](#13-lecciones-aprendidas)
    - [13.1. Aspectos que funcionaron adecuadamente](#131-aspectos-que-funcionaron-adecuadamente)
    - [13.2. Aspectos por mejorar](#132-aspectos-por-mejorar)
    - [13.3. Reflexión técnica](#133-reflexión-técnica)
14. [Recomendaciones de mejora](#14-recomendaciones-de-mejora)
    - [14.1. Priorización de las acciones de mejora](#141-priorización-de-las-acciones-de-mejora)
    - [14.2. Seguimiento y evaluación de las mejoras](#142-seguimiento-y-evaluación-de-las-mejoras)
15. [Conclusiones](#15-conclusiones)
16. [Referencias](#16-referencias)

---

## 1. Resumen ejecutivo

El presente informe consolida los resultados del proceso de implementación, automatización y evaluación de las pruebas de software del proyecto BiblioUni, desarrollado como parte de la Unidad 3 de la asignatura Pruebas de Software.

La estrategia de aseguramiento de la calidad comprendió pruebas unitarias, pruebas de API REST, validaciones de contrato, medición de cobertura de código y automatización mediante integración continua.

Se utilizaron JUnit 5, Mockito, MockMvc, Maven, Postman, Newman, JaCoCo, Swagger/OpenAPI y GitHub Actions para evaluar las funcionalidades implementadas en los módulos de materiales, préstamos y multas.

Como actividad complementaria de validación, se ejecutó la colección de Postman mediante Newman 6.2.3, obteniendo resultados consistentes con Postman Runner. Las ejecuciones realizadas mediante Newman permitieron generar y conservar dos reportes estructurados en formato JSON, correspondientes a la colección original y a la colección actualizada con variables dinámicas, favoreciendo la reproducibilidad, la trazabilidad y la conservación de las evidencias de prueba.

Como mejora adicional, se implementó la captura automática del identificador de un material mediante la variable de colección `material_id`, reutilizando el dato obtenido de la respuesta de creación en seis solicitudes dependientes. La colección actualizada se ejecutó satisfactoriamente tanto en Postman Runner como en Newman, conservando las 30 solicitudes y las 73 validaciones originales, sin fallos reportados.

Asimismo, se realizó una comparación automatizada entre las operaciones HTTP documentadas en Swagger/OpenAPI y las solicitudes de la colección Postman, verificando la cobertura de los siete endpoints disponibles, equivalente al 100 % de las operaciones documentadas.

**Tabla 1. Resumen ejecutivo de los resultados de calidad.**

| Indicador | Resultado |
|---|---:|
| Pruebas automatizadas Maven | 55 |
| Pruebas exitosas | 55 |
| Fallos | 0 |
| Errores | 0 |
| Pruebas omitidas | 0 |
| Tasa de éxito de las pruebas Maven | 100 % |
| Solicitudes ejecutadas en Postman | 30 |
| Validaciones exitosas en Postman | 73 |
| Validaciones fallidas en Postman | 0 |
| Tasa de éxito de las validaciones Postman | 100 % |
| Solicitudes ejecutadas mediante Newman | 30 |
| Validaciones exitosas mediante Newman | 73 |
| Validaciones fallidas mediante Newman | 0 |
| Tasa de éxito de las validaciones Newman | 100 % |
| Reportes de ejecución Newman | 2 reportes JSON generados y validados |
| Recursos organizados en Postman | 3 |
| Variables de colección | 2 |
| Variables de captura dinámica | 1 |
| Solicitudes que reutilizan el identificador dinámico | 6 |
| Validaciones exitosas del flujo de reutilización | 16 de 16 |
| Endpoints documentados en Swagger/OpenAPI | 7 |
| Endpoints cubiertos por Postman | 7 |
| Endpoints sin cobertura | 0 |
| Cobertura de endpoints documentados | 100 % |
| Cobertura global de instrucciones | 98 % |
| Cobertura global de ramas | 100 % |
| Cobertura global de líneas | 98,97 % |
| Cobertura de la capa de servicios | 100 % |
| Integración continua | Exitosa |
| Badge de integración continua en README | Implementado |

*Nota. Elaboración propia a partir de los resultados obtenidos mediante Maven, JaCoCo, Postman, Newman, Swagger/OpenAPI y GitHub Actions. Los resultados de Postman y Newman corresponden a ejecuciones de la misma colección en momentos diferentes; por tanto, no representan casos de prueba independientes adicionales. Las 16 validaciones del flujo de reutilización forman parte de las 73 validaciones totales. La cobertura de endpoints representa la proporción de operaciones HTTP documentadas que cuentan con solicitudes de prueba y no equivale a la cobertura estructural del código.*

Los resultados evidencian el cumplimiento del umbral mínimo de cobertura establecido para la capa de servicios y una ejecución satisfactoria de las pruebas implementadas. Asimismo, la ejecución mediante Newman fortalece la reproducibilidad de las validaciones de contrato y proporciona evidencia estructurada de los resultados obtenidos.

La incorporación de variables dinámicas mejora la trazabilidad de los datos entre solicitudes relacionadas y reduce la dependencia de identificadores codificados directamente en las solicitudes posteriores a la creación del material. La comparación con Swagger/OpenAPI permite demostrar que todas las operaciones HTTP documentadas cuentan con al menos una solicitud de prueba asociada.

No obstante, estos resultados no garantizan la ausencia absoluta de defectos fuera del alcance evaluado ni la cobertura de todos los escenarios posibles. Las ejecuciones de Postman Runner y Newman se realizaron en un entorno local y constituyen actividades complementarias a la integración continua implementada mediante GitHub Actions, cuyo alcance comprende la ejecución automatizada de las pruebas Maven y la generación de reportes de cobertura.

---

## 2. Objetivos

Los objetivos del presente informe se fundamentan en los lineamientos académicos establecidos para la Unidad 3 de Pruebas de Software y en los principios de planificación, ejecución y evaluación de pruebas orientadas al aseguramiento de la calidad (International Software Testing Qualifications Board, 2024; Uniempresarial, s. f.-a, s. f.-b).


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

Las pruebas se concentraron en las funcionalidades disponibles en la implementación académica de BiblioUni, considerando la validación de las reglas de negocio, los contratos de la API REST, la cobertura estructural del código, la reutilización de datos entre solicitudes y la automatización del proceso de verificación de calidad.

**Tabla 2. Alcance funcional y técnico de las pruebas.**

| Módulo o componente | Funcionalidades y aspectos evaluados |
|---|---|
| Materiales | Consulta, creación, actualización, eliminación y disponibilidad. |
| Préstamos | Solicitudes de préstamo y validación de condiciones de negocio. |
| Multas | Consulta y cálculo según los escenarios implementados. |
| API REST | Métodos GET, POST, PUT y DELETE, códigos HTTP, estructura JSON, tipos de datos y validación de solicitudes. |
| Servicios | Reglas de negocio, escenarios positivos y negativos, condiciones límite y tratamiento de datos inválidos. |
| Pruebas de contrato | Ejecución de 30 solicitudes y 73 validaciones mediante Postman Runner y Newman en el entorno local. |
| Variables de colección | Configuración de `base_url` y captura automática de `material_id` a partir de la respuesta de creación de un material. |
| Encadenamiento de solicitudes | Reutilización del identificador capturado en seis solicitudes dependientes, con 16 validaciones exitosas en el flujo de creación y reutilización. |
| Cobertura de endpoints | Comparación automatizada entre las operaciones documentadas en Swagger/OpenAPI y las solicitudes de Postman, con una cobertura de 7 de 7 endpoints (100 %). |
| Cobertura de código | Evaluación de instrucciones, ramas, líneas y métodos mediante JaCoCo. |
| Integración continua | Compilación, ejecución de pruebas Maven, verificación de cobertura y generación de reportes mediante GitHub Actions. |
| Visualización del estado de integración continua | Disponibilidad de un badge en el README asociado al workflow de pruebas de la rama `main`. |
| Gestión de evidencias | Conservación de capturas, reportes JSON de Newman, resultados de Postman Runner, evidencia de cobertura de Swagger/OpenAPI e historial de modificaciones en Git. |

*Nota. Elaboración propia con base en las funcionalidades implementadas y las evidencias de ejecución del proyecto. Las 16 validaciones del flujo de creación y reutilización forman parte de las 73 validaciones totales de la colección. La cobertura de endpoints y la cobertura estructural del código corresponden a indicadores diferentes y complementarios.*

El alcance de las pruebas de contrato comprende la totalidad de las operaciones HTTP documentadas en Swagger/OpenAPI para los módulos de materiales, préstamos y multas. La verificación se realizó mediante la comparación de los métodos HTTP y las rutas normalizadas de la colección Postman con la documentación obtenida desde `/v3/api-docs`.

La incorporación de variables de colección permitió establecer dependencias controladas entre solicitudes relacionadas, favoreciendo la consistencia de los datos utilizados durante las pruebas y la reproducibilidad de los escenarios funcionales.

### 3.1. Exclusiones

No se realizaron pruebas exhaustivas de seguridad, concurrencia, carga, estrés, persistencia en bases de datos externas, mutación ni compatibilidad entre navegadores.

La ejecución de las pruebas de contrato mediante Postman Runner y Newman se realizó en el entorno local. La incorporación de Newman al workflow de GitHub Actions no forma parte del alcance implementado durante esta actividad.

Los tiempos de respuesta registrados durante las ejecuciones de Postman y Newman tienen carácter descriptivo y no constituyen resultados de pruebas formales de rendimiento.

La cobertura del 100 % de los endpoints documentados indica que cada operación HTTP identificada en Swagger/OpenAPI cuenta con al menos una solicitud de prueba asociada. Este resultado no implica la evaluación exhaustiva de todas las combinaciones de parámetros, estados, datos de entrada o condiciones de ejecución posibles.

La captura dinámica de `material_id` permite reutilizar el identificador devuelto por la API en las solicitudes posteriores. Sin embargo, el identificador inicial utilizado para crear el material de prueba continúa siendo un dato de prueba predefinido. Por tanto, la estrategia no constituye un mecanismo de generación aleatoria de identificadores ni garantiza el aislamiento de ejecuciones simultáneas.

Estas exclusiones delimitan la interpretación de los resultados y representan oportunidades para futuras iteraciones del proceso de aseguramiento de la calidad.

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
| Apache Maven 3.9.6 | Compilación, ejecución y verificación de pruebas en el entorno local. |
| JaCoCo 0.8.13 | Medición de cobertura de código. |
| Postman | Diseño y ejecución de pruebas funcionales y de contrato de API, gestión de variables de colección y encadenamiento de solicitudes. |
| Newman 6.2.3 | Ejecución automatizada de colecciones Postman desde la línea de comandos y generación de reportes JSON. |
| Node.js 26.14.0 | Entorno de ejecución utilizado para Newman. |
| npm 11.21.3 | Gestor de paquetes utilizado para la instalación de Newman. |
| Swagger/OpenAPI mediante Springdoc 2.8.13 | Generación y consulta de las operaciones HTTP documentadas y establecimiento del conjunto de referencia para verificar la cobertura de endpoints. |
| Windows PowerShell 5.1.26100.9818 | Ejecución de comandos, procesamiento de archivos JSON, comparación automatizada de endpoints y verificación de evidencias. |
| Git | Control de versiones y trazabilidad de cambios. |
| GitHub Actions | Automatización de integración continua, generación de artefactos y publicación del estado del workflow mediante un badge. |
| Visual Studio Code | Desarrollo y documentación. |

*Nota. Elaboración propia a partir de la configuración tecnológica del proyecto, las herramientas utilizadas y las versiones verificadas durante la ejecución local de las pruebas.*

La implementación de las pruebas automatizadas se fundamentó en las capacidades de JUnit 5 para la definición y ejecución de casos de prueba, Mockito para la simulación de dependencias y MockMvc para la evaluación de solicitudes HTTP en aplicaciones Spring (JUnit Team, s. f.; Mockito, s. f.; Spring, s. f.).

La ejecución de las pruebas mediante Maven y la medición de la cobertura de código se apoyaron en las funcionalidades documentadas de Maven Surefire Plugin y JaCoCo, respectivamente (Apache Software Foundation, s. f.; JaCoCo, s. f.).

Las pruebas de contrato se desarrollaron mediante Postman y su ejecución complementaria desde la línea de comandos se realizó con Newman, utilizando Node.js y npm como componentes del entorno de ejecución e instalación (Node.js, s. f.; npm, s. f.; Postman, s. f.-a, s. f.-b, s. f.-c).

La utilización de variables de colección permitió configurar la dirección base de la API mediante `base_url` y almacenar el identificador devuelto por la operación de creación de un material mediante `material_id`. Esta última variable se utilizó para establecer dependencias entre solicitudes relacionadas y verificar la consistencia de los datos durante el flujo de pruebas. La estrategia se fundamentó en las capacidades de Postman para almacenar y reutilizar valores mediante variables de colección (Postman, s. f.-d).

La documentación Swagger/OpenAPI, generada mediante Springdoc 2.8.13 y obtenida a través del endpoint `/v3/api-docs`, se utilizó como fuente de referencia para identificar las operaciones HTTP documentadas. Esta estrategia se fundamentó en la especificación OpenAPI para la descripción de interfaces HTTP y en las capacidades de Springdoc para generar documentación de API en aplicaciones Spring Boot (OpenAPI Initiative, 2026; Springdoc, s. f.).

Mediante Windows PowerShell se procesaron tanto la documentación OpenAPI como el archivo JSON de la colección Postman, normalizando las rutas y comparando los métodos HTTP asociados. El procedimiento aprovechó las capacidades de automatización, procesamiento de objetos y manejo de datos estructurados de PowerShell (Microsoft, 2026).

La automatización del proceso de integración continua se fundamentó en las capacidades de GitHub Actions para configurar workflows de compilación, ejecución de pruebas y conservación de artefactos (GitHub, s. f.).

### 4.1. Metodología aplicada

El proceso comprendió las siguientes etapas:

1. Revisión de las pruebas existentes.
2. Identificación de escenarios funcionales y negativos.
3. Implementación de pruebas unitarias y de API.
4. Ejecución de pruebas mediante Maven.
5. Evaluación de cobertura mediante JaCoCo.
6. Ampliación de escenarios para mejorar la cobertura.
7. Configuración de integración continua mediante GitHub Actions.
8. Implementación y ejecución de pruebas de contrato en Postman.
9. Ejecución complementaria de la colección Postman mediante Newman en el entorno local.
10. Generación y validación del reporte estructurado de resultados en formato JSON.
11. Revisión de hallazgos, trazabilidad de defectos y documentación de resultados.
12. Configuración de la variable de colección `material_id` para almacenar el identificador devuelto por la API.
13. Adaptación de seis solicitudes dependientes para reutilizar el identificador capturado.
14. Reejecución de la colección actualizada mediante Postman Runner y Newman.
15. Verificación del valor capturado y de su utilización efectiva en las rutas y cuerpos de las solicitudes correspondientes.
16. Obtención de las operaciones HTTP documentadas mediante Swagger/OpenAPI.
17. Comparación automatizada de los métodos HTTP y las rutas normalizadas para determinar la cobertura de endpoints.
18. Verificación del badge de integración continua en el archivo README.
19. Consolidación de las evidencias técnicas para la entrega final.

Se utilizaron técnicas de partición de equivalencia, valores límite, pruebas negativas y verificación de reglas de negocio. Adicionalmente, se evaluaron los códigos de estado HTTP, la estructura de las respuestas JSON y los contratos definidos para los servicios REST.

La ejecución complementaria mediante Newman permitió comprobar la reproducibilidad de las pruebas de contrato sin depender de la interfaz gráfica de Postman. Esta actividad se realizó contra el servidor local de BiblioUni, disponible en `http://localhost:8080`, y permitió conservar los resultados en archivos JSON estructurados correspondientes a las diferentes ejecuciones.

### 4.2. Metodología de captura y reutilización de datos

La estrategia de reutilización dinámica se implementó mediante una variable de colección denominada `material_id`, cuyo valor inicial en el archivo de la colección se estableció como una cadena vacía.

Durante la ejecución de la solicitud de creación del material temporal, el script de prueba obtuvo el identificador de la respuesta JSON y lo almacenó mediante la instrucción:

```javascript
pm.collectionVariables.set("material_id", String(j.id));
```

Posteriormente, seis solicitudes reutilizaron la variable `{{material_id}}` en las rutas o cuerpos correspondientes, permitiendo mantener la relación entre el material creado y las operaciones posteriores de validación, actualización, eliminación y consulta.

El flujo incluyó escenarios positivos y negativos, tales como la creación duplicada, la actualización de un título con longitud límite, la inconsistencia entre el identificador de la ruta y el cuerpo de la solicitud, la eliminación del material y la verificación de su inexistencia posterior.

La validación se realizó mediante la inspección del reporte JSON de Newman y la comprobación del valor almacenado en la variable de colección después de ejecutar Postman Runner.

La estrategia permitió verificar la reutilización efectiva del identificador devuelto por la API. No obstante, el identificador inicial de creación corresponde a un dato de prueba predefinido y no a un identificador generado aleatoriamente.

### 4.3. Metodología de verificación de cobertura de endpoints

Para determinar la cobertura de las operaciones HTTP documentadas se aplicó el siguiente procedimiento:

1. Iniciar el servidor local de BiblioUni.
2. Consultar la documentación OpenAPI disponible en `http://localhost:8080/v3/api-docs`.
3. Extraer los métodos HTTP y las rutas documentadas.
4. Leer el archivo `BiblioUni.postman_collection.json`.
5. Extraer los métodos HTTP y las rutas de las solicitudes organizadas por recurso.
6. Eliminar la variable `base_url` y los parámetros de consulta para comparar las rutas base.
7. Normalizar los identificadores numéricos y la variable `material_id` mediante el parámetro de ruta `{id}`.
8. Comparar cada combinación de método HTTP y ruta documentada con las solicitudes de Postman.
9. Contabilizar los endpoints cubiertos y aquellos sin cobertura.
10. Calcular el porcentaje de cobertura y conservar la evidencia del resultado.

La cobertura de endpoints se calculó mediante la siguiente expresión:

**Cobertura de endpoints (%) = (Endpoints cubiertos / Endpoints documentados) × 100**

Aplicando los resultados obtenidos:

**Cobertura de endpoints (%) = (7 / 7) × 100 = 100 %**

Este procedimiento permitió establecer una relación verificable entre las operaciones HTTP documentadas y las solicitudes incluidas en la colección de pruebas.

La cobertura de endpoints se interpretó como un indicador de alcance funcional de las pruebas de API y no como una medida equivalente a la cobertura estructural del código proporcionada por JaCoCo.

La automatización mediante GitHub Actions y la ejecución local mediante Newman constituyen mecanismos complementarios de aseguramiento de la calidad. En el alcance actual, Newman y la comparación automatizada de endpoints mediante PowerShell no forman parte del workflow de integración continua.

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
| MaterialControllerTest | 3 | Prueba directa de controlador |
| MaterialControllerApiTest | 16 | API REST con MockMvc |
| PrestamoControllerApiTest | 16 | API REST con MockMvc |
| Total | 55 | Suite automatizada |

*Nota. La clasificación distingue las pruebas unitarias de servicios, las pruebas directas del controlador y las pruebas de API REST mediante MockMvc, de acuerdo con la implementación de cada clase.*

De las 55 ejecuciones automatizadas, 20 corresponden a pruebas unitarias de servicios (36,36 %), 3 a pruebas directas del controlador (5,45 %) y 32 a pruebas de API REST mediante MockMvc (58,18 %). Los porcentajes pueden presentar una diferencia de 0,01 puntos porcentuales por efecto del redondeo.

Las pruebas de MaterialControllerTest invocan directamente los métodos del controlador sin utilizar MockMvc. Dos emplean una instancia real de MaterialService y una utiliza Mockito para simular el servicio y verificar su interacción. Por esta razón, se clasifican separadamente de las pruebas unitarias de servicios y de las pruebas de API REST que verifican el comportamiento de la capa web.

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

La organización de las pruebas se realizó mediante seis grupos anidados con la anotación @Nested: cuatro en MaterialControllerApiTest y dos en PrestamoControllerApiTest. Adicionalmente, se implementaron cinco métodos con @ParameterizedTest, distribuidos en dos métodos para materiales y tres para préstamos. Esta estructura facilita la organización, legibilidad, reutilización y mantenimiento de los escenarios de prueba.

La validación declarativa de las solicitudes se implementó mediante tres usos de @Valid en los controladores: dos en MaterialController y uno en PrestamoController. Las restricciones identificadas incluyen dos anotaciones @NotNull, dos @Positive, una @NotBlank y una @Size con una longitud máxima de 200 caracteres. Estas validaciones contribuyen a verificar la aceptación y el rechazo de datos de entrada según las reglas implementadas en la API.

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
Las secciones 8.1, 8.2 y 8.3, junto con los resultados iniciales presentados en esta sección, documentan las ejecuciones realizadas antes de incorporar la reutilización dinámica de identificadores. Estos resultados se conservan como evidencia histórica del proceso de mejora. La sección 8.4 presenta los resultados de la colección actualizada.
Se implementó una colección denominada BiblioUni API - Unidad 3, organizada por recursos y configurada mediante la variable `base_url`.

**URL base:**

```text
http://localhost:8080
```

La aplicación se inició mediante:

```bash
mvn spring-boot:run
```

La versión actualizada de la colección exportada se encuentra disponible en el siguiente enlace. Las capturas y los resultados históricos de esta sección corresponden a la versión anterior a la incorporación de variables dinámicas:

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

### 8.3. Ejecución automatizada de la colección mediante Newman

Como actividad complementaria de aseguramiento de la calidad, el 5 de diciembre de 2026 se realizó una nueva ejecución de la colección BiblioUni API - Unidad 3 mediante Newman 6.2.3, herramienta que permite ejecutar colecciones Postman desde la línea de comandos y generar reportes estructurados de resultados.

El propósito de esta actividad fue verificar la reproducibilidad de las pruebas de contrato, reducir la dependencia de la interfaz gráfica de Postman y fortalecer la trazabilidad de las evidencias técnicas.

#### 8.3.1. Procedimiento de ejecución

Para la ejecución se utilizaron Node.js 26.14.0, npm 11.21.3 y Newman 6.2.3.

La instalación de Newman se realizó mediante el siguiente comando en Windows PowerShell:

```powershell
npm.cmd install -g newman
```

Posteriormente, se verificó la versión instalada:

```powershell
newman.cmd --version
```

Se inició el servidor local de BiblioUni mediante Maven:

```powershell
mvn spring-boot:run
```

Con el servidor disponible en `http://localhost:8080`, se ejecutó la colección desde una segunda terminal mediante el siguiente comando:

```powershell
newman.cmd run "docs/pruebas/BiblioUni.postman_collection.json" -r cli,json --reporter-json-export "docs/pruebas/reporte_postman_newman.json"
```

El comando permitió visualizar los resultados en la terminal y generar simultáneamente un reporte estructurado en formato JSON.

**Precaución para futuras ejecuciones:** el comando anterior se conserva como documentación del procedimiento histórico. La colección disponible actualmente incorpora las mejoras descritas en la sección 8.4. Para reproducir las pruebas con la versión actual, se recomienda utilizar un nombre de reporte diferente, evitando sobrescribir los archivos históricos conservados como evidencia.

#### 8.3.2. Resultados obtenidos

**Tabla 11A. Resultados de ejecución automatizada mediante Newman.**

| Indicador | Resultado |
|---|---:|
| Versión de Newman | 6.2.3 |
| Iteraciones ejecutadas | 1 |
| Solicitudes ejecutadas | 30 |
| Scripts de pruebas ejecutados | 30 |
| Validaciones ejecutadas | 73 |
| Validaciones exitosas | 73 |
| Validaciones fallidas | 0 |
| Validaciones pendientes | 0 |
| Tasa de éxito | 100 % |
| Duración total aproximada | 3 segundos |
| Tiempo promedio de respuesta | 33 ms |
| Tiempo mínimo de respuesta | 4 ms |
| Tiempo máximo de respuesta | 543 ms |
| Tamaño actual del reporte JSON conservado | 239.487 bytes |

*Nota. Elaboración propia a partir de los resultados obtenidos mediante Newman 6.2.3 y la verificación del archivo JSON generado durante la ejecución local.*

**Figura 9A. Resultados de la ejecución automatizada de pruebas de contrato mediante Newman.**

![Resultados de ejecución Newman](evidencia_u3_newman_resultados.png)

*Nota. Captura propia de la terminal de Visual Studio Code. Se evidencia la ejecución de 30 solicitudes y 73 validaciones, sin fallos.*

#### 8.3.3. Reporte estructurado de resultados

El archivo generado mediante Newman se encuentra disponible en el siguiente enlace:

[Consultar reporte JSON de ejecución Newman](reporte_postman_newman.json)

El reporte contiene información estructurada sobre las solicitudes ejecutadas, respuestas HTTP, scripts de pruebas, validaciones, estadísticas y resultados de ejecución.

La integridad del archivo fue comprobada mediante PowerShell:

```powershell
$reporte = Get-Content .\docs\pruebas\reporte_postman_newman.json -Raw | ConvertFrom-Json
$reporte.run.stats | ConvertTo-Json -Depth 5
```

La revisión confirmó que el archivo JSON es válido y que contiene 30 solicitudes y 73 validaciones ejecutadas, sin fallos ni elementos pendientes.


Adicionalmente, se efectuó una revisión preventiva del contenido del reporte JSON para identificar posibles credenciales, contraseñas, tokens, cookies y datos personales o confidenciales.

**Tabla 11B. Resultados de la revisión preventiva de información sensible del reporte JSON.**

| Elemento evaluado | Resultado de la revisión | Estado |
|---|---|---|
| Credenciales y contraseñas | No identificadas durante la revisión. | Conforme |
| Tokens de acceso | No identificados durante la revisión. | Conforme |
| Cookies | 30 registros vacíos. | Conforme |
| Dirección del servidor | Todas las solicitudes se dirigieron a localhost. | Conforme |
| Cuerpos de las solicitudes | Datos ficticios utilizados para las pruebas. | Conforme |
| Respuestas HTTP | 30 respuestas revisadas. | Conforme |
| Datos personales o confidenciales | No identificados en las solicitudes y respuestas revisadas. | Conforme |
| Información de materiales, préstamos y multas | Datos simulados de carácter académico. | Conforme |
| Mensajes de error | Información técnica y genérica de la aplicación. | Conforme |

*Nota. Elaboración propia a partir de la inspección del archivo reporte_postman_newman.json mediante PowerShell, incluyendo la decodificación de los cuerpos de las respuestas HTTP.*

Los resultados de la revisión preventiva no evidenciaron información sensible que impidiera la incorporación del reporte JSON al repositorio académico de GitHub.

Esta revisión no constituye una auditoría exhaustiva de seguridad. Se recomienda mantener controles de inspección y sanitización de los reportes antes de su publicación en futuras ejecuciones.


#### 8.3.4. Comparación entre Postman Runner y Newman

**Tabla 11C. Comparación de resultados de las ejecuciones de pruebas de contrato.**

| Indicador | Postman Runner | Newman |
|---|---:|---:|
| Iteraciones | 1 | 1 |
| Solicitudes ejecutadas | 30 | 30 |
| Validaciones exitosas | 73 | 73 |
| Validaciones fallidas | 0 | 0 |
| Tasa de éxito | 100 % | 100 % |
| Duración total aproximada | 4,159 s | 3 s |
| Tiempo promedio de respuesta | 47 ms | 33 ms |
| Entorno de ejecución | Local | Local |
| Modalidad de ejecución | Interfaz gráfica | Línea de comandos |

*Nota. Elaboración propia a partir de dos ejecuciones separadas de la misma versión histórica de la colección de pruebas. Los resultados no deben sumarse como casos de prueba diferentes ni interpretarse como conjuntos independientes de escenarios funcionales.*

#### 8.3.5. Interpretación técnica

La coincidencia de los resultados obtenidos mediante Postman Runner y Newman evidencia la reproducibilidad de las validaciones de contrato en las condiciones locales evaluadas.

Las respuestas HTTP correspondientes a escenarios negativos, incluidos los códigos de estado 400, fueron evaluadas de acuerdo con los resultados esperados definidos en la colección. Por tanto, dichas respuestas no representan fallos cuando cumplen las validaciones establecidas.

La generación del reporte JSON fortalece la trazabilidad, auditabilidad y conservación de las evidencias, facilitando futuras revisiones y ejecuciones de regresión.

Las diferencias observadas en los tiempos de respuesta corresponden a mediciones realizadas en ejecuciones locales distintas. No constituyen evidencia suficiente para establecer mejoras de rendimiento ni conclusiones sobre capacidad, concurrencia o escalabilidad.

Finalmente, la ejecución mediante Newman representa una ampliación de la automatización local de las pruebas de contrato. Su incorporación al flujo de integración continua de GitHub Actions se mantiene como una oportunidad de mejora futura.

### 8.4. Reutilización dinámica de datos y cobertura de endpoints OpenAPI

Como parte del proceso de mejora continua de la suite de pruebas, el 5 de diciembre de 2026 se implementó una estrategia de captura y reutilización dinámica de datos mediante variables de colección en Postman. Adicionalmente, se verificó la cobertura de las operaciones HTTP documentadas en Swagger/OpenAPI.

Estas actividades tuvieron como propósito fortalecer la trazabilidad entre solicitudes relacionadas, comprobar la consistencia de los datos utilizados durante las pruebas y demostrar la cobertura funcional de las operaciones documentadas de la API REST.

#### 8.4.1. Configuración de las variables de colección

La colección BiblioUni API - Unidad 3 se configuró mediante dos variables de alcance de colección.

**Tabla 11D. Configuración de variables de la colección Postman.**

| Variable | Valor inicial | Finalidad |
|---|---|---|
| `base_url` | `http://localhost:8080` | Centralizar la dirección base de la API REST. |
| `material_id` | Cadena vacía | Almacenar dinámicamente el identificador devuelto por la API durante la creación del material temporal. |

*Nota. Elaboración propia a partir de la configuración del archivo BiblioUni.postman_collection.json. El valor inicial vacío de material_id permite comprobar que el identificador se obtiene durante la ejecución de la colección.*

**Figura 9B. Configuración de las variables de colección antes de la ejecución.**

![Configuración de variables de colección](evidencia_u3_postman_variables_coleccion.png)

*Nota. Captura propia de Postman. Se observa la configuración de base_url y el valor inicialmente vacío de material_id.*

#### 8.4.2. Captura y reutilización dinámica del identificador

Durante la ejecución de la solicitud de creación del material temporal, el script de prueba obtuvo el identificador de la respuesta JSON y lo almacenó mediante la siguiente instrucción:

```javascript
pm.collectionVariables.set("material_id", String(j.id));
```

La variable permitió reutilizar el identificador obtenido en seis solicitudes dependientes, evitando repetir directamente el identificador del material creado en las rutas y cuerpos correspondientes.

**Tabla 11E. Trazabilidad del flujo de creación y reutilización dinámica del identificador.**

| Solicitud | Método HTTP | Uso del identificador | Estado HTTP esperado y obtenido | Validaciones exitosas |
|---|---|---|---:|---:|
| Crear material temporal | POST | Captura de material_id desde la respuesta JSON. | 201 | 3 de 3 |
| Crear duplicado | POST | Reutilización de material_id en el cuerpo. | 409 | 2 de 2 |
| Actualizar título de 200 caracteres | PUT | Reutilización de material_id en la ruta y el cuerpo. | 200 | 3 de 3 |
| ID distinto en ruta y cuerpo | PUT | Reutilización de material_id en la ruta y uso de un identificador diferente en el cuerpo. | 400 | 2 de 2 |
| Eliminar temporal | DELETE | Reutilización de material_id en la ruta. | 204 | 2 de 2 |
| Verificar eliminación | GET | Reutilización de material_id en la ruta. | 404 | 2 de 2 |
| Eliminar inexistente | DELETE | Reutilización de material_id en la ruta. | 404 | 2 de 2 |
| **Total** | — | **Una solicitud de captura y seis solicitudes dependientes.** | — | **16 de 16** |

*Nota. Elaboración propia a partir de la inspección de las solicitudes y respuestas registradas en el reporte JSON de Newman correspondiente a la colección actualizada. Las 16 validaciones forman parte de las 73 validaciones totales de la colección.*

La inspección del reporte de ejecución permitió comprobar que el identificador capturado correspondió al valor 9001 y que este fue utilizado efectivamente en las solicitudes dependientes.

La respuesta HTTP 400 obtenida en el escenario de inconsistencia entre el identificador de la ruta y el cuerpo confirmó el comportamiento esperado ante una solicitud inválida. De igual manera, los códigos 409 y 404 correspondieron a escenarios negativos previamente definidos y no representaron fallos de ejecución.

#### 8.4.3. Resultados de la ejecución actualizada mediante Newman

Una vez incorporadas las variables dinámicas, se ejecutó nuevamente la colección mediante Newman 6.2.3.

Con el servidor local disponible, se utilizó el siguiente comando:

```powershell
newman.cmd run "docs/pruebas/BiblioUni.postman_collection.json" -r cli,json --reporter-json-export "docs/pruebas/reporte_postman_newman_variables_dinamicas.json"
```

Se utilizó un nombre diferente para el reporte JSON con el propósito de conservar los resultados de la ejecución anterior y garantizar la trazabilidad del proceso de mejora.

**Tabla 11F. Resultados de Newman después de implementar las variables dinámicas.**

| Indicador | Resultado |
|---|---:|
| Versión de Newman | 6.2.3 |
| Iteraciones ejecutadas | 1 |
| Solicitudes ejecutadas | 30 |
| Scripts de pruebas ejecutados | 30 |
| Validaciones ejecutadas | 73 |
| Validaciones exitosas | 73 |
| Validaciones fallidas | 0 |
| Validaciones pendientes | 0 |
| Fallos de ejecución registrados | 0 |
| Tasa de éxito | 100 % |
| Solicitudes dependientes del identificador capturado | 6 |
| Validaciones exitosas del flujo de captura y reutilización | 16 de 16 |
| Duración total aproximada | 3,1 segundos |
| Tiempo promedio de respuesta | 33 ms |
| Tiempo mínimo de respuesta | 3 ms |
| Tiempo máximo de respuesta | 560 ms |
| Tamaño del reporte JSON | 231.344 bytes |

*Nota. Elaboración propia a partir de los resultados de Newman y de la inspección del reporte JSON generado el 5 de diciembre de 2026.*

**Figura 9C. Ejecución exitosa de Newman con variables dinámicas.**

![Resultados Newman con variables dinámicas](evidencia_u3_newman_variables_dinamicas.png)

*Nota. Captura propia de la terminal de Visual Studio Code. Se evidencia la ejecución de 30 solicitudes y 73 validaciones sin fallos.*

El reporte estructurado de esta ejecución se encuentra disponible en:

[Consultar reporte JSON de Newman con variables dinámicas](reporte_postman_newman_variables_dinamicas.json)

La integridad estructural del archivo se verificó mediante PowerShell:

```powershell
$reporte = Get-Content ".\docs\pruebas\reporte_postman_newman_variables_dinamicas.json" -Raw | ConvertFrom-Json

$reporte.run.stats | ConvertTo-Json -Depth 5
```

La revisión confirmó que el archivo JSON podía procesarse correctamente y contenía los resultados de las 30 solicitudes y las 73 validaciones ejecutadas, sin fallos ni elementos pendientes.

**Revisión preventiva de información sensible del reporte actualizado**

Antes de incorporar el nuevo reporte JSON al repositorio académico, se realizó una revisión preventiva de su contenido mediante PowerShell, con el propósito de identificar posibles credenciales, contraseñas, tokens, cookies, encabezados de autenticación, datos personales e información confidencial.

La revisión comprendió la validación estructural del archivo, la búsqueda de palabras clave relacionadas con información sensible, la inspección de encabezados HTTP, la verificación de las direcciones de las solicitudes y el análisis de los cuerpos de las solicitudes y respuestas.

**Tabla 11G. Resultados de la revisión preventiva de información sensible del reporte Newman con variables dinámicas.**

| Elemento evaluado | Resultado de la revisión | Estado |
|---|---|---|
| Integridad estructural del archivo JSON | Archivo procesado correctamente mediante PowerShell. | Conforme |
| Tamaño del archivo | 231.344 bytes. | Conforme |
| Registros de ejecución | 30 solicitudes y 73 validaciones, sin fallos registrados. | Conforme |
| Contraseñas y credenciales | No se identificaron coincidencias con las palabras clave evaluadas. | Conforme |
| Tokens y claves privadas | No identificados mediante la búsqueda preventiva. | Conforme |
| Cookies | 30 registros vacíos y 0 registros con contenido. | Conforme |
| Encabezados sensibles de autenticación | 0 encabezados identificados entre los evaluados. | Conforme |
| Dirección del servidor | 30 solicitudes dirigidas a http://localhost:8080. | Conforme |
| Solicitudes a servidores externos | 0 solicitudes registradas. | Conforme |
| Cuerpos de las solicitudes | 17 solicitudes con contenido y 13 sin contenido. | Conforme |
| Contenido de las solicitudes | Identificadores, títulos y valores ficticios utilizados en los escenarios de prueba. | Conforme |
| Respuestas HTTP | 30 respuestas inspeccionadas. | Conforme |
| Cuerpos de las respuestas | 23 respuestas con contenido y 7 sin contenido. | Conforme |
| Datos personales o confidenciales | No identificados en los cuerpos de las solicitudes y respuestas revisadas. | Conforme |
| Información de materiales, préstamos y multas | Datos simulados de carácter académico. | Conforme |
| Mensajes de error | Información técnica y genérica correspondiente a los escenarios evaluados. | Conforme |

*Nota. Elaboración propia a partir de la inspección del archivo reporte_postman_newman_variables_dinamicas.json mediante PowerShell. La revisión incluyó la decodificación de los cuerpos de las respuestas HTTP almacenados como arreglos de bytes.*

Los resultados de la revisión preventiva no evidenciaron información sensible que impidiera la incorporación del reporte actualizado al repositorio académico de GitHub, dentro del alcance de las comprobaciones realizadas.

La revisión también permitió confirmar que las solicitudes dependientes utilizaron los identificadores esperados y que las respuestas HTTP correspondieron a los escenarios positivos y negativos definidos en la colección.

Esta actividad fortalece la trazabilidad de las evidencias y promueve buenas prácticas de protección de la información durante la publicación de artefactos de prueba.

No obstante, la inspección realizada no constituye una auditoría exhaustiva de seguridad ni garantiza la ausencia absoluta de información sensible. Se recomienda mantener procedimientos de revisión y sanitización de los reportes antes de su publicación en futuras ejecuciones.

#### 8.4.4. Resultados de la ejecución actualizada mediante Postman Runner

La colección actualizada se importó nuevamente en Postman para verificar su comportamiento mediante la interfaz gráfica de Collection Runner.

Antes de la ejecución se reinició el servidor local para restablecer el estado inicial de los datos de prueba. Posteriormente, se ejecutaron las 30 solicitudes en una iteración.

**Tabla 11H. Comparación de resultados de la colección actualizada.**

| Indicador | Postman Runner | Newman |
|---|---:|---:|
| Iteraciones | 1 | 1 |
| Solicitudes ejecutadas | 30 | 30 |
| Validaciones exitosas | 73 | 73 |
| Validaciones fallidas | 0 | 0 |
| Tasa de éxito | 100 % | 100 % |
| Duración total aproximada | 3,871 s | 3,1 s |
| Tiempo promedio de respuesta | 36 ms | 33 ms |
| Entorno de ejecución | Local | Local |
| Modalidad de ejecución | Interfaz gráfica | Línea de comandos |

*Nota. Elaboración propia a partir de las ejecuciones de la colección actualizada mediante Postman Runner y Newman. Las validaciones corresponden a la misma colección y no deben contabilizarse como casos de prueba independientes adicionales.*

**Figura 9D. Resultados exitosos de Postman Runner con variables dinámicas.**

![Resultados Postman Runner con variables dinámicas](evidencia_u3_postman_variables_dinamicas.png)

*Nota. Captura propia de Postman Collection Runner. Se observan las 73 validaciones ejecutadas satisfactoriamente.*

Después de finalizar la ejecución, se comprobó que la variable material_id había almacenado automáticamente el identificador 9001, correspondiente al material temporal creado durante las pruebas.

**Figura 9E. Identificador capturado automáticamente durante la ejecución de Postman.**

![Identificador capturado automáticamente](evidencia_u3_postman_variable_id_capturado.png)

*Nota. Captura propia de Postman. Se evidencia el valor 9001 almacenado en la variable material_id después de la ejecución de la colección.*

Los resultados confirmaron que la incorporación de variables dinámicas no introdujo regresiones detectables en las validaciones definidas y que el flujo de pruebas pudo ejecutarse satisfactoriamente mediante ambas herramientas.

#### 8.4.5. Cobertura de endpoints documentados en Swagger/OpenAPI

Para determinar el alcance funcional de las pruebas de contrato, se consultó la documentación OpenAPI generada por la aplicación mediante la dirección:

```text
http://localhost:8080/v3/api-docs
```

Mediante PowerShell se extrajeron las operaciones HTTP documentadas y se compararon con los métodos y las rutas normalizadas de las solicitudes contenidas en la colección Postman.

La normalización permitió establecer equivalencias entre las rutas que contienen identificadores numéricos o variables de colección y las rutas parametrizadas documentadas mediante OpenAPI.

**Tabla 11I. Matriz de cobertura de endpoints documentados en Swagger/OpenAPI.**

| Método HTTP | Endpoint documentado | Solicitudes Postman asociadas | Estado |
|---|---|---:|---|
| GET | `/api/materiales` | 1 | Cubierto |
| GET | `/api/materiales/{id}` | 4 | Cubierto |
| POST | `/api/materiales` | 8 | Cubierto |
| PUT | `/api/materiales/{id}` | 3 | Cubierto |
| DELETE | `/api/materiales/{id}` | 2 | Cubierto |
| POST | `/api/prestamos` | 6 | Cubierto |
| GET | `/api/prestamos/multa` | 6 | Cubierto |
| **Total** | **7 operaciones HTTP** | **30** | **100 % de cobertura** |

*Nota. Elaboración propia a partir de la comparación automatizada mediante PowerShell entre la documentación OpenAPI y el archivo BiblioUni.postman_collection.json. Cada endpoint se identificó mediante la combinación del método HTTP y la ruta documentada.*

La cobertura se calculó mediante la siguiente expresión:

**Cobertura de endpoints (%) = (Endpoints cubiertos / Endpoints documentados) × 100**

**Cobertura de endpoints (%) = (7 / 7) × 100 = 100 %**

**Tabla 11J. Indicadores de cobertura de endpoints.**

| Indicador | Resultado |
|---|---:|
| Endpoints documentados | 7 |
| Endpoints cubiertos | 7 |
| Endpoints sin cobertura | 0 |
| Solicitudes Postman asociadas | 30 |
| Cobertura de endpoints documentados | 100 % |

*Nota. Elaboración propia a partir de los resultados de la comparación automatizada entre Swagger/OpenAPI y Postman.*

**Figura 9F. Verificación automatizada de la cobertura de endpoints documentados.**

![Cobertura de endpoints Swagger OpenAPI](evidencia_u3_cobertura_endpoints_swagger.png)

*Nota. Captura propia de PowerShell. Se evidencia que los siete endpoints documentados cuentan con solicitudes de prueba asociadas, alcanzando una cobertura del 100 %.*

La comparación permitió comprobar que ninguna de las operaciones HTTP documentadas quedó sin una solicitud de prueba asociada dentro de la colección.

#### 8.4.6. Interpretación técnica y limitaciones

La implementación de variables dinámicas fortaleció la trazabilidad de los datos utilizados en las pruebas de contrato y permitió establecer un flujo de solicitudes relacionadas con la creación, actualización, eliminación y verificación de un material temporal.

La ejecución satisfactoria de las 73 validaciones mediante Postman Runner y Newman evidencia que las modificaciones realizadas en la colección conservaron el comportamiento esperado de los escenarios evaluados.

La cobertura del 100 % de los endpoints documentados constituye un indicador complementario a la cobertura estructural de código obtenida mediante JaCoCo. Mientras que la cobertura de endpoints permite identificar las operaciones HTTP que cuentan con solicitudes de prueba asociadas, JaCoCo evalúa la ejecución de instrucciones, ramas, líneas y métodos del código fuente.

No obstante, se identificaron las siguientes limitaciones:

- La cobertura de endpoints no garantiza la evaluación exhaustiva de todas las combinaciones de datos, parámetros y estados posibles.
- El identificador inicial del material temporal continúa siendo un dato de prueba predefinido.
- La reutilización dinámica del identificador establece dependencias entre solicitudes, por lo que el orden de ejecución debe conservarse.
- La estrategia no garantiza el aislamiento de ejecuciones simultáneas ni la ausencia de conflictos entre diferentes sesiones de prueba.
- Las ejecuciones de Postman Runner y Newman se realizaron en un entorno local.
- Los tiempos de respuesta registrados no constituyen pruebas formales de rendimiento.
- Newman y la comparación automatizada de endpoints no forman parte del workflow actual de GitHub Actions.

En conjunto, los resultados permiten demostrar la cobertura de las operaciones HTTP documentadas, la reutilización efectiva de datos entre solicitudes, la reproducibilidad de las validaciones de contrato y la disponibilidad de evidencias estructuradas para futuras revisiones del proyecto.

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

Durante la revisión técnica del código se identificaron deficiencias relacionadas con la validación de los datos de entrada del módulo de materiales. Adicionalmente, durante la ejecución complementaria de las pruebas mediante Newman se identificó un defecto de configuración que impedía el inicio de la aplicación.

La implementación original del método crearMaterial verificaba que el objeto no fuera nulo y que no existiera un identificador duplicado. Sin embargo, no comprobaba todas las restricciones de los atributos individuales.

La revisión comparativa del código fuente, el historial de modificaciones y las evidencias de ejecución se realizó utilizando el repositorio del proyecto BiblioUni como fuente primaria de información técnica (Duarte Arias, 2026).

### 10.1. Registro de hallazgos

**Tabla 13. Registro de defectos y deficiencias de validación y configuración.**

| ID | Descripción | Severidad propuesta | Estado |
|---|---|---|---|
| DEF-001 | Ausencia de validación de identificadores nulos, negativos o iguales a cero. | Alta | Corregido en la API; pendiente de validación directa en servicios. |
| DEF-002 | Ausencia de validación de títulos nulos, vacíos o compuestos por espacios. | Media | Corregido en la API; pendiente de validación directa en servicios. |
| DEF-003 | Ausencia de una restricción de longitud máxima para el título. | Media | Corregido y verificado mediante pruebas de valores límite de 200 y 201 caracteres en los escenarios evaluados con Newman. |
| DEF-004 | Presencia de una línea vacía antes de la declaración XML del archivo pom.xml, impidiendo su procesamiento por Maven. | Alta | Corregido y verificado mediante el inicio exitoso del servidor y la ejecución de Newman. |

*Nota. Los hallazgos DEF-001, DEF-002 y DEF-003 se sustentan en la comparación del código original con las modificaciones del commit c769d81. El hallazgo DEF-004 se identificó durante la validación local del 5 de diciembre de 2026. La severidad corresponde a una valoración técnica del impacto observado o potencial.*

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


La revisión individual del reporte JSON generado mediante Newman permitió confirmar la longitud real de los títulos enviados, los códigos HTTP recibidos y el resultado de las validaciones de contrato.

**Tabla 13A. Verificación de valores límite asociados al defecto DEF-003.**

| Escenario | Método HTTP | Longitud real del título | Estado HTTP esperado | Estado HTTP obtenido | Validaciones exitosas | Validaciones fallidas | Resultado |
|---|---|---:|---:|---:|---:|---:|---|
| Título superior al límite permitido | POST | 201 | 400 | 400 | 2 | 0 | Exitoso |
| Actualización con título en el límite permitido | PUT | 200 | 200 | 200 | 3 | 0 | Exitoso |
| **Total** | — | — | — | — | **5** | **0** | **100 % de éxito** |

*Nota. Elaboración propia a partir de la revisión individual del archivo reporte_postman_newman.json. No se registraron validaciones fallidas ni omitidas en los escenarios evaluados.*

Para el título de 201 caracteres se verificaron el código HTTP 400 y el contrato de error JSON. Para el título de 200 caracteres se verificaron el código HTTP 200, el Content-Type JSON y el contrato JSON con los datos correspondientes.

Los resultados confirman el comportamiento esperado de la restricción de longitud máxima en los escenarios evaluados, aplicando la técnica de análisis de valores límite.

No obstante, debido a que los escenarios utilizan métodos HTTP diferentes, estos resultados no representan una evaluación exhaustiva de ambos valores límite en cada operación de creación y actualización.

**Estado final:** corregido y verificado en los escenarios evaluados.

**Evidencia técnica:** [Reporte JSON de ejecución Newman](reporte_postman_newman.json).


#### DEF-004. Error de configuración XML del archivo pom.xml

**Fecha de detección:** 5 de diciembre de 2026.

**Componente afectado:** archivo pom.xml.

**Descripción del defecto:**

Durante la preparación del entorno local para ejecutar las pruebas de contrato mediante Newman, se intentó iniciar la aplicación utilizando el comando:

```powershell
mvn spring-boot:run
```

Maven informó un error fatal de procesamiento del archivo de configuración del proyecto:

```text
Non-parseable POM
processing instruction can not have PITarget with reserved xml name
line 2, column 7
```

**Resultado esperado:**

Maven debía procesar correctamente el archivo pom.xml, resolver la configuración del proyecto e iniciar el servidor de aplicaciones.

**Resultado obtenido antes de la corrección:**

Maven no pudo interpretar el archivo pom.xml, lo que impidió el inicio del servidor BiblioUni y la ejecución de las pruebas de contrato contra la API REST.

**Análisis de causa raíz:**

Mediante la inspección de las primeras líneas del archivo se identificó una línea vacía antes de la declaración XML. Esta declaración debe ubicarse al comienzo del documento.

**Impacto:**

- Imposibilidad de procesar la configuración del proyecto mediante Maven.
- Interrupción del inicio del servidor local.
- Bloqueo temporal de la ejecución de las pruebas de contrato.
- Riesgo de fallos en procesos automatizados que utilicen el archivo afectado.

**Severidad propuesta:** Alta, debido a que el defecto impedía la ejecución de la aplicación.

**Corrección implementada:**

Se eliminó exclusivamente la línea vacía ubicada antes de la declaración XML, conservando las dependencias, los complementos y las configuraciones existentes.

La modificación fue verificada mediante:

```powershell
git diff -- pom.xml
```

El resultado confirmó que la única modificación correspondía a la eliminación de la primera línea vacía.

**Verificación posterior a la corrección:**

- Procesamiento exitoso del archivo pom.xml.
- Inicio correcto del servidor BiblioUni.
- Disponibilidad de la aplicación en el puerto 8080.
- Ejecución exitosa de las 30 solicitudes mediante Newman.
- Cumplimiento de las 73 validaciones de contrato.
- Ausencia de fallos durante la ejecución de Newman.

**Estado:** Corregido y verificado en el entorno local.

**Evidencia de verificación:**

- [Resultados de ejecución mediante Newman](evidencia_u3_newman_resultados.png).
- [Reporte estructurado de resultados JSON](reporte_postman_newman.json).

### 10.3. Matriz de trazabilidad

**Tabla 14. Relación entre hallazgos, correcciones y pruebas.**

| ID | Corrección | Verificación | Resultado |
|---|---|---|---|
| DEF-001 | @NotNull y @Positive | rechazarIdentificadoresInvalidos() | HTTP 400 para 0, -1 y -100. |
| DEF-002 | @NotBlank | rechazarTitulosInvalidos() | HTTP 400 para títulos vacíos y espacios. |
| DEF-003 | @Size(max = 200) | Validación declarativa del modelo y pruebas de valores límite mediante Newman: POST con 201 caracteres y PUT con 200 caracteres. | Corregido y verificado en los escenarios evaluados: HTTP 400 y HTTP 200, respectivamente, con 5 validaciones exitosas y 0 fallidas. |
| DEF-004 | Eliminación de la línea vacía inicial del archivo pom.xml. | git diff, mvn spring-boot:run y ejecución de Newman. | Servidor iniciado correctamente; 30 solicitudes y 73 validaciones exitosas. |

*Nota. Las pruebas MockMvc verificadas para DEF-001 y DEF-002 comprueban adicionalmente que el servicio no sea invocado ante solicitudes inválidas. La verificación de DEF-004 corresponde a una prueba de configuración y ejecución del sistema.*

**Figura 12. Código original de la capa de servicios.**

![Código original](evidencia_u3_37_validaciones_codigo_original.png)

**Figura 13. Pruebas parametrizadas de validación.**

![Pruebas de regresión](evidencia_u3_38_pruebas_regresion_validaciones.png)

**Figura 14. Historial de commits del proyecto.**

![Historial de commits](evidencia_u3_36_historial_commits.png)

[Consultar commit de implementación de la suite](https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2/commit/c769d8190e6aa642e3d2312a1276891b536c54fa)

### 10.4. Limitaciones del registro

Los hallazgos DEF-001, DEF-002 y DEF-003 fueron identificados mediante revisión comparativa del código y análisis de las pruebas implementadas.

No se dispone de registros históricos de ejecución fallida para estos tres hallazgos. Por tanto, no se atribuyen artificialmente resultados RED que no hayan sido documentados.

A diferencia de los hallazgos anteriores, DEF-004 corresponde a un fallo observado directamente durante la ejecución local de Maven. Su corrección fue comprobada mediante la inspección de los cambios, el inicio exitoso del servidor y la ejecución posterior de las pruebas de contrato.

Las restricciones declarativas del modelo se aplican en la API mediante @Valid. Una invocación directa al servicio podría omitir dichas validaciones, lo que representa un riesgo residual que debe considerarse en futuras mejoras.

El registro de defectos no garantiza la ausencia de otros problemas fuera del alcance de las pruebas ejecutadas. Se recomienda mantener la trazabilidad de futuros hallazgos mediante un sistema formal de gestión de incidencias.

---


## 11. Indicadores adicionales de calidad

Con el propósito de complementar los resultados de ejecución, se calcularon indicadores relacionados con el crecimiento de la suite, el cumplimiento de objetivos, la cobertura de código y la reproducibilidad de las pruebas de contrato.

**Tabla 15. Indicadores complementarios de calidad.**

| Indicador | Cálculo | Resultado |
|---|---|---:|
| Tasa de éxito Maven | 55 / 55 × 100 | 100 % |
| Tasa de éxito Postman | 73 / 73 × 100 | 100 % |
| Tasa de éxito Newman | 73 / 73 × 100 | 100 % |
| Tasa de fallos Maven | 0 / 55 × 100 | 0 % |
| Tasa de fallos Newman | 0 / 73 × 100 | 0 % |
| Cumplimiento de ejecución de solicitudes Newman | 30 / 30 × 100 | 100 % |
| Cobertura de ramas | 22 / 22 × 100 | 100 % |
| Cobertura de líneas | 96 / 97 × 100 | 98,97 % |
| Cumplimiento de cobertura mínima | 100 / 60 × 100 | 166,67 % |
| Cumplimiento de solicitudes Postman | 30 / 20 × 100 | 150 % |
| Crecimiento de la suite respecto a Unidad 2 | (55 - 15) / 15 × 100 | 266,67 % |
| Validaciones Postman por solicitud | 73 / 30 | 2,43 |
| Validaciones Newman por solicitud | 73 / 30 | 2,43 |
| Diferencia entre tasas de éxito de Postman y Newman | 100 % - 100 % | 0 puntos porcentuales |

*Nota. Cálculos propios a partir de los resultados registrados en las unidades 2 y 3, las evidencias de Postman Runner y el reporte estructurado de Newman. Los indicadores de Postman y Newman corresponden a ejecuciones independientes de la misma colección de pruebas.*


Como resultado del fortalecimiento de la colección Postman mediante variables dinámicas y de la verificación de las operaciones documentadas en Swagger/OpenAPI, se calcularon indicadores adicionales de cobertura funcional, reutilización de datos y reproducibilidad.

**Tabla 15A. Indicadores de cobertura funcional, reutilización de datos y reproducibilidad de las pruebas de contrato.**

| Indicador | Cálculo | Resultado |
|---|---|---:|
| Cobertura de endpoints documentados en Swagger/OpenAPI | 7 / 7 × 100 | 100 % |
| Endpoints documentados sin cobertura | 7 - 7 | 0 |
| Solicitudes promedio por endpoint cubierto | 30 / 7 | 4,29 |
| Variables definidas en la colección | Conteo | 2 |
| Variables destinadas a la captura dinámica de datos | Conteo | 1 |
| Solicitudes dependientes del identificador dinámico | Conteo | 6 |
| Proporción de solicitudes dependientes | 6 / 30 × 100 | 20 % |
| Validaciones asociadas al flujo dinámico | Conteo | 16 |
| Proporción de validaciones del flujo dinámico | 16 / 73 × 100 | 21,92 % |
| Tasa de éxito de las validaciones del flujo dinámico | 16 / 16 × 100 | 100 % |
| Tasa de éxito de Newman después de la mejora | 73 / 73 × 100 | 100 % |
| Tasa de éxito de Postman Runner después de la mejora | 73 / 73 × 100 | 100 % |
| Diferencia en la tasa de éxito antes y después de la mejora | 100 % - 100 % | 0 puntos porcentuales |
| Reportes estructurados de Newman conservados | Conteo | 2 |

*Nota. Elaboración propia a partir de la comparación entre las operaciones documentadas en Swagger/OpenAPI, la colección Postman y los resultados de las ejecuciones de Newman y Postman Runner. La cobertura de endpoints corresponde a combinaciones de método HTTP y ruta documentada, y no equivale a cobertura de código ni a cobertura exhaustiva de todos los escenarios posibles.*

Los resultados evidencian que la colección actualizada cubre las siete operaciones documentadas de la API REST y conserva una tasa de éxito del 100 % después de incorporar la reutilización dinámica del identificador del material.

El flujo dinámico comprende la solicitud inicial de creación y seis solicitudes dependientes, con un total de 16 validaciones exitosas. Esta mejora reduce el acoplamiento de las solicitudes dependientes a identificadores escritos directamente en sus rutas y cuerpos, aunque la creación inicial continúa utilizando un identificador de prueba predefinido.

La conservación de los reportes de Newman anteriores y posteriores a la mejora permite mantener la trazabilidad histórica de las ejecuciones, sin contabilizarlas como conjuntos de casos de prueba diferentes.

**Tabla 15B. Distribución de códigos de respuesta HTTP en la ejecución actualizada de Newman.**

| Código HTTP | Descripción | Frecuencia | Porcentaje |
|---|---|---:|---:|
| 200 | OK | 9 | 30,00 % |
| 201 | Created | 1 | 3,33 % |
| 204 | No Content | 1 | 3,33 % |
| 400 | Bad Request | 12 | 40,00 % |
| 404 | Not Found | 5 | 16,67 % |
| 409 | Conflict | 2 | 6,67 % |
| 5xx | Errores del servidor | 0 | 0,00 % |
| **Total** | | **30** | **100,00 %** |

*Nota. Elaboración propia a partir del procesamiento mediante PowerShell del archivo reporte_postman_newman_variables_dinamicas.json. Los porcentajes se calcularon dividiendo la frecuencia de cada código HTTP entre las 30 solicitudes ejecutadas y multiplicando el resultado por 100.*

La distribución de respuestas HTTP permitió identificar 11 escenarios positivos, equivalentes al 36,67 % de las solicitudes, y 19 escenarios negativos, correspondientes al 63,33 %.

El predominio de escenarios negativos evidencia el énfasis de la colección en la evaluación de entradas inválidas, conflictos, restricciones funcionales y recursos inexistentes.

Los códigos HTTP 4xx obtenidos corresponden a respuestas esperadas dentro de los escenarios negativos y no representan fallos de las pruebas. Las 73 validaciones ejecutadas fueron satisfactorias y no se registraron respuestas HTTP 5xx.

Estos resultados aportan evidencia favorable sobre el comportamiento funcional y el manejo de errores en los escenarios evaluados, sin garantizar la ausencia de errores internos bajo otras condiciones de operación.


**Tabla 15C. Indicadores de gestión y trazabilidad de los hallazgos documentados.**

| Indicador | Cálculo | Resultado |
|---|---|---:|
| Total de hallazgos documentados | Conteo | 4 |
| Hallazgos de severidad alta | 2 / 4 × 100 | 50 % |
| Hallazgos de severidad media | 2 / 4 × 100 | 50 % |
| Hallazgos asociados a validaciones del código Java | 3 / 4 × 100 | 75 % |
| Hallazgos asociados a configuración Maven | 1 / 4 × 100 | 25 % |
| Hallazgos con correcciones implementadas | 4 / 4 × 100 | 100 % |
| Hallazgos con validación directa en servicios pendiente | 2 / 4 × 100 | 50 % |

*Nota. Elaboración propia a partir del registro de hallazgos y la matriz de trazabilidad presentados en la sección 10 del informe. La severidad corresponde a la clasificación técnica propuesta para cada hallazgo.*

El 100 % de los hallazgos documentados cuenta con medidas correctivas implementadas. Sin embargo, este resultado no equivale a una tasa de cierre definitivo del 100 %, debido a que los hallazgos DEF-001 y DEF-002 mantienen pendiente el fortalecimiento de las validaciones directas en la capa de servicios.

La distribución de severidad evidencia que dos de los cuatro hallazgos fueron clasificados como de severidad alta, lo que permite orientar las acciones de seguimiento hacia los componentes con mayor impacto potencial sobre la integridad de los datos y la disponibilidad de la aplicación.


**Tabla 15D. Medición del tamaño del código Java y densidad histórica de hallazgos documentados.**

| Archivo de código fuente | Líneas físicas | Líneas no vacías |
|---|---:|---:|
| BiblioUniApplication.java | 7 | 7 |
| MaterialController.java | 85 | 67 |
| PrestamoController.java | 96 | 75 |
| Material.java | 21 | 14 |
| MaterialService.java | 92 | 73 |
| PrestamoService.java | 39 | 28 |
| **Total** | **340** | **264** |

*Nota. Elaboración propia a partir de la medición realizada mediante PowerShell sobre los seis archivos Java ubicados en src/main/java. Se excluyeron los archivos de pruebas, configuración, dependencias externas y archivos compilados.*

**Cálculo de la densidad histórica de hallazgos**

Como indicador descriptivo complementario, se calculó la densidad histórica de hallazgos de validación documentados por cada 1.000 líneas físicas del código Java actual.

Para garantizar la correspondencia entre el numerador y el alcance del denominador, se incluyeron los hallazgos DEF-001, DEF-002 y DEF-003. Se excluyó DEF-004 debido a que corresponde al archivo de configuración pom.xml y no al código fuente Java contabilizado.

La fórmula utilizada fue:

Densidad histórica de hallazgos = Hallazgos Java documentados / (Líneas físicas Java / 1.000)

Sustituyendo los valores obtenidos:

Densidad histórica de hallazgos = 3 / (340 / 1.000)

Densidad histórica de hallazgos = 3 / 0,340

**Resultado: 8,82 hallazgos históricos documentados por cada 1.000 líneas físicas de código Java.**

Este indicador proporciona una referencia cuantitativa descriptiva sobre los hallazgos de validación identificados durante la evolución del proyecto y permite establecer una base metodológica para futuras mediciones.

**Limitaciones metodológicas del indicador:**

- El numerador corresponde exclusivamente a los tres hallazgos de validación Java documentados en el informe.
- El denominador corresponde al tamaño actual del código fuente y no necesariamente al tamaño existente cuando se originaron los hallazgos.
- El conteo de líneas físicas incluye líneas vacías y comentarios.
- Las 264 líneas no vacías no representan una medición estricta de líneas de código fuente ejecutable.
- DEF-003 corresponde a una deficiencia frente a la regla actual de longitud máxima, sin evidencia suficiente de que dicha restricción constituyera un requisito formal de la versión anterior.
- El resultado no representa la densidad de defectos actualmente presentes ni una medición exhaustiva de todos los defectos del sistema.
- Debido al tamaño reducido del proyecto, el indicador es sensible a pequeñas variaciones en el número de hallazgos y en la cantidad de líneas de código.

Por tanto, el resultado debe interpretarse como un indicador histórico descriptivo de los hallazgos documentados, y no como una medida absoluta de calidad del producto ni como una densidad formal de defectos activos.

### 11.1. Crecimiento de la suite de pruebas

La suite evolucionó de 15 pruebas automatizadas en la Unidad 2 a 55 pruebas en la Unidad 3, lo que representa un incremento absoluto de 40 ejecuciones y un crecimiento relativo del 266,67 %.

Este crecimiento refleja la ampliación de los escenarios evaluados, la incorporación de pruebas de API mediante MockMvc y el fortalecimiento de las verificaciones funcionales y negativas.

### 11.2. Cumplimiento de objetivos cuantitativos

**Tabla 16. Evaluación de los criterios cuantitativos.**

| Criterio | Meta | Resultado | Evaluación |
|---|---:|---:|---|
| Controladores evaluados con MockMvc | 2 | 2 | Cumplido |
| Solicitudes Postman | 20 | 30 | Superado |
| Cobertura de servicios | 60 % | 100 % | Superado |
| Ejecución exitosa de CI | Exitosa | Exitosa | Cumplido |
| Métodos de prueba parametrizados | 2 | 5 | Superado |

*Nota. Elaboración propia con base en los objetivos de la actividad académica, las evidencias de ejecución y la revisión del código fuente de las pruebas automatizadas. Los cinco métodos parametrizados fueron verificados mediante la identificación de las anotaciones @ParameterizedTest en los archivos MaterialControllerApiTest.java y PrestamoControllerApiTest.java. Este conteo corresponde a métodos de prueba y no al número de ejecuciones individuales generadas por sus parámetros.*

Como complemento a los criterios establecidos en la actividad académica, se verificaron los siguientes indicadores adicionales de automatización y trazabilidad.


**Tabla 16A. Cumplimiento de actividades complementarias de aseguramiento de la calidad.**

| Criterio complementario | Referencia de verificación | Resultado | Evaluación |
|---|---:|---:|---|
| Ejecución de la colección actualizada mediante Newman | 30 solicitudes | 30 solicitudes | Cumplido |
| Validaciones exitosas mediante Newman | 73 | 73 | Cumplido |
| Validaciones fallidas mediante Newman | 0 | 0 | Cumplido |
| Ejecución de la colección actualizada mediante Postman Runner | 30 solicitudes | 30 solicitudes | Cumplido |
| Validaciones exitosas mediante Postman Runner | 73 | 73 | Cumplido |
| Generación y conservación de reportes JSON | 2 | 2 | Cumplido |
| Verificación de integridad de los reportes JSON | Satisfactoria | Satisfactoria | Cumplido |
| Diferencia entre tasas de éxito de Postman y Newman | 0 puntos porcentuales | 0 puntos porcentuales | Cumplido |
| Cobertura de endpoints documentados en Swagger/OpenAPI | 100 % | 100 % | Cumplido |
| Endpoints documentados sin cobertura | 0 | 0 | Cumplido |
| Captura dinámica del identificador del material | 1 variable | 1 variable | Cumplido |
| Reutilización del identificador dinámico | 6 solicitudes | 6 solicitudes | Cumplido |
| Validaciones exitosas del flujo dinámico | 16 | 16 | Cumplido |
| Conservación de la tasa de éxito después de la mejora | 100 % | 100 % | Cumplido |
| Revisión preventiva de información sensible del reporte actualizado | Realizada | Realizada | Cumplido |
| Medición del tamaño del código fuente Java | Realizada | 340 líneas físicas | Cumplido |
| Cálculo de la densidad histórica de hallazgos documentados | Realizado | 8,82 por cada 1.000 líneas físicas | Cumplido |

*Nota. Elaboración propia a partir de las actividades complementarias realizadas durante la consolidación y actualización de las evidencias finales. Las referencias de verificación corresponden a criterios funcionales, estructurales y documentales utilizados para evaluar los resultados obtenidos. Estas referencias incluyen cantidades derivadas de la estructura de la colección, verificaciones de ejecución y comprobaciones documentales, y no deben interpretarse en su totalidad como metas establecidas antes de la ejecución ni como requisitos académicos originales. La evaluación de cumplimiento indica que la actividad complementaria fue verificada dentro del alcance documentado. La densidad histórica de hallazgos constituye un indicador descriptivo y no un umbral de aceptación de calidad.*

### 11.3. Interpretación de los indicadores

Los resultados obtenidos reflejan un incremento en la amplitud de las verificaciones automatizadas, el cumplimiento de las metas cuantitativas establecidas para la Unidad 3 y el fortalecimiento de la trazabilidad de las pruebas de contrato.

**Cobertura de código y crecimiento de la suite**

La cobertura de la capa de servicios alcanzó el 100 %, superando en 40 puntos porcentuales el umbral mínimo establecido del 60 %. Adicionalmente, la cobertura global de ramas alcanzó el 100 % y la cobertura de líneas fue del 98,97 %.

La evolución de 15 a 55 pruebas automatizadas representa un crecimiento del 266,67 % respecto a la Unidad 2. Este incremento evidencia la ampliación de los escenarios funcionales, negativos y de validación de la API REST.

Sin embargo, una cobertura elevada no garantiza por sí sola la efectividad de las pruebas ni la ausencia de defectos, debido a que la calidad de las verificaciones también depende de la pertinencia de los escenarios, las aserciones y las condiciones de ejecución.

**Cobertura funcional de la API REST**

Las 30 solicitudes de Postman superaron en un 50 % el requisito mínimo de 20 solicitudes. La comparación con Swagger/OpenAPI permitió confirmar la cobertura del 100 % de las siete operaciones documentadas, considerando cada combinación de método HTTP y ruta.

El promedio de 4,29 solicitudes por endpoint cubierto proporciona una referencia descriptiva sobre la amplitud de la colección. No obstante, este promedio no implica una distribución uniforme de los escenarios ni una cobertura exhaustiva de todas las combinaciones de datos.

**Reutilización dinámica de datos y reproducibilidad**

La incorporación de la variable de colección material_id permitió reutilizar el identificador obtenido en la respuesta de creación del material en seis solicitudes posteriores.

Estas solicitudes representan el 20 % de la colección. El flujo completo, incluyendo la solicitud inicial de creación, comprende 16 validaciones, equivalentes al 21,92 % de las 73 validaciones totales.

La ejecución actualizada mediante Newman y Postman Runner obtuvo una tasa de éxito del 100 %, sin diferencias respecto a las ejecuciones anteriores a la mejora.

Esta concordancia aporta evidencia favorable sobre la reproducibilidad de los resultados agregados de las pruebas de contrato en las condiciones locales evaluadas.

Sin embargo, la creación inicial continúa utilizando un identificador predefinido y el flujo depende del orden de ejecución de las solicitudes. Por tanto, la mejora no garantiza independencia completa entre los escenarios ni aislamiento frente a ejecuciones concurrentes.

**Evaluación de escenarios positivos y negativos**

La distribución de códigos HTTP evidenció que el 36,67 % de las solicitudes corresponde a escenarios positivos y el 63,33 % a escenarios negativos.

El predominio de escenarios negativos refleja el énfasis de la suite en la evaluación de entradas inválidas, conflictos y recursos inexistentes, fortaleciendo la verificación del comportamiento esperado de la API ante condiciones desfavorables.

Los códigos HTTP 4xx obtenidos fueron respuestas esperadas dentro de los escenarios evaluados y no representan fallos de las pruebas. Asimismo, no se registraron respuestas HTTP 5xx durante la ejecución analizada.

**Gestión de hallazgos y riesgos residuales**

El registro de hallazgos documentó cuatro deficiencias de validación y configuración, de las cuales el 50 % corresponde a severidad alta y el 50 % a severidad media.

Aunque el 100 % cuenta con medidas correctivas implementadas, dos hallazgos mantienen pendiente el fortalecimiento de las validaciones directas en la capa de servicios. Por tanto, la implementación de correcciones no debe interpretarse como una tasa de cierre definitivo del 100 %.

La medición de 340 líneas físicas de código Java permitió calcular una densidad histórica descriptiva de 8,82 hallazgos de validación documentados por cada 1.000 líneas físicas.

Este indicador relaciona los tres hallazgos Java registrados con el tamaño actual del código fuente. No representa una densidad formal de defectos activos, debido a las limitaciones metodológicas descritas en la Tabla 15D y a la naturaleza histórica del registro.

Tampoco se calcula una tasa de efectividad de detección de defectos, puesto que no se dispone de un inventario exhaustivo de defectos detectados y escapados a producción que permita establecer un denominador confiable.

**Trazabilidad y protección de la información**

La generación y conservación de los dos reportes estructurados de Newman fortalecen la trazabilidad histórica de las ejecuciones y facilitan la revisión posterior de las solicitudes, respuestas y validaciones.

La revisión preventiva del reporte actualizado permitió inspeccionar las 30 solicitudes, los 17 cuerpos de solicitud y las 30 respuestas HTTP. No se identificaron credenciales, encabezados sensibles de autenticación, cookies con contenido ni datos personales o confidenciales dentro del alcance de las comprobaciones realizadas.

Esta actividad constituye una buena práctica de protección de la información, aunque no sustituye una auditoría exhaustiva de seguridad.

**Valoración integral de los indicadores**

La combinación de pruebas automatizadas mediante Maven, cobertura de código mediante JaCoCo, pruebas de contrato mediante Postman y Newman, verificación de endpoints mediante Swagger/OpenAPI e integración continua mediante GitHub Actions proporciona evidencia complementaria sobre la calidad funcional del sistema.

Las ejecuciones de Postman Runner y Newman corresponden a la misma colección de pruebas. Por tanto, sus validaciones no deben sumarse como si fueran casos de prueba diferentes. Asimismo, las ejecuciones anteriores y posteriores a la mejora representan verificaciones sucesivas de la colección y no conjuntos independientes de casos.

Las pruebas mediante Newman y Postman Runner se realizaron localmente y no forman parte del flujo automatizado actual de GitHub Actions, el cual ejecuta la suite Maven y las verificaciones de cobertura correspondientes.

Finalmente, los indicadores obtenidos respaldan el cumplimiento de los objetivos académicos y aportan evidencia favorable sobre el comportamiento del sistema dentro del alcance funcional evaluado. No constituyen una garantía absoluta de calidad, seguridad, rendimiento, escalabilidad o ausencia de defectos.


---


## 12. Análisis crítico del proceso


La implementación de la suite de pruebas permitió fortalecer la confiabilidad de las funcionalidades evaluadas y establecer mecanismos de verificación reproducibles mediante la combinación de pruebas unitarias, pruebas de API, validaciones de contrato, análisis de cobertura e integración continua.

La utilización complementaria de Newman permitió ampliar la automatización de las pruebas de contrato, reducir la dependencia de la interfaz gráfica de Postman y generar evidencias estructuradas que facilitan la trazabilidad y revisión de los resultados.

El fortalecimiento posterior de la colección mediante variables dinámicas permitió reutilizar datos obtenidos durante la ejecución de las solicitudes, mientras que la comparación con Swagger/OpenAPI permitió verificar la cobertura de las siete operaciones documentadas de la API REST.

Adicionalmente, la evaluación de escenarios positivos y negativos, la revisión preventiva de información sensible y el cálculo de indicadores históricos de hallazgos permitieron ampliar el análisis del proceso de aseguramiento de la calidad.

Desde una perspectiva crítica, los resultados deben interpretarse considerando la complementariedad de las técnicas utilizadas, las condiciones de ejecución, las limitaciones metodológicas y los riesgos residuales identificados. Una tasa de éxito elevada no constituye, por sí sola, evidencia suficiente para garantizar la ausencia de defectos o la preparación del sistema para un entorno productivo.


**Tabla 17. Análisis crítico del proceso de aseguramiento de calidad.**

| Aspecto | Fortaleza | Limitación |
|---|---|---|
| Pruebas unitarias | Aislamiento y verificación de reglas de negocio. | No reproducen todas las interacciones reales entre componentes. |
| MockMvc | Verificación de contratos HTTP, estructuras JSON y validaciones de datos de entrada. | Las dependencias simuladas pueden ocultar defectos de integración. |
| Pruebas parametrizadas | Evaluación sistemática de diferentes entradas y valores inválidos, reduciendo la duplicación de código de prueba. | La efectividad depende de la selección de los datos y las particiones evaluadas. |
| JaCoCo | Identificación de código no ejecutado y medición objetiva de cobertura de instrucciones, líneas y ramas. | La cobertura no garantiza la calidad de las aserciones ni la ausencia de defectos. |
| Postman Runner | Evaluación funcional y contractual de la API en ejecución, con resultados visuales que facilitan la revisión. | Los resultados corresponden al entorno local y requieren la disponibilidad del servidor. |
| Newman | Ejecución reproducible de la colección mediante línea de comandos y generación automatizada de reportes. | Requiere un entorno configurado y un servidor disponible; no está integrado al workflow actual. |
| Variables dinámicas de colección | Captura y reutilización del identificador obtenido durante la ejecución, reduciendo la dependencia de valores escritos directamente en las solicitudes posteriores. | La creación inicial utiliza un identificador predefinido y las solicitudes dependientes requieren un orden específico de ejecución. |
| Swagger/OpenAPI | Verificación de la cobertura del 100 % de las siete operaciones documentadas de la API REST. | La cobertura de endpoints no garantiza la evaluación exhaustiva de parámetros, combinaciones de datos o reglas de negocio. |
| Escenarios positivos y negativos | Verificación del comportamiento esperado ante operaciones válidas, entradas inválidas, conflictos y recursos inexistentes. | Los escenarios seleccionados no representan todas las condiciones posibles de operación. |
| Reproducibilidad de las pruebas de contrato | Concordancia de los resultados agregados de Postman Runner y Newman antes y después de la mejora de la colección. | Las ejecuciones corresponden a condiciones locales controladas y no demuestran reproducibilidad universal entre ambientes. |
| Reportes JSON | Conservación de resultados estructurados anteriores y posteriores a la mejora, fortaleciendo la trazabilidad histórica. | Requieren mecanismos de almacenamiento, revisión y protección de información potencialmente sensible. |
| Protección de la información | Revisión preventiva de solicitudes, respuestas, encabezados, cookies y datos de prueba antes de publicar las evidencias. | La revisión realizada no constituye una auditoría exhaustiva de seguridad ni garantiza la ausencia absoluta de información sensible. |
| GitHub Actions | Ejecución automatizada de las pruebas Maven, verificación de cobertura y conservación de artefactos de ejecución. | La colección Postman y su ejecución mediante Newman no forman parte del workflow actual. |
| Git y GitHub | Trazabilidad de modificaciones, control de versiones y organización del desarrollo mediante ramas y solicitudes de integración. | No todos los hallazgos cuentan con evidencias históricas de ejecuciones fallidas. |
| Validación de datos | Restricciones declarativas en el modelo y validación de solicitudes HTTP mediante @Valid. | Las invocaciones directas a los servicios podrían omitir las validaciones aplicadas en la API. |
| Gestión de configuración | Identificación, análisis de causa raíz y corrección del defecto XML del archivo pom.xml. | La detección del defecto ocurrió durante la preparación del entorno local. |
| Gestión de hallazgos | Documentación de cuatro hallazgos, clasificación por severidad y trazabilidad de las correcciones implementadas. | Dos hallazgos mantienen pendiente el fortalecimiento de las validaciones directas en servicios. |
| Densidad histórica de hallazgos | Incorporación de un indicador cuantitativo descriptivo basado en los hallazgos Java documentados y la medición del tamaño actual del código. | No representa una densidad formal de defectos activos ni permite establecer comparaciones concluyentes con otros proyectos. |

*Nota. Elaboración propia a partir de la evaluación técnica del proceso, los resultados de ejecución, los indicadores de calidad y las evidencias recopiladas durante la Unidad 3. Las fortalezas corresponden a resultados observados dentro del alcance evaluado, mientras que las limitaciones identifican condiciones que restringen la generalización de los resultados.*

### 12.1. Riesgos residuales

A pesar de los resultados satisfactorios obtenidos durante la ejecución de las pruebas, se identificaron riesgos residuales asociados a las limitaciones del alcance funcional, las condiciones de ejecución, la gestión de los datos de prueba y los mecanismos de automatización.

Con el propósito de orientar el mejoramiento continuo del proyecto, se estableció una clasificación cualitativa de las prioridades de intervención, considerando el impacto potencial de cada riesgo sobre la integridad de los datos, la disponibilidad del sistema, la confiabilidad de las pruebas y la protección de la información.

**Tabla 18. Riesgos residuales, prioridades de intervención y acciones recomendadas.**

| ID | Riesgo residual | Impacto potencial | Prioridad propuesta | Acción recomendada |
|---|---|---|---|---|
| R-01 | Validación insuficiente en la capa de servicios. | Inconsistencia de datos ante invocaciones que omitan las restricciones aplicadas en la API. | Alta | Incorporar validaciones defensivas y pruebas unitarias directas para identificadores y títulos inválidos. |
| R-02 | Ausencia de pruebas exhaustivas de seguridad. | Vulnerabilidades no identificadas durante las pruebas funcionales. | Alta | Implementar pruebas específicas de seguridad y análisis de vulnerabilidades. |
| R-03 | Ausencia de pruebas de concurrencia. | Inconsistencia de datos y conflictos durante operaciones simultáneas. | Media | Diseñar escenarios de ejecución concurrente y verificar la integridad de las operaciones. |
| R-04 | Cobertura estructural sin evaluación de mutaciones. | Defectos no detectados a pesar de una cobertura de código elevada. | Media | Incorporar pruebas de mutación para evaluar la capacidad de detección de las aserciones. |
| R-05 | Ejecución de Newman fuera del flujo de integración continua. | Regresiones de contrato no detectadas automáticamente ante cambios en el repositorio. | Alta | Integrar Newman en GitHub Actions, incluyendo el inicio controlado del servidor y la conservación de reportes. |
| R-06 | Ausencia de pruebas formales de rendimiento. | Comportamiento desconocido bajo condiciones de carga, estrés y uso sostenido. | Media | Implementar pruebas de rendimiento con criterios de aceptación previamente definidos. |
| R-07 | Errores en archivos de configuración. | Interrupción de la compilación, ejecución o despliegue de la aplicación. | Alta | Mantener verificaciones automatizadas de compilación y revisión de cambios en archivos de configuración. |
| R-08 | Dependencia del entorno local para las pruebas de contrato. | Diferencias de comportamiento entre ambientes y dificultades de reproducción. | Media | Estandarizar las versiones de herramientas, configuraciones y condiciones de ejecución. |
| R-09 | Almacenamiento de reportes con información potencialmente sensible. | Exposición accidental de datos personales, credenciales o información confidencial. | Alta | Revisar y sanitizar los reportes antes de incorporarlos al repositorio y establecer controles de acceso cuando corresponda. |
| R-10 | Utilización de un identificador predefinido en la creación inicial del material. | Conflictos con datos existentes o interferencias entre ejecuciones. | Media | Implementar mecanismos de generación de identificadores de prueba únicos y controlar el estado inicial de los datos. |
| R-11 | Dependencia del orden de ejecución de las solicitudes del flujo dinámico. | Fallos en solicitudes posteriores cuando la creación inicial no se completa correctamente. | Media | Incorporar verificaciones de precondiciones, mecanismos de preparación de datos y estrategias de limpieza posterior. |
| R-12 | Interpretación incorrecta de la cobertura de endpoints. | Percepción de cobertura funcional exhaustiva sin evaluar todas las combinaciones de datos y reglas de negocio. | Media | Complementar la cobertura de operaciones con matrices de escenarios, particiones de equivalencia y análisis de valores límite. |
| R-13 | Interpretación incorrecta de los códigos HTTP 4xx. | Clasificación equivocada de escenarios negativos exitosos como fallos de ejecución. | Baja | Diferenciar los códigos HTTP esperados de los resultados de las validaciones y mantener criterios de aceptación explícitos. |
| R-14 | Interpretación inadecuada de la densidad histórica de hallazgos. | Conclusiones incorrectas sobre defectos activos o comparaciones metodológicamente incompatibles. | Baja | Estandarizar el registro de defectos y la medición del tamaño del código, utilizando versiones y criterios de conteo equivalentes. |
| R-15 | Ausencia de evidencias históricas de ejecución fallida para algunos hallazgos. | Limitaciones para demostrar retrospectivamente la detección y corrección de determinados defectos. | Media | Conservar evidencias de reproducción, resultados esperados y obtenidos, correcciones y verificaciones posteriores para futuros hallazgos. |

*Nota. Elaboración propia a partir del análisis de las limitaciones metodológicas, los hallazgos documentados y los resultados de ejecución de la Unidad 3. Las prioridades corresponden a una valoración técnica cualitativa propuesta para orientar las acciones de mejoramiento. No se calcularon probabilidades de ocurrencia ni puntuaciones cuantitativas de riesgo. La inclusión de estos riesgos no implica que todos se hayan materializado en el sistema evaluado.*

**Criterios cualitativos de priorización**

- Prioridad alta: riesgos cuyo impacto potencial puede comprometer significativamente la integridad de los datos, la disponibilidad del sistema, la protección de la información o la detección automatizada de regresiones.
- Prioridad media: riesgos que pueden afectar la reproducibilidad, la amplitud, la confiabilidad o la independencia de las pruebas y que requieren acciones planificadas de mejoramiento.
- Prioridad baja: riesgos relacionados principalmente con la interpretación, comunicación y utilización metodológica de los resultados obtenidos.

**Distribución de las prioridades de intervención**

De los 15 riesgos residuales identificados, cinco fueron clasificados con prioridad alta, ocho con prioridad media y dos con prioridad baja.

Las prioridades altas representan el 33,33 % de los riesgos identificados; las prioridades medias, el 53,33 %; y las prioridades bajas, el 13,33 %. Las diferencias respecto al total del 100 % se deben al redondeo de los porcentajes individuales.

Esta distribución permite orientar las acciones de mejoramiento hacia el fortalecimiento de las validaciones en servicios, la incorporación de pruebas de seguridad, la automatización de Newman mediante integración continua, la prevención de errores de configuración y la protección de la información contenida en los reportes.

La clasificación propuesta debe revisarse periódicamente conforme se incorporen nuevas funcionalidades, se modifiquen las condiciones de ejecución o se disponga de información adicional sobre la probabilidad y el impacto de los riesgos.

La existencia de riesgos residuales no invalida los resultados satisfactorios obtenidos, sino que establece los límites de las conclusiones y proporciona una base para la planificación del mejoramiento continuo del proyecto BiblioUni.


### 12.2. Análisis de reproducibilidad, trazabilidad y cobertura funcional

#### 12.2.1. Reproducibilidad de las pruebas de contrato

La ejecución de la misma colección mediante Postman Runner y Newman permitió obtener resultados coincidentes en los indicadores agregados: 30 solicitudes ejecutadas, 73 validaciones exitosas y una tasa de éxito del 100 % en cada ejecución.

La incorporación posterior de variables dinámicas conservó estos resultados, lo que aporta evidencia favorable sobre la estabilidad funcional de la colección después de la modificación.

Desde una perspectiva de aseguramiento de la calidad, la concordancia entre las ejecuciones permite verificar que la mejora introducida no generó regresiones detectables dentro de los escenarios evaluados.

Sin embargo, las ejecuciones se realizaron en condiciones locales controladas y sobre la misma colección. Por tanto, no constituyen conjuntos independientes de casos de prueba ni permiten garantizar resultados equivalentes en otros sistemas operativos, ambientes de despliegue o configuraciones de infraestructura.

La reproducibilidad podría fortalecerse mediante la estandarización de las versiones de las herramientas, la preparación automatizada del entorno y la incorporación de Newman al flujo de integración continua.

#### 12.2.2. Análisis crítico de la reutilización dinámica de datos

La incorporación de la variable de colección material_id permitió capturar el identificador devuelto por la API durante la creación de un material y reutilizarlo en seis solicitudes posteriores.

Esta estrategia representa una mejora frente al uso de identificadores escritos directamente en cada solicitud, debido a que facilita la transferencia de información entre operaciones relacionadas y reduce la necesidad de modificar manualmente múltiples rutas y cuerpos de solicitud.

El flujo completo comprende siete solicitudes, incluida la creación inicial, y 16 validaciones exitosas. Los resultados obtenidos mediante Newman y Postman Runner respaldan el funcionamiento de la estrategia implementada.

No obstante, la reutilización dinámica introduce una dependencia explícita entre las solicitudes. Si la operación inicial de creación falla o no devuelve el identificador esperado, las operaciones posteriores podrían verse afectadas.

Adicionalmente, la creación inicial continúa utilizando el identificador predefinido 9001. Por tanto, la solución implementada no constituye un mecanismo de generación automática de identificadores únicos ni garantiza el aislamiento entre ejecuciones concurrentes.

Como oportunidad de mejora, se propone incorporar mecanismos de preparación y limpieza de datos, generación de identificadores únicos, verificación de precondiciones y control del estado inicial de la aplicación.

Estas acciones permitirían fortalecer la independencia, estabilidad y escalabilidad de las pruebas de contrato.

#### 12.2.3. Análisis crítico de la cobertura Swagger/OpenAPI

La comparación entre las operaciones documentadas mediante Swagger/OpenAPI y las solicitudes incluidas en la colección Postman permitió verificar que las siete combinaciones de método HTTP y ruta documentadas cuentan con al menos una solicitud de prueba.

Este resultado proporciona evidencia objetiva de que ninguna de las operaciones documentadas quedó excluida de la colección evaluada.

Sin embargo, alcanzar una cobertura del 100 % de los endpoints no equivale a verificar exhaustivamente todas las reglas de negocio, estructuras de respuesta, combinaciones de parámetros, condiciones de autorización o estados posibles de los recursos.

La cobertura de endpoints tampoco sustituye la cobertura estructural obtenida mediante JaCoCo, debido a que ambos indicadores evalúan dimensiones diferentes del aseguramiento de la calidad.

La cobertura de endpoints identifica las operaciones documentadas que fueron ejercitadas, mientras que la cobertura estructural permite determinar qué instrucciones, líneas y ramas del código fueron ejecutadas durante las pruebas automatizadas.

Por tanto, ambos indicadores deben analizarse de manera complementaria y acompañarse de técnicas de diseño de pruebas, tales como particiones de equivalencia, análisis de valores límite y evaluación de escenarios positivos y negativos.

Como mejora futura, se propone automatizar la comparación entre la especificación OpenAPI y la colección de pruebas, con el propósito de identificar oportunamente nuevas operaciones documentadas que todavía no cuenten con escenarios de validación.

#### 12.2.4. Evaluación crítica de los escenarios positivos y negativos

La distribución de respuestas HTTP obtenidas mediante Newman evidenció la ejecución de 11 escenarios positivos y 19 escenarios negativos.

El predominio de escenarios negativos refleja el énfasis de la colección en la verificación de restricciones, entradas inválidas, conflictos y recursos inexistentes.

Desde una perspectiva de calidad, estos escenarios son relevantes porque permiten evaluar no solamente el comportamiento esperado ante operaciones válidas, sino también la capacidad de la aplicación para responder de manera controlada ante condiciones desfavorables.

Los códigos HTTP 400, 404 y 409 registrados durante la ejecución correspondieron a respuestas esperadas y fueron evaluados mediante las aserciones definidas en la colección.

En consecuencia, la presencia de respuestas HTTP 4xx no representa una falla de las pruebas cuando dichos códigos coinciden con el comportamiento esperado.

Asimismo, la ausencia de respuestas HTTP 5xx durante la ejecución constituye evidencia favorable sobre la estabilidad funcional en los escenarios evaluados, pero no garantiza la ausencia de errores internos bajo condiciones diferentes.

La ampliación futura de los escenarios debería orientarse hacia combinaciones de entradas, estados de los recursos, operaciones concurrentes, recuperación ante fallos y condiciones de seguridad.

#### 12.2.5. Trazabilidad y protección de las evidencias

La generación de reportes JSON mediante Newman representa una mejora en la trazabilidad del proceso, al permitir conservar información estructurada sobre las solicitudes, respuestas, validaciones y resultados de ejecución.

La conservación de los reportes anteriores y posteriores a la incorporación de variables dinámicas permite establecer una referencia histórica para comparar los resultados agregados y verificar la estabilidad de la colección después de su modificación.

La revisión preventiva de la información contenida en los reportes constituye una práctica relevante antes de su incorporación a un repositorio de código fuente.

En el reporte actualizado se revisaron las solicitudes, los cuerpos de petición, las respuestas HTTP, los encabezados y las cookies. Dentro del alcance de las comprobaciones realizadas no se identificó información personal, credenciales ni datos confidenciales.

Sin embargo, la revisión efectuada no constituye una auditoría exhaustiva de seguridad. En futuros proyectos, especialmente aquellos que utilicen datos reales o mecanismos de autenticación, será necesario implementar procedimientos de sanitización, almacenamiento seguro, control de acceso y gestión de secretos.

La incorporación futura de Newman a GitHub Actions permitiría ampliar la detección automatizada de regresiones de contrato y conservar los reportes como artefactos de ejecución, reduciendo la dependencia de las verificaciones manuales.

En conjunto, las mejoras implementadas fortalecen la reproducibilidad, la trazabilidad y la cobertura funcional del proyecto BiblioUni, aunque su alcance continúa limitado a los escenarios y condiciones de ejecución documentados.


### 12.3. Análisis de la gestión de defectos y configuración

#### 12.3.1. Evaluación de los hallazgos documentados

Durante la evolución del proyecto BiblioUni se documentaron cuatro hallazgos relacionados con las validaciones de datos y la configuración del entorno de ejecución.

Tres hallazgos corresponden a deficiencias de validación asociadas al código Java y uno corresponde a un defecto de configuración del archivo pom.xml.

La clasificación por severidad permitió identificar dos hallazgos de severidad alta y dos de severidad media, proporcionando una referencia para orientar las acciones correctivas y preventivas.

Aunque los cuatro hallazgos cuentan con medidas correctivas implementadas, los hallazgos DEF-001 y DEF-002 mantienen pendiente el fortalecimiento de las validaciones directas en la capa de servicios.

Esta situación evidencia la importancia de aplicar mecanismos de validación en diferentes niveles de la arquitectura, evitando depender exclusivamente de las restricciones implementadas en los controladores y en el modelo de datos.

Desde una perspectiva crítica, la implementación de una corrección no debe considerarse equivalente al cierre definitivo de un hallazgo cuando todavía existen condiciones de ejecución que requieren verificaciones adicionales.

Asimismo, la ausencia de evidencias históricas de ejecución fallida para algunos hallazgos limita la demostración retrospectiva de su comportamiento antes de la corrección. En consecuencia, el análisis se sustenta en la comparación del código, las reglas de validación actuales y las evidencias disponibles, sin atribuir resultados históricos que no fueron registrados.

#### 12.3.2. Análisis del defecto de configuración DEF-004

La identificación del defecto DEF-004 evidenció la importancia de verificar los archivos de configuración del proyecto, además de evaluar las funcionalidades de la aplicación.

Una modificación aparentemente menor, como la presencia de una línea vacía antes de la declaración XML del archivo pom.xml, impidió que Maven procesara correctamente la configuración e iniciara el servidor local.

La identificación de la causa raíz, la aplicación de una corrección específica y la verificación posterior mediante la ejecución de Newman permitieron restablecer el funcionamiento del entorno de pruebas.

Este hallazgo demuestra que el aseguramiento de la calidad debe considerar tanto el comportamiento funcional del software como la integridad de sus configuraciones, dependencias y mecanismos de ejecución.

La incorporación de verificaciones automatizadas de compilación y construcción del proyecto contribuye a reducir el riesgo de que errores de configuración permanezcan sin detectar durante futuras modificaciones.

Sin embargo, el defecto fue identificado durante la preparación del entorno local y no corresponde a una falla documentada del flujo de integración continua.

#### 12.3.3. Interpretación crítica de la densidad histórica de hallazgos

La incorporación de indicadores relacionados con la gestión de hallazgos permitió ampliar la evaluación cuantitativa del proceso de aseguramiento de la calidad.

A partir de los tres hallazgos de validación Java documentados y de las 340 líneas físicas del código fuente actual, se obtuvo un indicador descriptivo de 8,82 hallazgos históricos por cada 1.000 líneas físicas de código Java.

El principal aporte de esta medición consiste en establecer una referencia cuantitativa inicial para futuras actividades de seguimiento y mejoramiento.

Sin embargo, su interpretación requiere considerar que los hallazgos corresponden a diferentes momentos de la evolución del proyecto, mientras que el tamaño del código fue medido sobre la versión actual.

Adicionalmente, el conteo de líneas físicas incluye comentarios y líneas vacías, y uno de los hallazgos corresponde a una deficiencia frente a una regla de validación actual cuya existencia como requisito formal previo no pudo confirmarse.

Por estas razones, el resultado no representa una densidad formal de defectos activos ni permite concluir que el producto presenta actualmente 8,82 defectos por cada 1.000 líneas de código.

Tampoco resulta metodológicamente apropiado utilizar este indicador para establecer comparaciones directas con otros proyectos que empleen criterios diferentes de registro de defectos y medición del tamaño del software.

Como oportunidad de mejora, se propone establecer un registro formal de defectos asociado a versiones específicas del código, criterios homogéneos de clasificación, evidencias de reproducción, fechas de detección y resultados de las verificaciones posteriores a las correcciones.

La aplicación sistemática de estos mecanismos permitiría desarrollar indicadores de calidad más comparables, reproducibles y útiles para la toma de decisiones.

En conjunto, la gestión de hallazgos debe orientarse no solamente hacia la corrección de deficiencias identificadas, sino también hacia la prevención de recurrencias, el fortalecimiento de la trazabilidad y la reducción progresiva de los riesgos residuales.


### 12.4. Valoración integral de los resultados

Los resultados obtenidos durante la Unidad 3 evidencian un fortalecimiento de las prácticas de aseguramiento de la calidad del proyecto BiblioUni, mediante la integración de diferentes técnicas de verificación, automatización, medición y seguimiento.

**Tabla 18A. Valoración integral de las dimensiones de calidad evaluadas.**

| Dimensión evaluada | Evidencia principal | Valoración técnica | Aspecto pendiente de fortalecimiento |
|---|---|---|---|
| Automatización de pruebas | 55 pruebas Maven exitosas, sin fallos ni errores. | Favorable dentro del alcance evaluado. | Ampliar escenarios de integración y validaciones directas en servicios. |
| Crecimiento de la suite | Incremento de 15 a 55 pruebas, equivalente al 266,67 %. | Ampliación significativa de las verificaciones. | Mantener la pertinencia y mantenibilidad de los casos de prueba. |
| Cobertura estructural | 100 % de cobertura de servicios, 100 % de ramas y 98,97 % de líneas globales. | Superación del umbral mínimo establecido. | Evaluar la capacidad de detección mediante pruebas de mutación. |
| Pruebas de contrato | 30 solicitudes y 73 validaciones exitosas por ejecución. | Cumplimiento y superación del número mínimo de solicitudes. | Ampliar escenarios y combinaciones de datos. |
| Cobertura funcional | Siete de siete operaciones documentadas en Swagger/OpenAPI cubiertas. | Cobertura completa de las operaciones documentadas. | Automatizar la comparación entre la especificación y la colección. |
| Reutilización dinámica de datos | Una variable dinámica, seis solicitudes dependientes y 16 validaciones exitosas en el flujo completo. | Mejora funcional verificada. | Generar identificadores únicos y fortalecer el aislamiento de las ejecuciones. |
| Manejo de escenarios negativos | 19 solicitudes con respuestas HTTP 4xx esperadas. | Comportamiento favorable ante las condiciones inválidas evaluadas. | Ampliar escenarios de seguridad, concurrencia y recuperación ante fallos. |
| Reproducibilidad | Resultados agregados coincidentes entre Postman Runner y Newman. | Evidencia favorable en condiciones locales controladas. | Verificar resultados en otros ambientes e integrar Newman al workflow. |
| Integración continua | Ejecución exitosa de Maven y verificación automatizada de cobertura mediante GitHub Actions. | Automatización satisfactoria dentro del alcance actual. | Incorporar las pruebas de contrato al proceso de integración continua. |
| Trazabilidad de evidencias | Dos reportes JSON de Newman, capturas de pantalla y control de versiones. | Conservación estructurada de evidencias de ejecución. | Estandarizar la generación y almacenamiento automatizado de reportes. |
| Protección de la información | Revisión preventiva de solicitudes, respuestas, encabezados y cookies. | Sin información sensible identificada dentro del alcance revisado. | Incorporar procedimientos sistemáticos de sanitización y seguridad. |
| Gestión de hallazgos | Cuatro hallazgos documentados con medidas correctivas implementadas. | Avance favorable en la gestión de deficiencias. | Completar las validaciones pendientes de DEF-001 y DEF-002. |
| Indicadores adicionales | Densidad histórica descriptiva de 8,82 hallazgos por cada 1.000 líneas físicas Java. | Referencia cuantitativa inicial para seguimiento. | Estandarizar el registro de defectos y la medición por versiones. |
| Gestión de riesgos | 15 riesgos residuales con prioridades y acciones recomendadas. | Identificación estructurada de oportunidades de mejoramiento. | Implementar y verificar progresivamente las acciones propuestas. |

*Nota. Elaboración propia a partir de las evidencias de ejecución, los indicadores de calidad, el registro de hallazgos y el análisis de riesgos desarrollados durante la Unidad 3. La valoración técnica corresponde exclusivamente al alcance evaluado y no constituye una certificación de calidad ni una evaluación integral de preparación para producción.*

**Interpretación integral de la calidad del proyecto**

La combinación de pruebas unitarias, pruebas de API mediante MockMvc, análisis de cobertura con JaCoCo y pruebas de contrato mediante Postman y Newman permitió evaluar diferentes dimensiones del comportamiento funcional del sistema.

La incorporación de Swagger/OpenAPI como referencia para verificar la cobertura de las operaciones documentadas fortaleció la trazabilidad entre la especificación de la API y los escenarios incluidos en la colección.

Por su parte, la reutilización dinámica de datos permitió mejorar la transferencia de información entre solicitudes relacionadas, conservando los resultados satisfactorios de las ejecuciones anteriores.

La integración continua mediante GitHub Actions proporcionó un mecanismo automatizado para ejecutar la suite Maven, verificar los criterios de cobertura y conservar evidencias de ejecución. No obstante, las pruebas de contrato mediante Newman permanecen fuera del flujo automatizado actual.

Desde una perspectiva de gestión de calidad, la documentación de hallazgos, el análisis de riesgos residuales y la incorporación de indicadores adicionales permitieron complementar los resultados técnicos con elementos de seguimiento y mejoramiento continuo.

**Limitaciones de la valoración integral**

A pesar de los resultados favorables, la evaluación presenta limitaciones relacionadas con la ausencia de pruebas exhaustivas de seguridad, rendimiento, concurrencia y mutación, así como con la necesidad de fortalecer las validaciones directas en la capa de servicios.

Las ejecuciones de Postman y Newman se realizaron en condiciones locales controladas y utilizaron la misma colección de pruebas. Por tanto, sus resultados no deben contabilizarse como conjuntos independientes de escenarios.

La cobertura del 100 % de las operaciones documentadas y la elevada cobertura estructural tampoco garantizan que todas las reglas de negocio, combinaciones de datos y condiciones de operación hayan sido verificadas.

De igual manera, el indicador de densidad histórica de hallazgos debe interpretarse considerando las limitaciones metodológicas descritas en la sección 11, evitando utilizarlo como una medida de defectos activos o como un criterio absoluto de aceptación del producto.

**Valoración final del proceso**

Con base en las evidencias disponibles, se considera que el proyecto BiblioUni presenta resultados satisfactorios dentro del alcance funcional y académico evaluado, con cumplimiento de los principales objetivos cuantitativos de la Unidad 3.

Sin embargo, esta valoración no constituye una garantía absoluta de calidad ni una declaración de preparación para un ambiente productivo.

El aseguramiento de la calidad debe mantenerse como una actividad continua, orientada a la prevención de defectos, la detección temprana de regresiones, la gestión de riesgos, la protección de la información y el mejoramiento progresivo del software.

---

## 13. Lecciones aprendidas


### 13.1. Aspectos que funcionaron adecuadamente

Las actividades desarrolladas durante la Unidad 3 permitieron identificar prácticas técnicas y metodológicas que contribuyeron al fortalecimiento del proceso de aseguramiento de la calidad del proyecto BiblioUni.

- La separación entre controladores y servicios facilitó el aislamiento de componentes y la verificación de las responsabilidades de cada capa de la aplicación.
- Mockito permitió simular dependencias, controlar escenarios y verificar el comportamiento esperado de los componentes evaluados.
- MockMvc facilitó la evaluación de solicitudes HTTP, códigos de respuesta, estructuras JSON y restricciones de entrada sin desplegar un servidor completo.
- Las pruebas parametrizadas permitieron evaluar diferentes valores de entrada de manera sistemática, reduciendo la duplicación de código y facilitando el mantenimiento de las pruebas.
- JaCoCo permitió identificar áreas que requerían verificaciones adicionales y proporcionó indicadores objetivos de cobertura de instrucciones, líneas y ramas.
- La combinación de escenarios positivos y negativos permitió verificar tanto las operaciones válidas como las respuestas esperadas ante entradas inválidas, conflictos y recursos inexistentes.
- Postman complementó las verificaciones automatizadas mediante solicitudes HTTP reales dirigidas a la aplicación en ejecución.
- Newman permitió ejecutar la colección de pruebas desde la línea de comandos, reduciendo la dependencia de la interfaz gráfica de Postman y facilitando la automatización de las verificaciones.
- La utilización de la variable de colección base_url facilitó la centralización de la dirección del servidor y redujo la necesidad de modificar individualmente las rutas de las solicitudes.
- La incorporación de la variable dinámica material_id permitió capturar y reutilizar información devuelta por la API en seis solicitudes posteriores, fortaleciendo la continuidad del flujo de pruebas.
- La verificación de las 16 validaciones correspondientes al flujo dinámico permitió confirmar el funcionamiento de la transferencia de información entre las operaciones relacionadas.
- La comparación entre Swagger/OpenAPI y la colección Postman permitió comprobar que las siete operaciones documentadas de la API REST contaban con solicitudes de prueba.
- La interpretación de los códigos HTTP esperados permitió diferenciar los escenarios negativos exitosos de los fallos reales de ejecución de las pruebas.
- La coincidencia de los resultados agregados de Postman Runner y Newman, antes y después de la incorporación de variables dinámicas, aportó evidencia favorable sobre la reproducibilidad y estabilidad de la colección dentro del entorno local evaluado.
- La generación y conservación de dos reportes JSON de Newman facilitó la trazabilidad histórica, la revisión estructurada de los resultados y la comparación de las ejecuciones.
- La revisión preventiva de los cuerpos de solicitud, respuestas, encabezados y cookies permitió reconocer la importancia de proteger la información contenida en las evidencias antes de su publicación.
- GitHub Actions proporcionó un mecanismo reproducible de integración continua para ejecutar las pruebas Maven, verificar los criterios de cobertura y conservar artefactos de ejecución.
- La incorporación del badge de integración continua en el README facilitó la visualización del estado reportado por el workflow asociado a la rama principal.
- Git y GitHub permitieron conservar la trazabilidad de las modificaciones y organizar el desarrollo mediante ramas, commits y solicitudes de integración.
- La identificación y corrección del defecto de configuración DEF-004 permitió comprender la importancia de verificar la integridad de los archivos de configuración y no limitar el aseguramiento de la calidad al código funcional.
- La revisión de las versiones de las herramientas y las variables de entorno facilitó la resolución de inconvenientes técnicos durante la ejecución local.
- La documentación de los hallazgos, su clasificación por severidad y el seguimiento de las medidas correctivas permitieron fortalecer la gestión de deficiencias y reconocer la diferencia entre una corrección implementada y el cierre definitivo de un hallazgo.
- La incorporación de indicadores adicionales de calidad permitió ampliar el análisis cuantitativo y reconocer la importancia de establecer criterios metodológicos claros para interpretar los resultados.
- La identificación y priorización cualitativa de los riesgos residuales permitió relacionar las limitaciones de las pruebas con acciones concretas de mejoramiento continuo.

En conjunto, estas experiencias permitieron reconocer que una estrategia de aseguramiento de la calidad requiere combinar técnicas de prueba complementarias, mecanismos de automatización, documentación verificable, gestión de riesgos y evaluación crítica de los resultados.

### 13.2. Aspectos por mejorar

A partir de las limitaciones identificadas, los hallazgos documentados y el análisis de riesgos residuales, se establecieron oportunidades de mejoramiento orientadas a fortalecer la confiabilidad, mantenibilidad, reproducibilidad y trazabilidad de las pruebas del proyecto BiblioUni.

**Diseño y alcance de las pruebas**

- Diseñar escenarios positivos y negativos desde las primeras etapas del desarrollo, estableciendo criterios de aceptación explícitos para cada comportamiento esperado.
- Incorporar sistemáticamente técnicas de partición de equivalencia, análisis de valores límite y evaluación de entradas nulas, inválidas o inesperadas.
- Fortalecer las validaciones defensivas en la capa de servicios y verificar directamente las condiciones pendientes relacionadas con los hallazgos DEF-001 y DEF-002.
- Complementar la cobertura estructural obtenida mediante JaCoCo con pruebas de mutación que permitan evaluar la capacidad de detección de las aserciones.
- Incorporar pruebas específicas de seguridad y análisis de vulnerabilidades para identificar riesgos que no pueden detectarse exclusivamente mediante pruebas funcionales.
- Diseñar pruebas de concurrencia que permitan evaluar la consistencia de los datos y el comportamiento de las operaciones simultáneas.
- Implementar pruebas formales de rendimiento, carga y estrés con criterios de aceptación previamente definidos.

**Automatización y reproducibilidad de las pruebas de contrato**

- Integrar la ejecución de Newman dentro del workflow de GitHub Actions, incluyendo la preparación del entorno, el inicio controlado del servidor y la verificación de su disponibilidad.
- Automatizar la generación y conservación de los reportes de pruebas de contrato como artefactos de integración continua.
- Estandarizar las versiones de las herramientas y documentar los requisitos técnicos necesarios para reproducir las ejecuciones en diferentes ambientes.
- Implementar mecanismos de generación de identificadores únicos para evitar la dependencia del identificador predefinido utilizado en la creación inicial del material.
- Incorporar procedimientos automatizados de preparación, verificación y limpieza de datos de prueba para reducir las interferencias entre ejecuciones.
- Fortalecer las verificaciones de precondiciones del flujo dinámico, evitando que las solicitudes dependientes utilicen identificadores incorrectos o valores conservados de ejecuciones anteriores.
- Automatizar la comparación entre la especificación Swagger/OpenAPI y la colección Postman para identificar operaciones documentadas que no cuenten con solicitudes de prueba.
- Ampliar la cobertura de escenarios asociados a cada endpoint, evitando interpretar la cobertura completa de operaciones como una verificación exhaustiva de todas las reglas de negocio.

**Gestión de defectos, configuración y evidencias**

- Documentar los defectos inmediatamente después de su detección, incluyendo identificador, versión afectada, descripción, severidad, condiciones de reproducción y resultados esperados y obtenidos.
- Conservar evidencias de las ejecuciones fallidas, las modificaciones correctivas y las verificaciones posteriores, diferenciando las correcciones implementadas de los hallazgos cerrados definitivamente.
- Fortalecer la revisión de los archivos de configuración y dependencias antes de integrar modificaciones al repositorio, con especial atención a la integridad del archivo pom.xml.
- Implementar procedimientos sistemáticos de revisión y sanitización de reportes antes de su publicación, complementados con mecanismos de gestión de secretos y control de acceso cuando corresponda.
- Mantener actualizada la documentación técnica, las instrucciones de ejecución y los enlaces a las evidencias, garantizando su coherencia con las versiones del código y de la colección de pruebas.

**Medición de calidad y gestión de riesgos**

- Estandarizar los criterios de registro de defectos y medición del tamaño del código, asociando ambos elementos a versiones comparables para fortalecer la interpretación de los indicadores de densidad.
- Diferenciar los indicadores de cobertura, éxito de ejecución, cantidad de escenarios y gestión de hallazgos, evitando contabilizar las ejecuciones de una misma colección como conjuntos independientes de pruebas.
- Revisar periódicamente los riesgos residuales, sus prioridades de intervención y las acciones recomendadas conforme evolucionen las funcionalidades y las condiciones de ejecución.
- Establecer mecanismos de seguimiento de las acciones de mejoramiento mediante responsables, plazos, criterios de aceptación y evidencias de verificación.

Las oportunidades identificadas constituyen propuestas de mejoramiento futuro y no deben interpretarse como actividades implementadas durante la Unidad 3.

Su ejecución progresiva permitiría ampliar el alcance de las verificaciones, reducir los riesgos residuales y fortalecer la capacidad del proyecto para detectar regresiones, prevenir defectos y conservar evidencias confiables durante su evolución.


### 13.3. Reflexión técnica

La experiencia desarrollada durante la Unidad 3 permitió comprender que el aseguramiento de la calidad del software no depende exclusivamente del número de pruebas ejecutadas, del porcentaje de cobertura alcanzado ni de la ausencia de fallos durante una ejecución determinada. Una estrategia efectiva requiere integrar diferentes técnicas de verificación, criterios de aceptación, mecanismos de automatización y procedimientos de evaluación crítica.

**Aprendizaje sobre el diseño y la complementariedad de las pruebas**

La utilización de JUnit, Mockito y MockMvc permitió reconocer la importancia de evaluar el comportamiento de los componentes desde diferentes niveles de abstracción. Mientras que las pruebas unitarias facilitaron el aislamiento de las reglas de negocio, las pruebas de API permitieron verificar el comportamiento de los controladores, las estructuras de respuesta y las restricciones de entrada.

El incremento de 15 a 55 pruebas automatizadas representó una ampliación significativa de las verificaciones disponibles. Sin embargo, la experiencia permitió reconocer que el valor de una suite de pruebas no reside únicamente en su tamaño, sino también en la pertinencia de los escenarios, la calidad de las aserciones y la capacidad de identificar comportamientos incorrectos.

Asimismo, la combinación de escenarios positivos y negativos permitió comprender que una respuesta HTTP de error puede representar un resultado satisfactorio de la prueba cuando corresponde al comportamiento esperado ante una condición inválida.

**Aprendizaje sobre la interpretación de la cobertura**

Los resultados obtenidos mediante JaCoCo permitieron reconocer la utilidad de los indicadores de cobertura estructural para identificar componentes que requieren verificaciones adicionales.

La comparación entre Swagger/OpenAPI y la colección Postman permitió complementar esta perspectiva mediante la evaluación de la cobertura de las operaciones documentadas de la API.

Aunque se alcanzó una cobertura del 100 % en la capa de servicios y en las operaciones documentadas de la API, estos indicadores representan dimensiones diferentes del proceso de aseguramiento de la calidad.

La cobertura estructural permite identificar qué elementos del código fueron ejecutados, mientras que la cobertura de endpoints permite determinar qué operaciones documentadas fueron ejercitadas mediante solicitudes de prueba.

En consecuencia, alcanzar valores elevados de cobertura no garantiza que todas las reglas de negocio, combinaciones de datos, condiciones de seguridad o estados posibles del sistema hayan sido evaluados.

**Aprendizaje sobre automatización y reutilización de datos**

La incorporación de la variable dinámica material_id permitió comprender la importancia de diseñar colecciones de pruebas capaces de reutilizar información generada durante la ejecución.

La captura del identificador devuelto por la API y su utilización en seis solicitudes posteriores representó una mejora frente a la repetición manual de valores en diferentes operaciones.

Sin embargo, esta experiencia también permitió identificar que la reutilización de datos introduce dependencias entre solicitudes y exige considerar el estado inicial de la aplicación, las precondiciones del flujo y los mecanismos de limpieza de los recursos utilizados.

La conservación de un identificador predefinido en la solicitud inicial evidenció que la automatización implementada todavía puede fortalecerse mediante estrategias de generación de datos únicos y aislamiento entre ejecuciones.

Por tanto, el diseño de pruebas automatizadas debe considerar no solamente la ejecución satisfactoria de los escenarios, sino también su mantenibilidad, independencia y capacidad de reproducción.

**Aprendizaje sobre reproducibilidad e integración continua**

La ejecución de la misma colección mediante Postman Runner y Newman permitió reconocer la importancia de disponer de mecanismos de verificación que no dependan exclusivamente de interfaces gráficas.

La coincidencia de los resultados agregados, correspondientes a 30 solicitudes y 73 validaciones exitosas por ejecución, aportó evidencia favorable sobre la reproducibilidad de la colección dentro de las condiciones locales evaluadas.

No obstante, esta coincidencia no representa la ejecución de conjuntos independientes de escenarios ni garantiza resultados equivalentes en ambientes diferentes.

La utilización de GitHub Actions permitió comprender el valor de ejecutar verificaciones automatizadas durante la evolución del código y conservar artefactos que faciliten el seguimiento de los resultados.

La integración futura de Newman al workflow permitiría complementar las verificaciones Maven y ampliar la detección automatizada de regresiones en los contratos de la API.

**Aprendizaje sobre gestión de defectos y configuración**

La documentación de los hallazgos permitió reconocer la importancia de establecer mecanismos de seguimiento que incluyan la descripción de las deficiencias, su severidad, las medidas correctivas y las evidencias de verificación.

La existencia de validaciones pendientes relacionadas con DEF-001 y DEF-002 permitió comprender que una corrección implementada en una capa de la aplicación no necesariamente garantiza la protección de todas las rutas de ejecución.

Asimismo, la identificación del defecto DEF-004 demostró que los errores de configuración pueden impedir la ejecución de una aplicación, incluso cuando sus funcionalidades han sido verificadas satisfactoriamente.

Por esta razón, el aseguramiento de la calidad debe abarcar tanto el código fuente como las dependencias, los archivos de configuración y las condiciones del entorno de ejecución.

La ausencia de evidencias históricas de ejecución fallida para algunos hallazgos también permitió reconocer la necesidad de documentar los defectos desde el momento de su detección y conservar información suficiente para demostrar su reproducción y posterior corrección.

**Aprendizaje sobre indicadores de calidad y gestión de riesgos**

La incorporación de indicadores adicionales permitió ampliar la evaluación del proyecto más allá de los resultados tradicionales de ejecución y cobertura.

La estimación descriptiva de 8,82 hallazgos históricos por cada 1.000 líneas físicas de código Java permitió reconocer la importancia de establecer criterios metodológicos claros antes de interpretar indicadores relacionados con defectos.

Esta experiencia evidenció que la utilidad de una métrica depende de la calidad de los datos utilizados, la consistencia de sus criterios de medición y la correspondencia entre las versiones del software evaluadas.

Por tanto, el indicador calculado debe interpretarse como una referencia histórica descriptiva y no como una medida formal de defectos activos ni como una garantía de calidad del producto.

La identificación de 15 riesgos residuales permitió complementar los resultados cuantitativos mediante una evaluación cualitativa de las limitaciones existentes y las acciones recomendadas para su tratamiento.

**Aprendizaje sobre trazabilidad, documentación y protección de la información**

La conservación de capturas de pantalla, reportes JSON, resultados de cobertura y registros de integración continua permitió comprender que las evidencias constituyen un componente fundamental del proceso de aseguramiento de la calidad.

El uso de Git y GitHub facilitó la trazabilidad de las modificaciones y la organización del trabajo mediante mecanismos de control de versiones.

Asimismo, la revisión preventiva de los reportes de Newman permitió reconocer que los archivos de evidencia pueden contener información que requiere mecanismos de protección antes de su publicación.

Aunque dentro del alcance revisado no se identificó información sensible, esta comprobación no sustituye una auditoría de seguridad ni elimina la necesidad de aplicar procedimientos de sanitización y gestión de secretos en proyectos que utilicen datos reales.

La documentación técnica debe mantenerse actualizada, verificable y coherente con las versiones del código y de las herramientas utilizadas, diferenciando claramente los resultados obtenidos de las actividades propuestas como mejoras futuras.

**Reflexión integradora**

En conjunto, las actividades desarrolladas durante la Unidad 3 permitieron consolidar una visión integral del aseguramiento de la calidad, fundamentada en la prevención de defectos, la automatización de verificaciones, la trazabilidad de resultados, la gestión de riesgos y el mejoramiento continuo.

Los resultados obtenidos evidencian avances satisfactorios dentro del alcance funcional y académico evaluado. Sin embargo, la calidad del software debe entenderse como un proceso continuo que requiere adaptar las estrategias de prueba conforme evolucionan las funcionalidades, los requisitos y las condiciones de operación.

El principal aprendizaje consiste en reconocer que una estrategia de aseguramiento de la calidad debe combinar resultados cuantitativos con análisis cualitativos, evidencias verificables y decisiones metodológicas fundamentadas, evitando interpretar los indicadores de manera aislada o atribuir al producto garantías que excedan el alcance de las pruebas realizadas.
---


## 14. Recomendaciones de mejora

A partir de los resultados obtenidos, los hallazgos documentados, los indicadores adicionales de calidad, los riesgos residuales y las lecciones aprendidas durante la Unidad 3, se propone un plan de mejoramiento continuo orientado al fortalecimiento de la calidad, la automatización, la mantenibilidad, la seguridad, la reproducibilidad y la trazabilidad del proyecto BiblioUni.

Las acciones propuestas buscan atender las limitaciones identificadas durante las verificaciones funcionales y estructurales, fortalecer los mecanismos de prevención de defectos y ampliar progresivamente el alcance de la estrategia de aseguramiento de la calidad.

Para facilitar su seguimiento, se asigna un identificador individual a cada acción de mejora y se establece su relación con los riesgos residuales documentados en la Tabla 18.

**Tabla 19. Plan de mejora continua y criterios propuestos de seguimiento.**

| ID | Acción de mejora | Riesgo relacionado | Prioridad | Indicador propuesto | Criterio de cumplimiento propuesto |
|---|---|---|---|---|---|
| AM-01 | Incorporar validaciones defensivas directamente en la capa de servicios. | R-01 | Alta | Porcentaje de escenarios de validación directa ejecutados satisfactoriamente. | Verificar el 100 % de los escenarios definidos para DEF-001 y DEF-002. |
| AM-02 | Fortalecer las pruebas de entradas nulas, valores inválidos y límites de longitud. | R-01, R-12 | Alta | Porcentaje de casos límite definidos y verificados. | Ejecutar satisfactoriamente todos los casos límite incluidos en el diseño de pruebas. |
| AM-03 | Integrar Newman en el workflow de GitHub Actions. | R-05 | Alta | Número de solicitudes y validaciones de contrato ejecutadas automáticamente. | Ejecutar satisfactoriamente las 30 solicitudes y 73 validaciones de la colección actual en las integraciones configuradas. |
| AM-04 | Automatizar la generación y conservación de reportes Newman como artefactos de integración continua. | R-05, R-09 | Alta | Porcentaje de ejecuciones con reporte disponible. | Conservar un reporte estructurado por cada ejecución del workflow de pruebas de contrato, incluyendo las ejecuciones fallidas cuando sea técnicamente posible. |
| AM-05 | Establecer mecanismos de protección de la rama main. | R-05, R-07 | Alta | Porcentaje de integraciones sujetas a verificaciones obligatorias. | Configurar las verificaciones requeridas antes de autorizar integraciones a la rama principal. |
| AM-06 | Fortalecer la revisión de archivos de configuración y dependencias, especialmente pom.xml. | R-07 | Alta | Número de errores de configuración detectados durante la construcción. | Verificar el procesamiento correcto de Maven y la integridad de la configuración antes de integrar modificaciones. |
| AM-07 | Estandarizar las versiones de las herramientas y los requisitos del entorno de ejecución. | R-08 | Media | Porcentaje de herramientas requeridas con versiones y requisitos documentados. | Mantener documentadas las versiones y condiciones necesarias para reproducir las ejecuciones. |
| AM-08 | Incorporar pruebas de mutación. | R-04 | Media | Porcentaje de mutantes eliminados. | Establecer una línea base de mutación y definir posteriormente un umbral de aceptación fundamentado. |
| AM-09 | Implementar pruebas de seguridad y análisis de vulnerabilidades. | R-02 | Alta | Número de vulnerabilidades identificadas y porcentaje de tratamiento. | Evaluar los riesgos de seguridad aplicables y establecer acciones de tratamiento según su severidad. |
| AM-10 | Implementar pruebas formales de rendimiento, carga y estrés. | R-06 | Media | Latencia, capacidad de procesamiento y tasa de errores bajo carga. | Definir escenarios y umbrales de aceptación antes de ejecutar las pruebas de rendimiento. |
| AM-11 | Incorporar pruebas de concurrencia. | R-03 | Media | Porcentaje de escenarios concurrentes ejecutados satisfactoriamente. | Verificar la consistencia de los datos y el comportamiento esperado en los escenarios simultáneos definidos. |
| AM-12 | Mantener un registro formal de defectos asociado a versiones específicas del software. | R-14, R-15 | Alta | Porcentaje de hallazgos con información de trazabilidad completa. | Documentar identificador, versión, severidad, evidencia, corrección y resultado de verificación para cada nuevo hallazgo. |
| AM-13 | Establecer controles de revisión y sanitización de reportes de ejecución. | R-09 | Alta | Porcentaje de reportes revisados antes de su publicación. | Revisar todos los reportes destinados a publicación y tratar cualquier información sensible identificada. |
| AM-14 | Implementar mecanismos de generación de identificadores únicos en las pruebas de contrato. | R-10 | Media | Número de conflictos asociados a identificadores predefinidos. | Sustituir el identificador fijo de creación inicial por un mecanismo controlado de generación de identificadores únicos. |
| AM-15 | Fortalecer las precondiciones y la limpieza de datos del flujo dinámico. | R-03, R-10, R-11 | Media | Porcentaje de ejecuciones consecutivas satisfactorias bajo condiciones controladas. | Verificar la preparación, reutilización y limpieza de datos sin interferencias entre las ejecuciones evaluadas. |
| AM-16 | Automatizar la comparación entre Swagger/OpenAPI y la colección Postman. | R-12 | Media | Porcentaje de operaciones documentadas con solicitudes de prueba. | Mantener la cobertura del 100 % de las operaciones documentadas e identificar automáticamente operaciones sin cobertura. |
| AM-17 | Ampliar los escenarios positivos y negativos asociados a cada operación de la API. | R-12, R-13 | Media | Porcentaje de escenarios definidos y ejecutados por operación. | Verificar los escenarios establecidos según las reglas de negocio y los criterios de aceptación correspondientes. |
| AM-18 | Estandarizar los criterios de medición de densidad de defectos. | R-14 | Media | Disponibilidad de mediciones de defectos y tamaño de código correspondientes a una misma versión. | Establecer una línea base metodológicamente consistente antes de realizar comparaciones de densidad. |
| AM-19 | Fortalecer la conservación de evidencias históricas de detección y corrección de defectos. | R-15 | Media | Porcentaje de nuevos defectos con evidencias de reproducción y verificación posterior. | Conservar las evidencias disponibles de las ejecuciones fallidas y de las verificaciones posteriores a cada corrección. |
| AM-20 | Mantener actualizada la documentación técnica y la trazabilidad de las evidencias. | R-08, R-09, R-15 | Media | Porcentaje de referencias internas y evidencias disponibles y verificables. | Verificar la correspondencia entre el código, las instrucciones de ejecución, los reportes y las evidencias publicadas. |

*Nota. Elaboración propia a partir de los resultados de las pruebas, los hallazgos documentados, los indicadores adicionales de calidad, las lecciones aprendidas y los riesgos residuales identificados durante la Unidad 3. Los identificadores AM-01 a AM-20 corresponden a acciones de mejora propuestas. Las prioridades y los criterios de cumplimiento constituyen referencias para su implementación y seguimiento futuro, y no representan actividades completamente ejecutadas ni compromisos previamente establecidos por el docente.*

El plan de mejoramiento continuo comprende 20 acciones orientadas a fortalecer las verificaciones funcionales, la automatización de pruebas, la gestión de configuraciones, la protección de la información, la medición de calidad y la trazabilidad de los resultados.

La relación entre las acciones propuestas y los riesgos residuales permite establecer una referencia para orientar las decisiones de mejoramiento y evaluar posteriormente la eficacia de las medidas implementadas.

### 14.1. Priorización de las acciones de mejora

La priorización de las acciones propuestas se fundamenta en el análisis cualitativo de los riesgos residuales, las limitaciones identificadas durante las pruebas, los hallazgos documentados y las necesidades de fortalecimiento de la estrategia de aseguramiento de la calidad del proyecto BiblioUni.

Los criterios considerados para establecer las prioridades incluyen el impacto potencial sobre las funcionalidades, la integridad de los datos, la seguridad de la información, la continuidad de las verificaciones automatizadas, la reproducibilidad de las pruebas y la trazabilidad de los resultados.

**Tabla 19A. Distribución de las acciones de mejora según su prioridad.**

| Prioridad | Número de acciones | Porcentaje | Identificadores |
|---|---:|---:|---|
| Alta | 9 | 45,00 % | AM-01, AM-02, AM-03, AM-04, AM-05, AM-06, AM-09, AM-12 y AM-13 |
| Media | 11 | 55,00 % | AM-07, AM-08, AM-10, AM-11, AM-14, AM-15, AM-16, AM-17, AM-18, AM-19 y AM-20 |
| Baja | 0 | 0,00 % | No se asignaron acciones a esta categoría. |
| **Total** | **20** | **100,00 %** | **AM-01 a AM-20** |

*Nota. Elaboración propia a partir de las acciones propuestas en la Tabla 19. Los porcentajes se calcularon dividiendo el número de acciones de cada categoría entre el total de 20 acciones y multiplicando el resultado por 100. La distribución representa una priorización cualitativa de las recomendaciones y no una estimación de la probabilidad de ocurrencia de los riesgos.*

#### 14.1.1. Acciones de prioridad alta

Las nueve acciones de prioridad alta, equivalentes al 45,00 % del plan de mejoramiento continuo, se orientan principalmente a fortalecer las validaciones funcionales, prevenir regresiones, proteger la información, garantizar la integridad de las configuraciones y mejorar la trazabilidad de los defectos.

Las acciones AM-01 y AM-02 buscan fortalecer las validaciones defensivas y completar las verificaciones pendientes relacionadas con los hallazgos DEF-001 y DEF-002, especialmente en la capa de servicios.

Las acciones AM-03, AM-04 y AM-05 se orientan al fortalecimiento de la integración continua mediante la incorporación futura de Newman, la conservación automatizada de reportes y el establecimiento de verificaciones obligatorias para las integraciones a la rama principal.

La implementación de Newman dentro de GitHub Actions constituye una oportunidad relevante, considerando que la colección ya fue ejecutada satisfactoriamente desde la línea de comandos y dispone de mecanismos funcionales de generación de reportes estructurados.

Esta integración deberá contemplar la preparación del entorno, el inicio controlado del servidor BiblioUni, la verificación de su disponibilidad, la ejecución de la colección, la evaluación de los resultados, la revisión de la información contenida en los reportes y su conservación como artefactos del workflow.

La acción AM-06 busca prevenir inconvenientes relacionados con los archivos de configuración y las dependencias, considerando la experiencia obtenida durante la identificación y corrección del defecto DEF-004.

La acción AM-09 se clasifica como prioritaria debido a la necesidad de ampliar las verificaciones relacionadas con la seguridad de la aplicación y el tratamiento de posibles vulnerabilidades.

Finalmente, las acciones AM-12 y AM-13 buscan fortalecer el registro formal de defectos, la trazabilidad de las correcciones y la protección de la información contenida en los reportes de ejecución.

#### 14.1.2. Acciones de prioridad media

Las once acciones de prioridad media, equivalentes al 55,00 % del plan, se orientan a ampliar progresivamente el alcance de las verificaciones, fortalecer la reproducibilidad y mejorar los mecanismos de medición y documentación.

Las acciones AM-07 y AM-08 buscan estandarizar las condiciones del entorno de ejecución y complementar la cobertura estructural mediante pruebas de mutación.

Las acciones AM-10 y AM-11 se orientan a evaluar el comportamiento de la aplicación bajo condiciones de carga, estrés y concurrencia, dimensiones que no fueron verificadas formalmente durante el alcance actual.

Las acciones AM-14 y AM-15 buscan fortalecer la generación de datos de prueba, reducir la dependencia de identificadores predefinidos y mejorar el control de las precondiciones y la limpieza de recursos utilizados durante las ejecuciones.

Las acciones AM-16 y AM-17 buscan automatizar la comparación entre Swagger/OpenAPI y la colección Postman, así como ampliar los escenarios de prueba asociados a cada operación documentada.

Las acciones AM-18, AM-19 y AM-20 se orientan al fortalecimiento metodológico de los indicadores de defectos, la conservación de evidencias históricas y la actualización permanente de la documentación técnica.

La clasificación de estas acciones como prioridad media no implica que carezcan de importancia. Su implementación deberá considerar las necesidades del proyecto, los recursos disponibles y la evolución de las funcionalidades y los riesgos.

#### 14.1.3. Secuencia propuesta de implementación

Para facilitar la ejecución progresiva del plan de mejoramiento continuo, se propone organizar las acciones en tres etapas.

**Tabla 19B. Secuencia propuesta para la implementación de las acciones de mejora.**

| Etapa | Enfoque | Acciones relacionadas | Resultado esperado |
|---|---|---|---|
| Etapa 1. Fortalecimiento de controles fundamentales. | Validaciones defensivas, integridad de configuraciones, seguridad, gestión de defectos y protección de información. | AM-01, AM-02, AM-06, AM-09, AM-12 y AM-13. | Fortalecimiento de los controles asociados a los riesgos prioritarios. |
| Etapa 2. Automatización y reproducibilidad. | Integración continua, conservación de reportes, protección de ramas, estandarización del entorno y gestión de datos de prueba. | AM-03, AM-04, AM-05, AM-07, AM-14, AM-15 y AM-16. | Mayor reproducibilidad, trazabilidad y capacidad de detección automatizada de regresiones. |
| Etapa 3. Ampliación y evaluación de la estrategia de calidad. | Mutación, rendimiento, concurrencia, ampliación de escenarios, medición de defectos y documentación. | AM-08, AM-10, AM-11, AM-17, AM-18, AM-19 y AM-20. | Ampliación del alcance de las verificaciones y fortalecimiento de los indicadores de calidad. |

*Nota. Elaboración propia. Las etapas representan una secuencia orientativa de implementación y no un cronograma aprobado. Las acciones podrán ejecutarse de manera paralela o modificar su orden según las dependencias técnicas, los recursos disponibles y la evolución de los riesgos.*

La secuencia propuesta permite atender inicialmente los controles fundamentales, continuar con el fortalecimiento de la automatización y ampliar posteriormente las dimensiones de evaluación de la calidad.

La priorización deberá revisarse periódicamente, considerando los resultados de las nuevas pruebas, los cambios en la arquitectura, la identificación de nuevos defectos y la evolución de los requisitos funcionales y no funcionales.

En consecuencia, el plan de mejoramiento continuo debe entenderse como un instrumento dinámico de gestión de la calidad y no como una clasificación definitiva de las necesidades del proyecto.

### 14.2. Seguimiento y evaluación de las mejoras

El seguimiento de las acciones propuestas deberá realizarse mediante indicadores verificables, registros de ejecución, evidencias documentales y criterios de aceptación que permitan evaluar su implementación y contribución al fortalecimiento de la calidad del proyecto BiblioUni.

Para facilitar este proceso, se propone utilizar los resultados obtenidos durante la Unidad 3 como referencia inicial, diferenciando los indicadores actualmente disponibles de aquellos que requieren nuevas actividades de medición.

#### 14.2.1. Indicadores de seguimiento

**Tabla 19C. Indicadores propuestos para el seguimiento del plan de mejoramiento continuo.**

| ID | Indicador de seguimiento | Situación de referencia | Criterio futuro propuesto | Evidencia de verificación |
|---|---|---|---|---|
| IS-01 | Tasa de éxito de las pruebas automatizadas Maven. | 55 de 55 pruebas exitosas (100 %). | Mantener el 100 % de éxito en las pruebas de regresión definidas. | Reportes Surefire y registros Maven. |
| IS-02 | Cobertura estructural de la capa de servicios. | 100 % de cobertura de líneas. | Cumplir el mínimo académico y configurado del 60 %, procurando conservar el nivel alcanzado. | Reporte JaCoCo y resultado de la regla de cobertura. |
| IS-03 | Cobertura global de ramas. | 100 % de las ramas instrumentadas. | Procurar mantener la cobertura alcanzada y justificar las variaciones. | Reporte JaCoCo. |
| IS-04 | Cobertura global de líneas. | 98,97 %. | Mantener o mejorar la cobertura de referencia, considerando los cambios funcionales. | Reporte JaCoCo. |
| IS-05 | Tasa de éxito de las validaciones de contrato. | 73 de 73 validaciones exitosas por ejecución. | Mantener el 100 % de éxito en las validaciones definidas. | Resultados de Postman Runner y Newman. |
| IS-06 | Cobertura de operaciones documentadas de la API. | 7 de 7 operaciones cubiertas (100 %). | Mantener la cobertura del 100 % de las operaciones documentadas conforme evolucione la API. | Especificación OpenAPI y comparación con la colección Postman. |
| IS-07 | Tasa de éxito del flujo de reutilización dinámica de datos. | 16 de 16 validaciones exitosas (100 %). | Mantener el éxito de las validaciones del flujo dinámico y ampliar sus escenarios cuando corresponda. | Reportes Newman y revisión de variables de colección. |
| IS-08 | Reproducibilidad de las pruebas de contrato. | Coincidencia de 30 solicitudes y 73 validaciones exitosas entre Postman Runner y Newman en el entorno local evaluado. | Obtener resultados funcionales equivalentes en ejecuciones realizadas bajo condiciones controladas. | Reportes de ejecución y registros del entorno. |
| IS-09 | Automatización de las pruebas de contrato en integración continua. | Newman ejecutado localmente; integración al workflow pendiente. | Incorporar la ejecución automatizada de Newman en las integraciones configuradas. | Registros y configuración de GitHub Actions. |
| IS-10 | Disponibilidad de reportes estructurados de ejecución. | Dos reportes JSON de Newman conservados. | Conservar los reportes correspondientes a las ejecuciones programadas, incluyendo las fallidas cuando sea técnicamente posible. | Archivos JSON y artefactos de integración continua. |
| IS-11 | Seguimiento de las correcciones implementadas. | Cuatro hallazgos con correcciones implementadas dentro del alcance documentado. | Verificar las correcciones mediante criterios de aceptación y evidencias específicas. | Registro de defectos, pruebas y control de versiones. |
| IS-12 | Validaciones directas pendientes en la capa de servicios. | Dos hallazgos pendientes de verificación directa: DEF-001 y DEF-002. | Completar las verificaciones pendientes antes de considerar su cierre definitivo. | Pruebas unitarias y registro de verificación de defectos. |
| IS-13 | Densidad de defectos. | Referencia histórica descriptiva de 8,82 hallazgos por cada 1.000 líneas físicas de código Java actual. | Establecer una línea base que relacione defectos y tamaño del código correspondientes a una misma versión. | Registro versionado de defectos y medición del código fuente. |
| IS-14 | Seguimiento de riesgos residuales. | 15 riesgos identificados y priorizados cualitativamente. | Revisar periódicamente los riesgos y actualizar su valoración según las medidas implementadas. | Matriz de riesgos actualizada. |
| IS-15 | Revisión preventiva de información sensible. | Dos reportes JSON revisados dentro del alcance documentado. | Revisar todos los reportes destinados a publicación y tratar la información sensible identificada. | Registros de revisión y sanitización de evidencias. |
| IS-16 | Evaluación de seguridad. | Sin pruebas formales de seguridad dentro del alcance actual. | Definir escenarios de seguridad y criterios de tratamiento de vulnerabilidades. | Reportes de seguridad y registros de tratamiento. |
| IS-17 | Evaluación de rendimiento. | Sin línea base formal de rendimiento. | Establecer escenarios, métricas y umbrales de aceptación antes de realizar comparaciones. | Reportes de pruebas de carga, estrés y rendimiento. |
| IS-18 | Evaluación de concurrencia. | Sin pruebas formales de concurrencia. | Definir y verificar escenarios de operaciones simultáneas y consistencia de datos. | Reportes de pruebas concurrentes. |
| IS-19 | Efectividad de las aserciones mediante pruebas de mutación. | Sin línea base de mutación. | Establecer una medición inicial y definir criterios de aceptación fundamentados. | Reportes de herramientas de mutación. |
| IS-20 | Integridad y trazabilidad de la documentación técnica. | Documentación, capturas y reportes conservados en el repositorio. | Mantener la correspondencia entre las versiones del código, las pruebas, los reportes y las instrucciones de ejecución. | Revisión documental, enlaces y registros Git. |

*Nota. Elaboración propia a partir de los resultados obtenidos durante la Unidad 3 y las acciones propuestas en la Tabla 19. Los criterios futuros constituyen referencias de seguimiento y no metas previamente aprobadas. Los indicadores sin línea base formal requieren actividades adicionales de medición antes de establecer comparaciones cuantitativas.*

#### 14.2.2. Procedimiento propuesto de seguimiento

Para evaluar la implementación progresiva de las acciones de mejora, se propone aplicar el siguiente procedimiento:

1. Seleccionar las acciones de mejora considerando su prioridad, los riesgos asociados y las dependencias técnicas.
2. Definir los responsables, recursos, plazos y criterios de aceptación antes de iniciar cada acción.
3. Registrar la situación inicial y las evidencias disponibles correspondientes a la versión del software evaluada.
4. Implementar las modificaciones mediante mecanismos de control de versiones que permitan conservar su trazabilidad.
5. Ejecutar las pruebas y verificaciones correspondientes a las modificaciones realizadas.
6. Comparar los resultados obtenidos con los criterios de aceptación previamente definidos.
7. Documentar los hallazgos, las desviaciones, las medidas correctivas y las evidencias de verificación.
8. Actualizar el estado de las acciones de mejora y revisar la valoración de los riesgos residuales.
9. Verificar la coherencia de la documentación técnica y la protección de la información contenida en las evidencias.
10. Revisar periódicamente el plan de mejoramiento continuo y ajustar las prioridades conforme evolucionen las necesidades del proyecto.

#### 14.2.3. Criterios para evaluar el estado de las acciones

Para facilitar el seguimiento de las recomendaciones, se propone establecer categorías que permitan diferenciar el avance de implementación de la verificación efectiva de los resultados.

**Tabla 19D. Estados propuestos para el seguimiento de las acciones de mejora.**

| Estado | Descripción | Evidencia requerida |
|---|---|---|
| Pendiente | Acción identificada que todavía no ha iniciado su implementación. | Registro de la recomendación y su justificación. |
| Planificada | Acción con alcance, recursos, responsables y criterios de aceptación definidos. | Plan de implementación documentado. |
| En ejecución | Acción cuya implementación se encuentra en desarrollo. | Registros de avance, modificaciones y evidencias parciales. |
| Implementada, pendiente de verificación | Acción cuya modificación técnica fue realizada, pero requiere comprobaciones adicionales. | Evidencia de implementación y plan de verificación pendiente. |
| Verificada y cerrada | Acción cuyos criterios de aceptación fueron comprobados satisfactoriamente y cuyo cierre fue documentado. | Resultados de pruebas, evidencias de verificación y registro de cierre. |
| Reabierta | Acción que requiere nuevas intervenciones debido a resultados insatisfactorios, regresiones o cambios en las condiciones evaluadas. | Registro de la desviación y justificación de la reapertura. |

*Nota. Elaboración propia. Los estados corresponden a una propuesta de gestión futura de las acciones de mejora. Su aplicación deberá fundamentarse en evidencias verificables y no exclusivamente en la declaración de que una modificación fue realizada.*

La clasificación propuesta permite diferenciar las actividades planificadas, las modificaciones implementadas y las acciones cuyo cumplimiento ha sido efectivamente verificado.

Esta distinción resulta especialmente relevante para evitar el cierre prematuro de hallazgos y para garantizar que las mejoras introducidas respondan a los criterios de aceptación establecidos.

#### 14.2.4. Evaluación de la eficacia de las acciones de mejora

La evaluación de la eficacia deberá considerar tanto el cumplimiento de los criterios definidos para cada acción como su contribución al tratamiento de los riesgos asociados.

Para este propósito, se recomienda considerar los siguientes criterios:

- Cumplimiento de los criterios de aceptación establecidos antes de la implementación.
- Conservación de resultados satisfactorios en las pruebas de regresión.
- Disponibilidad de evidencias suficientes para reproducir y verificar los resultados.
- Reducción de las limitaciones técnicas que motivaron la acción de mejora.
- Actualización de la valoración de los riesgos residuales relacionados.
- Identificación de posibles efectos no deseados o nuevas deficiencias introducidas durante la implementación.
- Coherencia entre las modificaciones realizadas, los indicadores obtenidos y la documentación técnica.
- Sostenibilidad de las mejoras conforme evolucionen las funcionalidades y las condiciones de ejecución.

La eficacia de una acción no deberá establecerse exclusivamente a partir de su implementación técnica. Será necesario verificar que los resultados obtenidos respondan a los objetivos definidos y aporten evidencia suficiente sobre el tratamiento de las limitaciones identificadas.

En aquellos casos en los que no exista una línea base comparable, será necesario establecer previamente las condiciones de medición y los criterios de evaluación correspondientes.

El seguimiento sistemático de las recomendaciones permitirá consolidar una estrategia de mejoramiento continuo fundamentada en la prevención de defectos, la automatización, la gestión de riesgos, la trazabilidad y la evaluación objetiva de los resultados.

Finalmente, el plan propuesto constituye una herramienta orientativa para la evolución futura de BiblioUni. Su implementación deberá ajustarse a los recursos disponibles, las necesidades del proyecto y los requisitos funcionales y no funcionales que se establezcan posteriormente.

---


## 15. Conclusiones

1. La implementación de la suite automatizada de BiblioUni permitió ejecutar satisfactoriamente 55 pruebas, sin fallos, errores ni omisiones, alcanzando una tasa de éxito del 100 %. En comparación con las 15 pruebas automatizadas de la Unidad 2, se incorporaron 40 pruebas adicionales, lo que representa un crecimiento relativo del 266,67 % y evidencia una ampliación significativa de las verificaciones disponibles.

2. Las 32 nuevas pruebas de API REST mediante MockMvc permitieron evaluar los dos controladores de la aplicación, las operaciones GET, POST, PUT y DELETE, las estructuras JSON, las restricciones de entrada y los comportamientos esperados ante escenarios positivos y negativos. La implementación de cinco métodos de prueba parametrizados contribuyó a ampliar la evaluación de diferentes valores de entrada, reducir la duplicación de código y favorecer la mantenibilidad de la suite.

3. La cobertura del 100 % de las líneas de código de la capa de servicios superó en 40 puntos porcentuales el requisito académico mínimo del 60 %. Adicionalmente, la cobertura global alcanzó el 98 % de instrucciones, el 100 % de ramas y el 98,97 % de líneas, proporcionando evidencia favorable sobre la amplitud de las verificaciones estructurales realizadas. Estos resultados no garantizan, por sí solos, la ausencia de defectos ni la evaluación exhaustiva de todas las condiciones posibles.

4. La colección Postman permitió ejecutar 30 solicitudes y 73 validaciones exitosas, sin fallos, superando en un 50 % el requisito mínimo de 20 solicitudes establecido en la actividad académica. La evaluación de la API REST en funcionamiento complementó las verificaciones realizadas mediante JUnit, Mockito y MockMvc, fortaleciendo la comprobación de los contratos HTTP y las estructuras de respuesta.

5. La ejecución de la colección mediante Newman 6.2.3 permitió reproducir los resultados agregados obtenidos en Postman Runner, tanto antes como después de incorporar las variables dinámicas. Cada ejecución evaluada registró 30 solicitudes, 73 validaciones exitosas y una tasa de éxito del 100 %. Esta coincidencia aporta evidencia favorable sobre la reproducibilidad de la colección en las condiciones locales verificadas, sin representar conjuntos independientes de escenarios ni garantizar resultados equivalentes en todos los ambientes.

6. La incorporación de la variable dinámica de colección material_id permitió capturar automáticamente el identificador devuelto por la API y reutilizarlo en seis solicitudes posteriores. Las 16 validaciones correspondientes al flujo dinámico fueron ejecutadas satisfactoriamente, demostrando la funcionalidad de la transferencia de información entre las operaciones relacionadas. No obstante, la dependencia de un identificador inicial predefinido y del orden de ejecución constituye una oportunidad de mejoramiento en la generación y el aislamiento de los datos de prueba.

7. La comparación entre la especificación Swagger/OpenAPI y la colección Postman permitió verificar que las siete operaciones documentadas de la API REST contaban con solicitudes de prueba, alcanzando una cobertura de endpoints del 100 %, sin operaciones documentadas pendientes de cobertura. Este indicador complementa la cobertura estructural obtenida mediante JaCoCo, aunque no representa una comprobación exhaustiva de todas las reglas de negocio o combinaciones de datos asociadas a cada operación.

8. La distribución de los resultados HTTP permitió identificar 11 solicitudes con respuestas exitosas de la familia 2xx y 19 solicitudes con respuestas esperadas de la familia 4xx, equivalentes al 36,67 % y al 63,33 % de las solicitudes, respectivamente. La totalidad de las validaciones asociadas fue satisfactoria, lo que permitió comprobar comportamientos esperados ante operaciones válidas, entradas inválidas, conflictos y recursos inexistentes. No se registraron respuestas HTTP 5xx durante la ejecución analizada.

9. La generación, validación y conservación de dos reportes estructurados en formato JSON mediante Newman fortaleció la trazabilidad y la disponibilidad de evidencias de ejecución. La revisión preventiva de los reportes permitió verificar los elementos analizados relacionados con encabezados, cookies, direcciones del servidor, cuerpos de solicitud y respuestas, sin identificar información sensible dentro del alcance revisado. Esta comprobación no sustituye una auditoría formal de seguridad.

10. La configuración de GitHub Actions permitió automatizar la compilación, la ejecución de las pruebas Maven, la verificación de los criterios de cobertura y la conservación de los reportes correspondientes. La disponibilidad del badge de integración continua en el README complementó la visualización del estado reportado por el workflow de la rama principal. La incorporación de Newman a este mecanismo de integración continua permanece como una oportunidad de mejora futura, debido a que las pruebas de contrato fueron ejecutadas localmente.

11. La gestión de hallazgos permitió documentar cuatro deficiencias técnicas, correspondientes a tres hallazgos históricos relacionados con las validaciones del código Java y un defecto de configuración del archivo pom.xml. Se implementaron medidas correctivas dentro del alcance documentado; sin embargo, los hallazgos DEF-001 y DEF-002 requieren verificaciones directas adicionales en la capa de servicios antes de considerar su cierre definitivo. Asimismo, se reconocieron las limitaciones derivadas de la ausencia de evidencias históricas de ejecución fallida para algunos hallazgos.

12. La identificación y corrección del defecto DEF-004 permitió restablecer el funcionamiento del entorno local de ejecución, afectado por una inconsistencia en la estructura XML del archivo pom.xml. El inicio satisfactorio del servidor y la posterior ejecución exitosa de Newman aportaron evidencia de la corrección realizada. Esta experiencia permitió reconocer que el aseguramiento de la calidad debe abarcar tanto el código funcional como las configuraciones, dependencias y condiciones del entorno.

13. La incorporación de indicadores adicionales permitió ampliar el análisis cuantitativo de la calidad mediante una referencia descriptiva de 8,82 hallazgos históricos por cada 1.000 líneas físicas de código Java actual, calculada a partir de tres hallazgos históricos y 340 líneas físicas. Debido a que el numerador y el denominador corresponden a referencias temporales diferentes, este indicador no constituye una medición convencional de densidad de defectos de una misma versión ni representa la cantidad de defectos activos del producto. Su utilización permitió reconocer la importancia de establecer criterios metodológicos consistentes para futuras mediciones.

14. La identificación y priorización cualitativa de 15 riesgos residuales permitió complementar los resultados cuantitativos mediante el reconocimiento de las limitaciones técnicas, metodológicas y operativas del proyecto. Esta evaluación proporcionó una base para orientar las recomendaciones de mejoramiento y reconocer que los resultados satisfactorios de las pruebas no eliminan la necesidad de gestionar los riesgos existentes.

15. La documentación de 24 aspectos positivos, 24 oportunidades de mejora y ocho dimensiones de reflexión técnica permitió consolidar los aprendizajes adquiridos durante la Unidad 3. A partir de estos resultados se estructuró un plan de mejoramiento continuo compuesto por 20 acciones propuestas, distribuidas en tres etapas y complementadas con 20 indicadores de seguimiento. Este plan constituye una referencia para la evolución futura del proyecto y no representa actividades adicionales ya implementadas.

16. El proceso desarrollado permitió comprender que el aseguramiento de la calidad del software requiere integrar actividades de prevención de defectos, diseño de pruebas, automatización, análisis de cobertura, validación de contratos, control de versiones, gestión de riesgos y conservación de evidencias verificables. La incorporación futura de pruebas de seguridad, rendimiento, concurrencia y mutación, junto con la automatización de Newman en GitHub Actions, permitirá ampliar progresivamente el alcance de las verificaciones y fortalecer la capacidad de detección de regresiones.

En conclusión, BiblioUni presenta resultados satisfactorios dentro del alcance funcional y académico evaluado. Los resultados documentados evidencian el cumplimiento de los requisitos cuantitativos relacionados con la cantidad de pruebas, las solicitudes de contrato y la cobertura mínima de la capa de servicios, así como avances adicionales en la cobertura de operaciones documentadas, la reutilización dinámica de datos y la trazabilidad de las evidencias.

La combinación de pruebas unitarias, pruebas de API REST, validaciones de contrato, análisis de cobertura, integración continua, gestión de hallazgos y evaluación crítica de los riesgos proporciona una base técnica favorable para la evolución del proyecto.

No obstante, los resultados deben interpretarse considerando las condiciones de ejecución, las limitaciones metodológicas y las verificaciones pendientes. El aseguramiento de la calidad debe mantenerse como un proceso continuo, orientado a la prevención de defectos, la evaluación objetiva de los resultados y el mejoramiento progresivo del software.

---


## 16. Referencias

Apache Software Foundation. (s. f.). *Maven Surefire Plugin*. https://maven.apache.org/surefire/maven-surefire-plugin/

Duarte Arias, M. E. (2026). *BiblioUni_Unidad2* [Repositorio de código fuente]. GitHub. https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2

GitHub. (s. f.). *GitHub Actions documentation*. https://docs.github.com/en/actions

International Software Testing Qualifications Board. (2024). *Certified Tester Foundation Level syllabus* (Version 4.0.1). https://istqb.org/

JaCoCo. (s. f.). *JaCoCo Java Code Coverage Library*. https://www.jacoco.org/jacoco/

JUnit Team. (s. f.). *JUnit 5 user guide*. https://junit.org/junit5/docs/current/user-guide/

Microsoft. (2026, 12 de agosto). *What is PowerShell?* Microsoft Learn. https://learn.microsoft.com/en-us/powershell/scripting/overview?view=powershell-5.1

Mockito. (s. f.). *Mockito framework*. https://site.mockito.org/

Node.js. (s. f.). *About this documentation*. https://nodejs.org/api/documentation.html

npm. (s. f.). *npm documentation*. https://docs.npmjs.com/

OpenAPI Initiative. (2026, 10 de septiembre). *OpenAPI Specification* (Version 3.2.1). https://spec.openapis.org/oas/v3.2.1.html

Postman. (s. f.-a). *Newman CLI overview*. https://learning.postman.com/docs/reference/newman-cli/command-line-integration-with-newman/

Postman. (s. f.-b). *Newman: The CLI companion for Postman* [Repositorio de código fuente]. GitHub. https://github.com/postmanlabs/newman

Postman. (s. f.-c). *Postman Learning Center*. https://learning.postman.com/

Postman. (s. f.-d). *Store and reuse values using variables*. https://learning.postman.com/docs/use/send-requests/variables/variables/

Spring. (s. f.). *MockMvc*. https://docs.spring.io/spring-framework/reference/testing/mockmvc.html

Springdoc. (s. f.). *Springdoc-openapi documentation*. https://springdoc.org/

Uniempresarial. (s. f.-a). *Pruebas de software. Unidad 3: Implementación de pruebas* [Material académico].

Uniempresarial. (s. f.-b). *Suite de pruebas completa e informe final de calidad de BiblioUni* [Guía de actividad académica].

---

**Fin del informe final de calidad — BiblioUni, Unidad 3.**
