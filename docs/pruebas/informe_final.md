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

Se utilizaron JUnit 5, Mockito, MockMvc, Maven, Postman, Newman, JaCoCo y GitHub Actions para evaluar las funcionalidades implementadas en los módulos de materiales, préstamos y multas.

Como actividad complementaria de validación, se ejecutó la colección de Postman mediante Newman 6.2.3, obteniendo resultados consistentes con la ejecución previa realizada en Postman Runner. Esta ejecución permitió generar un reporte estructurado en formato JSON, favoreciendo la reproducibilidad, trazabilidad y conservación de las evidencias de prueba.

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
| Solicitudes ejecutadas mediante Newman | 30 |
| Validaciones exitosas mediante Newman | 73 |
| Validaciones fallidas mediante Newman | 0 |
| Tasa de éxito de las validaciones Newman | 100 % |
| Reporte de ejecución Newman | JSON generado y validado |
| Cobertura global de instrucciones | 98 % |
| Cobertura global de ramas | 100 % |
| Cobertura de la capa de servicios | 100 % |
| Integración continua | Exitosa |

*Nota. Elaboración propia a partir de los resultados obtenidos mediante Maven, JaCoCo, Postman, Newman y GitHub Actions. Las ejecuciones de Postman y Newman corresponden a la misma colección de pruebas ejecutada en momentos diferentes; por tanto, sus resultados no representan casos de prueba independientes adicionales.*

Los resultados evidencian el cumplimiento del umbral mínimo de cobertura establecido para la capa de servicios y una ejecución satisfactoria de las pruebas implementadas. Asimismo, la ejecución mediante Newman fortalece la reproducibilidad de las validaciones de contrato y proporciona evidencia estructurada de los resultados obtenidos.

No obstante, estos resultados no garantizan la ausencia absoluta de defectos fuera del alcance evaluado. La ejecución de Newman se realizó en un entorno local y constituye una actividad complementaria a la integración continua implementada mediante GitHub Actions.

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

Las pruebas se concentraron en las funcionalidades disponibles en la implementación académica de BiblioUni.

**Tabla 2. Alcance funcional de las pruebas.**

| Módulo | Funcionalidades evaluadas |
|---|---|
| Materiales | Consulta, creación, actualización, eliminación y disponibilidad. |
| Préstamos | Solicitudes de préstamo y validación de condiciones de negocio. |
| Multas | Consulta y cálculo según los escenarios implementados. |
| API REST | Códigos HTTP, estructura JSON y validación de solicitudes. |
| Servicios | Reglas de negocio, escenarios positivos y negativos. |
| Pruebas de contrato | Ejecución de 30 solicitudes y 73 validaciones mediante Postman Runner y Newman en el entorno local. |
| Cobertura de código | Evaluación de instrucciones, ramas, líneas y métodos mediante JaCoCo. |
| Integración continua | Compilación, ejecución de pruebas Maven, verificación de cobertura y generación de reportes mediante GitHub Actions. |
| Gestión de evidencias | Conservación de capturas, reportes de ejecución, archivo JSON de Newman e historial de modificaciones en Git. |

*Nota. Elaboración propia con base en las funcionalidades implementadas y las evidencias de ejecución del proyecto.*

### 3.1. Exclusiones

No se realizaron pruebas exhaustivas de seguridad, concurrencia, carga, estrés, persistencia en bases de datos externas, mutación ni compatibilidad entre navegadores.

La ejecución de las pruebas de contrato mediante Postman Runner y Newman se realizó en el entorno local. La incorporación de Newman al workflow de GitHub Actions no forma parte del alcance implementado durante esta actividad.

Los tiempos de respuesta registrados durante las ejecuciones de Postman y Newman tienen carácter descriptivo y no constituyen resultados de pruebas formales de rendimiento.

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
| Apache Maven 3.9.6 | Compilación, ejecución y verificación de pruebas en el entorno local. |
| JaCoCo 0.8.13 | Medición de cobertura de código. |
| Postman | Diseño y ejecución de pruebas funcionales y de contrato de API. |
| Newman 6.2.3 | Ejecución automatizada de colecciones Postman desde la línea de comandos y generación de reportes JSON. |
| Node.js 26.14.0 | Entorno de ejecución utilizado para Newman. |
| npm 11.21.3 | Gestor de paquetes utilizado para la instalación de Newman. |
| Git | Control de versiones y trazabilidad de cambios. |
| GitHub Actions | Automatización de integración continua. |
| Visual Studio Code | Desarrollo y documentación. |

*Nota. Elaboración propia a partir de la configuración tecnológica del proyecto y las versiones verificadas durante la ejecución local de las pruebas.*


La implementación de las pruebas automatizadas se fundamentó en las capacidades de JUnit 5 para la definición y ejecución de casos de prueba, Mockito para la simulación de dependencias y MockMvc para la evaluación de solicitudes HTTP en aplicaciones Spring (JUnit Team, s. f.; Mockito, s. f.; Spring, s. f.).

La ejecución de las pruebas mediante Maven y la medición de la cobertura de código se apoyaron en las funcionalidades documentadas de Maven Surefire Plugin y JaCoCo, respectivamente (Apache Software Foundation, s. f.; JaCoCo, s. f.).

Las pruebas de contrato se desarrollaron mediante Postman y su ejecución complementaria desde la línea de comandos se realizó con Newman, utilizando Node.js y npm como componentes del entorno de ejecución e instalación (Node.js, s. f.; npm, s. f.; Postman, s. f.-a, s. f.-b, s. f.-c).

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
12. Consolidación de las evidencias técnicas para la entrega final.

Se utilizaron técnicas de partición de equivalencia, valores límite, pruebas negativas y verificación de reglas de negocio. Adicionalmente, se evaluaron los códigos de estado HTTP, la estructura de las respuestas JSON y los contratos definidos para los servicios REST.

La ejecución complementaria mediante Newman permitió comprobar la reproducibilidad de las pruebas de contrato sin depender de la interfaz gráfica de Postman. Esta actividad se realizó contra el servidor local de BiblioUni, disponible en `http://localhost:8080`, y permitió conservar los resultados en un archivo JSON estructurado.

La automatización mediante GitHub Actions y la ejecución local mediante Newman constituyen mecanismos complementarios de aseguramiento de la calidad. En el alcance actual, Newman no forma parte del flujo de integración continua.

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
| Tamaño del reporte JSON | 230.887 bytes |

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

**Tabla 11C. Resultados de la revisión preventiva de información sensible del reporte JSON.**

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

**Tabla 11B. Comparación de resultados de las ejecuciones de pruebas de contrato.**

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

*Nota. Elaboración propia a partir de dos ejecuciones independientes de la misma colección de pruebas. Los resultados no deben sumarse como casos de prueba diferentes.*

#### 8.3.5. Interpretación técnica

La coincidencia de los resultados obtenidos mediante Postman Runner y Newman evidencia la reproducibilidad de las validaciones de contrato en las condiciones locales evaluadas.

Las respuestas HTTP correspondientes a escenarios negativos, incluidos los códigos de estado 400, fueron evaluadas de acuerdo con los resultados esperados definidos en la colección. Por tanto, dichas respuestas no representan fallos cuando cumplen las validaciones establecidas.

La generación del reporte JSON fortalece la trazabilidad, auditabilidad y conservación de las evidencias, facilitando futuras revisiones y ejecuciones de regresión.

Las diferencias observadas en los tiempos de respuesta corresponden a mediciones realizadas en ejecuciones locales distintas. No constituyen evidencia suficiente para establecer mejoras de rendimiento ni conclusiones sobre capacidad, concurrencia o escalabilidad.

Finalmente, la ejecución mediante Newman representa una ampliación de la automatización local de las pruebas de contrato. Su incorporación al flujo de integración continua de GitHub Actions se mantiene como una oportunidad de mejora futura.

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
| Pruebas parametrizadas | 2 | Al menos 2 | Cumplido |

*Nota. Elaboración propia con base en los objetivos de la actividad y las evidencias de ejecución.*

Como complemento a los criterios establecidos en la actividad académica, se verificaron los siguientes indicadores adicionales de automatización y trazabilidad.

**Tabla 16A. Cumplimiento de actividades complementarias de aseguramiento de la calidad.**

| Criterio complementario | Meta propuesta | Resultado | Evaluación |
|---|---:|---:|---|
| Ejecución de la colección mediante Newman | 30 solicitudes | 30 solicitudes | Cumplido |
| Validaciones exitosas mediante Newman | 73 | 73 | Cumplido |
| Validaciones fallidas mediante Newman | 0 | 0 | Cumplido |
| Generación del reporte JSON | 1 | 1 | Cumplido |
| Verificación de integridad del reporte JSON | Satisfactoria | Satisfactoria | Cumplido |
| Diferencia entre tasas de éxito de Postman y Newman | 0 puntos porcentuales | 0 puntos porcentuales | Cumplido |

*Nota. Elaboración propia a partir de las actividades complementarias realizadas durante la consolidación de las evidencias finales. Estos indicadores amplían los criterios originales de la actividad académica.*

### 11.3. Interpretación de los indicadores

Los resultados reflejan un incremento en la amplitud de las verificaciones automatizadas y el cumplimiento de las metas cuantitativas establecidas para la Unidad 3.

La cobertura de la capa de servicios alcanzó el 100 %, superando en 40 puntos porcentuales el umbral mínimo establecido del 60 %. Asimismo, las 30 solicitudes de Postman superaron en un 50 % el requisito mínimo de 20 solicitudes.

La ejecución complementaria mediante Newman obtuvo una tasa de éxito del 100 %, coincidente con la ejecución previa realizada mediante Postman Runner. Esta concordancia de resultados agregados aporta evidencia favorable sobre la reproducibilidad de las pruebas de contrato en las condiciones locales evaluadas.

La generación y validación del reporte JSON fortalecen la trazabilidad de los resultados y facilitan la revisión posterior de las solicitudes, respuestas y validaciones ejecutadas.

Las 73 validaciones de Postman y las 73 validaciones de Newman no deben contabilizarse como 146 casos de prueba diferentes, debido a que corresponden a dos ejecuciones de la misma colección.

No se calcula una tasa de efectividad de detección de defectos, debido a que no se dispone de información sobre defectos escapados a producción. Tampoco se presenta una densidad formal de defectos por líneas de código, al no contar con una medición específica de las líneas de código fuente y un inventario completo de defectos confirmados.

Finalmente, los indicadores obtenidos representan el comportamiento del sistema dentro del alcance funcional evaluado y no constituyen una garantía absoluta de calidad, seguridad, rendimiento o ausencia de defectos.

---


## 12. Análisis crítico del proceso

La implementación de la suite de pruebas permitió fortalecer la confiabilidad de las funcionalidades evaluadas y establecer mecanismos de verificación reproducibles, mediante la combinación de pruebas unitarias, pruebas de API, validaciones de contrato, análisis de cobertura e integración continua.

La utilización complementaria de Newman permitió ampliar la automatización de las pruebas de contrato, reducir la dependencia de la interfaz gráfica de Postman y generar evidencias estructuradas que facilitan la trazabilidad y revisión de los resultados.

**Tabla 17. Análisis crítico del proceso de aseguramiento de calidad.**

| Aspecto | Fortaleza | Limitación |
|---|---|---|
| Pruebas unitarias | Aislamiento y verificación de reglas de negocio. | No reproducen todas las interacciones reales. |
| MockMvc | Verificación de contratos HTTP y validaciones de datos de entrada. | Las dependencias simuladas pueden ocultar defectos de integración. |
| JaCoCo | Identificación de código no ejecutado y medición objetiva de cobertura. | La cobertura no garantiza la calidad de las aserciones ni la ausencia de defectos. |
| Postman | Evaluación funcional y contractual de la API en ejecución. | Los resultados corresponden al entorno local. |
| Newman | Ejecución reproducible de la colección mediante línea de comandos y generación automatizada de reportes. | Requiere un entorno configurado y un servidor disponible; no está integrado al workflow actual. |
| Reporte JSON | Conservación de resultados estructurados y fortalecimiento de la trazabilidad. | Requiere mecanismos de almacenamiento, revisión y protección de información potencialmente sensible. |
| GitHub Actions | Ejecución automatizada y reproducible de las pruebas Maven. | La colección Postman y su ejecución mediante Newman no forman parte del workflow actual. |
| Git | Trazabilidad de modificaciones y control de versiones. | No todos los hallazgos cuentan con evidencias históricas RED. |
| Validación de datos | Restricciones declarativas en el modelo y validación de solicitudes HTTP. | Posibilidad de omitir validaciones mediante llamadas directas al servicio. |
| Gestión de configuración | Identificación y corrección del defecto XML del archivo pom.xml. | La detección del defecto ocurrió durante la preparación del entorno local. |

*Nota. Elaboración propia a partir de la evaluación técnica del proceso, los resultados de ejecución y las evidencias recopiladas durante la Unidad 3.*

### 12.1. Riesgos residuales

**Tabla 18. Riesgos residuales y acciones recomendadas.**

| Riesgo | Impacto potencial | Acción recomendada |
|---|---|---|
| Validación insuficiente en servicios | Inconsistencia de datos. | Incorporar validaciones defensivas en la capa de servicios. |
| Ausencia de pruebas exhaustivas de seguridad | Exposición a vulnerabilidades. | Implementar pruebas específicas de seguridad. |
| Ausencia de pruebas de concurrencia | Inconsistencia en operaciones simultáneas. | Evaluar escenarios concurrentes. |
| Cobertura estructural sin evaluación de mutaciones | Defectos no detectados a pesar de una cobertura elevada. | Incorporar pruebas de mutación. |
| Ejecución de Newman fuera del flujo de integración continua | Regresiones de contrato no detectadas automáticamente ante cambios en el repositorio. | Integrar Newman en GitHub Actions. |
| Ausencia de pruebas formales de rendimiento | Capacidad desconocida bajo condiciones de carga. | Incorporar pruebas de carga y estrés. |
| Errores en archivos de configuración | Interrupción de la compilación, ejecución o despliegue de la aplicación. | Mantener verificaciones automatizadas de compilación y revisión de cambios en archivos de configuración. |
| Dependencia del entorno local para las pruebas de contrato | Diferencias de comportamiento entre ambientes de ejecución. | Estandarizar las versiones de herramientas y las condiciones de ejecución. |
| Almacenamiento de reportes con información potencialmente sensible | Exposición accidental de datos, credenciales o información de las solicitudes y respuestas. | Revisar y sanitizar los reportes antes de incorporarlos al repositorio. |

*Nota. Los riesgos corresponden a escenarios potenciales y limitaciones identificadas durante el proceso de aseguramiento de la calidad. Su inclusión no implica que se hayan materializado en el sistema evaluado.*

### 12.2. Análisis de reproducibilidad y trazabilidad

La ejecución de la misma colección mediante Postman Runner y Newman permitió obtener resultados coincidentes en los indicadores agregados: 30 solicitudes ejecutadas, 73 validaciones exitosas y una tasa de éxito del 100 % en ambos casos.

Estos resultados aportan evidencia favorable sobre la reproducibilidad de las pruebas de contrato bajo las condiciones locales evaluadas. Sin embargo, no permiten garantizar que el comportamiento sea idéntico en otros sistemas operativos, ambientes de despliegue o configuraciones de infraestructura.

La generación del reporte JSON mediante Newman representa una mejora en la trazabilidad del proceso, al permitir conservar información estructurada sobre las solicitudes, respuestas y validaciones ejecutadas.

La incorporación futura de Newman al flujo de GitHub Actions permitiría ampliar la detección automatizada de regresiones de contrato y reducir la necesidad de iniciar manualmente las ejecuciones locales.

### 12.3. Análisis de la gestión de defectos y configuración

La identificación del defecto DEF-004 evidenció la importancia de verificar los archivos de configuración del proyecto, además de evaluar las funcionalidades de la aplicación.

Una modificación aparentemente menor, como la presencia de una línea vacía antes de la declaración XML del archivo pom.xml, impidió que Maven procesara correctamente la configuración e iniciara el servidor local.

La identificación de la causa raíz, la aplicación de una corrección específica y la verificación posterior mediante la ejecución de Newman permitieron restablecer el funcionamiento del entorno de pruebas.

Este hallazgo demuestra que el aseguramiento de la calidad debe considerar tanto el comportamiento funcional del software como la integridad de sus configuraciones, dependencias y mecanismos de ejecución.

### 12.4. Valoración integral de los resultados

Los resultados obtenidos evidencian un fortalecimiento de las prácticas de aseguramiento de la calidad del proyecto BiblioUni, sustentado en los siguientes aspectos:

- Ampliación de la suite de pruebas automatizadas.
- Cumplimiento y superación de los objetivos cuantitativos de cobertura.
- Validación funcional y contractual de los servicios REST.
- Automatización de pruebas mediante integración continua.
- Ejecución complementaria de pruebas de contrato mediante Newman.
- Generación de evidencias estructuradas en formato JSON.
- Identificación, documentación y seguimiento de defectos y deficiencias.
- Conservación de evidencias mediante control de versiones.

No obstante, una tasa de éxito del 100 % debe interpretarse dentro del alcance de las pruebas implementadas y no como una garantía absoluta de calidad.

La cobertura de código, las pruebas funcionales y las validaciones de contrato constituyen indicadores complementarios que deben analizarse conjuntamente. Ninguno de estos indicadores, de manera aislada, permite garantizar la ausencia total de defectos.

Por tanto, el proceso de aseguramiento de la calidad debe mantenerse como una actividad continua, orientada a la prevención de defectos, la detección temprana de regresiones y el mejoramiento progresivo del software.

---

## 13. Lecciones aprendidas

### 13.1. Aspectos que funcionaron adecuadamente

- La separación entre controladores y servicios facilitó las pruebas aisladas.
- Mockito permitió simular dependencias y controlar escenarios.
- MockMvc facilitó la evaluación de solicitudes HTTP sin desplegar un servidor completo.
- Las pruebas parametrizadas redujeron la duplicación de código.
- JaCoCo permitió identificar áreas que requerían pruebas adicionales.
- Postman complementó las verificaciones automatizadas mediante solicitudes reales.
- Newman permitió ejecutar la colección de pruebas desde la línea de comandos, reduciendo la dependencia de la interfaz gráfica de Postman.
- La generación del reporte JSON facilitó la conservación y revisión de evidencias estructuradas.
- La coincidencia de los resultados agregados de Postman y Newman aportó evidencia favorable sobre la reproducibilidad de las pruebas de contrato.
- GitHub Actions proporcionó un mecanismo reproducible de integración continua.
- Git permitió conservar la trazabilidad de las modificaciones.
- La identificación y corrección del defecto de configuración del archivo pom.xml permitió comprender la importancia de verificar la integridad de los archivos de configuración.
- La revisión de las versiones de las herramientas y las variables de entorno facilitó la resolución de inconvenientes técnicos durante la ejecución local.

### 13.2. Aspectos por mejorar

- Diseñar pruebas negativas desde las primeras etapas de desarrollo.
- Documentar los defectos inmediatamente después de su detección.
- Conservar evidencias de pruebas fallidas y posteriores correcciones.
- Incorporar pruebas de valores límite y entradas nulas de manera sistemática.
- Validar reglas de negocio en todas las capas correspondientes.
- Integrar la ejecución de Newman dentro del workflow de GitHub Actions.
- Automatizar la generación y conservación de los reportes de pruebas de contrato como artefactos de integración continua.
- Estandarizar las versiones de las herramientas y documentar los requisitos del entorno de ejecución.
- Fortalecer la revisión de los archivos de configuración antes de integrar modificaciones al repositorio.
- Verificar que los reportes de ejecución no contengan información sensible antes de su publicación.
- Complementar la cobertura estructural con pruebas de mutación.

### 13.3. Reflexión técnica

La experiencia permitió comprender que la calidad del software no depende exclusivamente del número de pruebas ni del porcentaje de cobertura alcanzado.

Una estrategia efectiva requiere combinar pruebas funcionales, análisis de riesgos, trazabilidad, automatización y evaluación crítica de los resultados.

La ejecución complementaria mediante Newman permitió reconocer la importancia de disponer de mecanismos de prueba independientes de las interfaces gráficas, capaces de generar resultados estructurados y facilitar futuras ejecuciones de regresión.

Asimismo, la detección del defecto DEF-004 demostró que los errores de configuración pueden impedir la ejecución de una aplicación, incluso cuando sus funcionalidades han sido verificadas satisfactoriamente. Por esta razón, el aseguramiento de la calidad debe abarcar tanto el código fuente como las dependencias, los archivos de configuración y los entornos de ejecución.

La experiencia también permitió reconocer que la documentación de evidencias debe realizarse de manera sistemática, verificable y transparente, diferenciando los resultados efectivamente obtenidos de las actividades propuestas como mejoras futuras.

La incorporación temprana de estas prácticas facilita la identificación de inconsistencias, fortalece la mantenibilidad del software y reduce el riesgo de regresiones durante la evolución del sistema.

En conclusión, las actividades desarrolladas durante la Unidad 3 permitieron consolidar una visión integral del aseguramiento de la calidad, fundamentada en la prevención de defectos, la automatización de verificaciones, la trazabilidad de resultados y el mejoramiento continuo.

---

## 14. Recomendaciones de mejora

A partir de los resultados obtenidos, los defectos identificados, las limitaciones del alcance y las lecciones aprendidas durante la Unidad 3, se propone un plan de mejora continua orientado al fortalecimiento de la calidad, la automatización, la mantenibilidad y la trazabilidad del proyecto BiblioUni.

**Tabla 19. Plan de mejora continua.**

| Acción | Prioridad | Indicador propuesto |
|---|---|---|
| Incorporar validaciones defensivas en servicios. | Alta | Rechazo de entradas inválidas mediante pruebas unitarias. |
| Completar y verificar sistemáticamente las pruebas de entradas nulas y longitud máxima. | Alta | Cobertura de los casos límite definidos. |
| Integrar Newman en el workflow de GitHub Actions. | Alta | Ejecución automatizada de las 30 solicitudes y 73 validaciones de contrato en cada integración configurada. |
| Automatizar la generación y conservación de reportes Newman como artefactos de integración continua. | Alta | Disponibilidad de un reporte JSON por cada ejecución del workflow de pruebas de contrato. |
| Establecer protección de la rama main. | Alta | Integraciones sujetas a verificaciones exitosas. |
| Fortalecer la revisión de archivos de configuración, especialmente pom.xml. | Alta | Procesamiento exitoso de Maven y ausencia de errores de sintaxis XML en las integraciones. |
| Estandarizar las versiones de las herramientas y los requisitos del entorno de ejecución. | Media | Documentación actualizada de las versiones y dependencias utilizadas. |
| Incorporar pruebas de mutación. | Media | Medición del porcentaje de mutantes eliminados. |
| Implementar pruebas de seguridad. | Media | Registro y tratamiento de vulnerabilidades identificadas. |
| Incorporar pruebas de rendimiento. | Media | Medición de latencia, capacidad y comportamiento bajo carga. |
| Implementar pruebas de concurrencia. | Media | Verificación del comportamiento ante operaciones simultáneas. |
| Mantener un registro formal de defectos. | Alta | Trazabilidad entre defecto, evidencia, prueba, corrección y verificación. |
| Establecer controles de revisión y sanitización de reportes de ejecución. | Alta | Verificación de ausencia de credenciales y datos sensibles antes de publicar evidencias. |

*Nota. Elaboración propia a partir del análisis crítico, los riesgos residuales y los resultados de las pruebas ejecutadas. Las acciones corresponden a recomendaciones futuras y no se presentan como actividades completamente implementadas.*

### 14.1. Priorización de las acciones de mejora

Las acciones de prioridad alta se orientan principalmente a prevenir regresiones, fortalecer la validación de datos, garantizar la integridad de la configuración del proyecto y mejorar la trazabilidad de las pruebas.

La integración de Newman en GitHub Actions constituye una de las principales oportunidades de mejora, considerando que la colección ya fue ejecutada satisfactoriamente desde la línea de comandos y dispone de un mecanismo funcional de generación de reportes JSON.

La implementación futura de esta integración deberá contemplar el inicio controlado del servidor BiblioUni, la verificación de su disponibilidad, la ejecución de la colección, la evaluación de los resultados y la conservación de los reportes como artefactos del workflow.

Las acciones de prioridad media se orientan a ampliar el alcance de la evaluación mediante pruebas de seguridad, rendimiento, concurrencia y mutación, complementando las verificaciones funcionales y estructurales existentes.

### 14.2. Seguimiento y evaluación de las mejoras

Se recomienda realizar un seguimiento periódico de las acciones propuestas mediante indicadores verificables, registros de ejecución y evidencias documentales.

Como criterios de seguimiento se propone:

- Mantener una tasa de éxito del 100 % en las pruebas de regresión definidas.
- Conservar una cobertura mínima del 60 % en la capa de servicios, procurando mantener el nivel del 100 % alcanzado durante la Unidad 3.
- Verificar la ejecución satisfactoria de las pruebas de contrato ante modificaciones de la API.
- Documentar los defectos identificados y verificar sus correcciones.
- Mantener actualizadas las dependencias y configuraciones del proyecto.
- Conservar reportes de ejecución accesibles, verificables y libres de información sensible.
- Ampliar progresivamente la suite de pruebas conforme evolucionen las funcionalidades del sistema.

El seguimiento de estas recomendaciones permitirá consolidar una estrategia de mejoramiento continuo basada en evidencias, prevención de defectos, automatización y evaluación sistemática de la calidad del software.

---

## 15. Conclusiones

1. La implementación de la suite automatizada de BiblioUni permitió ejecutar satisfactoriamente 55 pruebas, sin fallos, errores ni omisiones, alcanzando una tasa de éxito del 100 %. En comparación con las 15 pruebas automatizadas de la Unidad 2, se obtuvo un crecimiento relativo del 266,67 %, evidenciando una ampliación significativa de los escenarios evaluados.

2. Las 32 nuevas pruebas de API REST mediante MockMvc permitieron evaluar operaciones GET, POST, PUT y DELETE, así como escenarios positivos, negativos, restricciones de entrada y reglas de negocio. La utilización de pruebas parametrizadas contribuyó a reducir la duplicación de código y ampliar las verificaciones.

3. La cobertura del 100 % en la capa de servicios superó en 40 puntos porcentuales el requisito académico mínimo del 60 %. La cobertura global alcanzó el 98 % de instrucciones, el 100 % de ramas y el 98,97 % de líneas, proporcionando evidencia favorable sobre la amplitud de las verificaciones estructurales realizadas.

4. La colección Postman permitió ejecutar 30 solicitudes y 73 validaciones exitosas, sin fallos, superando en un 50 % el requisito mínimo de 20 solicitudes establecido en la actividad académica. Estas pruebas complementaron las verificaciones automatizadas de API mediante la evaluación de los servicios REST en funcionamiento.

5. La ejecución complementaria de la colección mediante Newman 6.2.3 permitió reproducir los resultados agregados obtenidos en Postman Runner, con 30 solicitudes ejecutadas, 73 validaciones exitosas y una tasa de éxito del 100 %. La coincidencia de estos resultados aporta evidencia favorable sobre la reproducibilidad de las pruebas de contrato en las condiciones locales evaluadas.

6. La generación y validación del reporte estructurado en formato JSON fortalecieron la trazabilidad, auditabilidad y conservación de las evidencias de ejecución. Este mecanismo facilita la revisión posterior de los resultados y constituye una base técnica para futuras actividades de automatización de pruebas de contrato.

7. La configuración de GitHub Actions permitió automatizar la compilación, ejecución de pruebas Maven, verificación de cobertura y publicación de reportes, fortaleciendo la reproducibilidad del proceso de integración continua. La incorporación de Newman al workflow se mantiene como una oportunidad de mejora futura.

8. La revisión comparativa del código permitió identificar deficiencias de validación y establecer su trazabilidad con las restricciones implementadas. Se reconocieron las limitaciones de la evidencia histórica y los riesgos residuales asociados con la validación directa en la capa de servicios.

9. La identificación y corrección del defecto DEF-004, relacionado con la estructura XML del archivo pom.xml, permitió restablecer el funcionamiento del entorno local de ejecución. La verificación posterior mediante el inicio exitoso del servidor y la ejecución satisfactoria de Newman evidenció la importancia de incluir los archivos de configuración dentro de las actividades de aseguramiento de la calidad.

10. La documentación de los resultados, el control de versiones y la conservación de evidencias técnicas permitieron establecer una relación verificable entre las actividades realizadas, los indicadores alcanzados, los hallazgos identificados y las oportunidades de mejora.

11. El proceso desarrollado demuestra la importancia de integrar las actividades de aseguramiento de la calidad durante todo el ciclo de vida del software, combinando pruebas automatizadas, validaciones de contrato, análisis de cobertura, gestión de defectos, integración continua y mejoramiento permanente.

12. A pesar de los resultados satisfactorios, se reconoce que una tasa de éxito del 100 % y una cobertura elevada no garantizan la ausencia absoluta de defectos. Las pruebas de seguridad, rendimiento, concurrencia y mutación, así como la integración de Newman en GitHub Actions, representan oportunidades para ampliar el alcance de la estrategia de calidad.

En conclusión, BiblioUni presenta resultados satisfactorios dentro del alcance funcional evaluado y cumple los objetivos cuantitativos establecidos para la Unidad 3. La combinación de pruebas unitarias, pruebas de API, validaciones de contrato, análisis de cobertura, integración continua y documentación de evidencias proporciona una base técnica sólida para la evolución del proyecto y el fortalecimiento progresivo de su estrategia de aseguramiento de la calidad.

---


## 16. Referencias

Apache Software Foundation. (s. f.). *Maven Surefire Plugin*. https://maven.apache.org/surefire/maven-surefire-plugin/

Duarte Arias, M. E. (2026). *BiblioUni_Unidad2* [Repositorio de código fuente]. GitHub. https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2

GitHub. (s. f.). *GitHub Actions documentation*. https://docs.github.com/en/actions

International Software Testing Qualifications Board. (2024). *Certified Tester Foundation Level syllabus* (Version 4.0.1). https://istqb.org/

JaCoCo. (s. f.). *JaCoCo Java Code Coverage Library*. https://www.jacoco.org/jacoco/

JUnit Team. (s. f.). *JUnit 5 user guide*. https://junit.org/junit5/docs/current/user-guide/

Mockito. (s. f.). *Mockito framework*. https://site.mockito.org/

Node.js. (s. f.). *About this documentation*. https://nodejs.org/api/documentation.html

npm. (s. f.). *npm documentation*. https://docs.npmjs.com/

Postman. (s. f.-a). *Install and run Newman*. https://learning.postman.com/docs/collections/using-newman-cli/installing-running-newman

Postman. (s. f.-b). *Newman command reference*. https://learning.postman.com/docs/collections/using-newman-cli/newman-options

Postman. (s. f.-c). *Postman Learning Center*. https://learning.postman.com/

Spring. (s. f.). *MockMvc*. https://docs.spring.io/spring-framework/reference/testing/mockmvc.html

Uniempresarial. (s. f.-a). *Pruebas de software. Unidad 3: Implementación de pruebas* [Material académico].

Uniempresarial. (s. f.-b). *Suite de pruebas completa e informe final de calidad de BiblioUni* [Guía de actividad académica].

---

**Fin del informe final de calidad — BiblioUni, Unidad 3.**


**Fin del informe final de calidad — BiblioUni, Unidad 3.**
