
# BiblioUni — Unidades 2 y 3: Pruebas de Software

[![BiblioUni CI - Suite de pruebas](https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2/actions/workflows/tests.yml/badge.svg?branch=main)](https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2/actions/workflows/tests.yml)

## 1. Descripción del proyecto

BiblioUni es un proyecto académico desarrollado para aplicar estrategias, técnicas y herramientas de aseguramiento de calidad y pruebas de software, como parte de las Unidades 2 y 3 de la asignatura Pruebas de Software de Uniempresarial.

El proyecto utiliza Java 21, Spring Boot y Maven, e incorpora funcionalidades relacionadas con la gestión de materiales bibliográficos, solicitudes de préstamos y consulta de multas.

Durante la Unidad 2 se desarrollaron actividades de planificación, diseño de casos de prueba, pruebas unitarias y desarrollo dirigido por pruebas (TDD).

En la Unidad 3 se amplió la suite de pruebas automatizadas, incorporando pruebas de API REST con MockMvc, validaciones de contrato mediante Postman, análisis de cobertura con JaCoCo e integración continua mediante GitHub Actions.

Como actividad complementaria de la Unidad 3, se ejecutó la colección Postman mediante Newman desde la línea de comandos, obteniendo resultados consistentes con Postman Runner y conservando dos reportes estructurados en formato JSON, correspondientes a las versiones original y actualizada de la colección.

La colección actualizada incorpora la captura y reutilización dinámica de identificadores mediante la variable material_id. Asimismo, se verificó la cobertura del 100 % de las siete operaciones HTTP documentadas en Swagger/OpenAPI, manteniendo 30 solicitudes y 73 validaciones exitosas por ejecución.

**Advertencia académica:** este proyecto corresponde a una implementación de referencia, debido a que no se contó con el código original del Módulo 2. No debe considerarse la implementación original del sistema BiblioUni ni una aplicación lista para producción.

## 2. Objetivos

- Diseñar y documentar casos de prueba mediante técnicas de partición de equivalencia, análisis de valores límite y transición de estados.
- Implementar pruebas automatizadas utilizando JUnit 5 y Mockito.
- Aplicar la metodología TDD mediante las fases RED, GREEN y REFACTOR.
- Implementar pruebas de API REST mediante MockMvc.
- Validar códigos de estado HTTP, estructuras JSON y contratos de respuesta.
- Implementar una colección de pruebas funcionales mediante Postman.
- Medir la cobertura de código utilizando JaCoCo.
- Automatizar la ejecución de pruebas mediante GitHub Actions.
- Documentar los hallazgos, resultados y evidencias del proceso de aseguramiento de calidad.
- Garantizar la trazabilidad del desarrollo mediante Git y GitHub.

## 3. Tecnologías y herramientas utilizadas

| Herramienta | Propósito |
|---|---|
| Java 21 | Lenguaje de programación |
| Spring Boot | Desarrollo de la aplicación y API REST |
| Maven | Gestión de dependencias y construcción |
| JUnit 5 | Ejecución de pruebas automatizadas |
| Mockito | Simulación de dependencias |
| MockMvc | Pruebas de controladores REST |
| Jakarta Bean Validation | Validación de datos de entrada |
| Postman | Pruebas funcionales y de contrato |
| Newman 6.2.3 | Ejecución automatizada de colecciones Postman y generación de reportes JSON |
| Node.js 26.14.0 | Entorno de ejecución utilizado para Newman |
| npm 11.21.3 | Instalación y gestión de paquetes de Node.js |
| JaCoCo | Medición de cobertura de código |
| Swagger / OpenAPI mediante Springdoc 2.8.13 | Documentación de la API y verificación de cobertura de operaciones HTTP |
| GitHub Actions | Integración continua |
| Git y GitHub | Control de versiones y trazabilidad |
| Visual Studio Code | Entorno de desarrollo |

## 4. Estructura del repositorio

- `.github/workflows/`: configuración de integración continua.
- `src/main/java/com/bibliouni/`: código fuente de la aplicación.
- `src/test/java/com/bibliouni/`: suite de pruebas automatizadas.
- `docs/pruebas/`: documentación, informes, colección Postman y evidencias.
- `pom.xml`: configuración de Maven, dependencias y cobertura.
- `README.md`: documentación general del proyecto.

## 5. Requisitos previos

Para ejecutar el proyecto localmente se requiere:

- Java Development Kit (JDK) 21.
- Apache Maven.
- Git.
- Postman para ejecutar las pruebas funcionales de API.
- Node.js y npm para la ejecución complementaria de pruebas mediante Newman.
- Newman 6.2.3 para ejecutar la colección desde la línea de comandos y generar reportes JSON.
- Un navegador web para consultar Swagger y los informes de cobertura.

Verificar las versiones instaladas:

```bash
java -version
mvn -version
git --version
node --version
npm --version
newman --version
```
**Nota para Windows:** si PowerShell restringe la ejecución de scripts, pueden utilizarse los comandos `npm.cmd --version` y `newman.cmd --version`.

## 6. Instalación y ejecución del proyecto

Clonar el repositorio:

```bash
git clone https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2.git
```

Ingresar a la carpeta del proyecto:

```bash
cd BiblioUni_Unidad2
```

Ejecutar la aplicación:

```bash
mvn spring-boot:run
```

La aplicación estará disponible en:

- Servidor local: http://localhost:8080
- Swagger UI: http://localhost:8080/swagger-ui/index.html
- Documentación OpenAPI: http://localhost:8080/v3/api-docs

## 7. Ejecución de las pruebas automatizadas

Para ejecutar la suite de pruebas:

```bash
mvn test
```

Para ejecutar el proceso completo de construcción, pruebas y verificación de cobertura:

```bash
mvn clean verify
```

La suite incluye 55 ejecuciones de pruebas automatizadas, distribuidas de la siguiente manera:

| Tipo de prueba | Cantidad |
|---|---:|
| Pruebas unitarias de servicios | 20 |
| Pruebas directas de controlador | 3 |
| Pruebas de API REST mediante MockMvc | 32 |
| **Total** | **55** |

Las pruebas MockMvc se organizan mediante seis grupos @Nested e incluyen cinco métodos @ParameterizedTest. Los controladores incorporan tres usos de @Valid para la validación declarativa de las solicitudes HTTP.

La suite contempla escenarios positivos, negativos, validaciones de entrada, estructuras JSON y operaciones HTTP GET, POST, PUT y DELETE.

## 8. Resultados consolidados

### 8.1. Resultados de la Unidad 2

| Indicador | Resultado |
|---|---:|
| Casos de prueba diseñados | 15 |
| Pruebas automatizadas ejecutadas | 15 |
| Pruebas fallidas | 0 |
| Errores | 0 |
| Pruebas omitidas | 0 |
| Ciclos TDD documentados | 2 |
| Resultado de Maven | BUILD SUCCESS |

Los casos de prueba diseñados y las pruebas automatizadas representan métricas diferentes. Los casos asociados con funcionalidades no implementadas requieren desarrollo y validación posterior.

### 8.2. Resultados de la Unidad 3

| Indicador | Resultado |
|---|---:|
| Pruebas automatizadas ejecutadas | 55 |
| Pruebas exitosas | 55 |
| Pruebas fallidas | 0 |
| Errores | 0 |
| Pruebas omitidas | 0 |
| Tasa de éxito | 100 % |
| Cobertura global de instrucciones | 98 % |
| Cobertura global de ramas | 100 % |
| Cobertura global de líneas | 98,97 % |
| Pruebas de API REST mediante MockMvc | 32 |
| Métodos de prueba parametrizados | 5 |
| Grupos de pruebas anidados | 6 |
| Cobertura de líneas en servicios | 100 % |
| Cobertura mínima exigida en servicios | 60 % |
| Solicitudes ejecutadas en Postman | 30 |
| Validaciones exitosas en Postman | 73 |
| Validaciones fallidas en Postman | 0 |
| Solicitudes ejecutadas mediante Newman | 30 |
| Validaciones exitosas mediante Newman | 73 |
| Validaciones fallidas mediante Newman | 0 |
| Tasa de éxito de Newman | 100 % |
| Reportes de ejecución Newman | 2 archivos JSON generados y validados |
| Recursos organizados en Postman | 3 |
| Variables de colección | 2 |
| Variables de captura dinámica | 1 |
| Solicitudes que reutilizan el identificador dinámico | 6 |
| Validaciones exitosas del flujo dinámico | 16 de 16 |
| Endpoints documentados en Swagger/OpenAPI | 7 |
| Endpoints cubiertos mediante Postman | 7 |
| Endpoints documentados sin cobertura | 0 |
| Cobertura de endpoints documentados | 100 % |
| Resultado de Maven | BUILD SUCCESS |
| Integración continua | Success |

Las ejecuciones de Postman Runner y Newman, realizadas antes y después de incorporar las variables dinámicas, corresponden a la misma colección de pruebas en diferentes momentos y versiones. Sus resultados no representan conjuntos independientes de escenarios adicionales.

Las 16 validaciones del flujo dinámico forman parte de las 73 validaciones totales. La cobertura de endpoints documentados corresponde a operaciones HTTP y no equivale a la cobertura estructural del código medida mediante JaCoCo.

Los resultados corresponden al alcance funcional implementado y evaluado en esta versión académica del proyecto.

## 9. Cobertura de código con JaCoCo

La cobertura se genera automáticamente mediante:

```bash
mvn clean verify
```

El informe HTML se encuentra en:

`target/site/jacoco/index.html`

### Cobertura por paquete

| Paquete | Instrucciones | Ramas |
|---|---:|---:|
| com.bibliouni | 37 % | No aplica |
| com.bibliouni.controlador | 100 % | 100 % |
| com.bibliouni.servicio | 100 % | 100 % |
| com.bibliouni.modelo | 100 % | No aplica |
| **Cobertura global** | **98 %** | **100 %** |

La capa de servicios alcanzó el 100 % de cobertura de líneas, superando en 40 puntos porcentuales el umbral mínimo del 60 % establecido para la actividad.

La cobertura global de líneas alcanzó el 98,97 %, correspondiente a 96 de 97 líneas ejecutables cubiertas. La cobertura global de ramas alcanzó el 100 %, con 22 de 22 ramas cubiertas.

La cobertura representa el código ejercitado por las pruebas y no implica la ausencia absoluta de defectos.

### Evidencia de cobertura

![Cobertura final de JaCoCo](docs/pruebas/evidencia_jacoco_cobertura_final.png)

## 10. Pruebas funcionales y de contrato con Postman y Newman

La colección BiblioUni API - Unidad 3 contiene 30 solicitudes organizadas por recursos:

| Recurso | Solicitudes |
|---|---:|
| Materiales | 18 |
| Préstamos | 6 |
| Multas | 6 |
| **Total** | **30** |

Las pruebas incluyen escenarios positivos y negativos, validaciones de códigos HTTP, estructuras JSON, propiedades, tipos de datos y comprobaciones de contrato según el tipo de respuesta.

[Consultar colección Postman actualizada](docs/pruebas/BiblioUni.postman_collection.json)

### 10.1. Configuración de variables de colección

| Variable | Valor inicial | Propósito |
|---|---|---|
| `base_url` | `http://localhost:8080` | Centralizar la dirección del servidor local |
| `material_id` | Vacío | Almacenar el identificador obtenido durante la creación del material temporal |

La variable material_id se captura automáticamente mediante un script de pruebas de Postman:

```javascript
pm.collectionVariables.set("material_id", String(j.id));
```

En este fragmento, j corresponde al objeto JSON obtenido de la respuesta de creación del material.

El identificador capturado se reutiliza en seis solicitudes dependientes. El flujo completo, incluyendo la solicitud de creación, comprende siete solicitudes y 16 validaciones exitosas.

![Configuración de variables de colección](docs/pruebas/evidencia_u3_postman_variables_coleccion.png)

![Identificador capturado automáticamente](docs/pruebas/evidencia_u3_postman_variable_id_capturado.png)

### 10.2. Instrucciones de ejecución mediante Postman Runner

1. Iniciar la aplicación mediante `mvn spring-boot:run`.
2. Abrir Postman.
3. Importar la colección actualizada disponible en el repositorio.
4. Verificar que base_url tenga el valor `http://localhost:8080`.
5. Verificar que material_id se encuentre inicialmente vacío.
6. Abrir Collection Runner.
7. Seleccionar las 30 solicitudes, conservando su orden original.
8. Configurar una iteración.
9. Ejecutar la colección completa.
10. Verificar que las 73 validaciones sean exitosas.

Se recomienda reiniciar el servidor antes de cada ejecución completa para restablecer el estado inicial de los datos almacenados en memoria.

### 10.3. Resultados de Postman Runner

| Indicador | Ejecución original | Ejecución actualizada |
|---|---:|---:|
| Solicitudes ejecutadas | 30 | 30 |
| Validaciones exitosas | 73 | 73 |
| Validaciones fallidas | 0 | 0 |
| Tasa de éxito | 100 % | 100 % |

La ejecución actualizada conservó los resultados agregados obtenidos antes de incorporar las variables dinámicas.

![Resultados actualizados de Postman Runner](docs/pruebas/evidencia_u3_postman_variables_dinamicas.png)

[Consultar evidencia histórica de Postman Runner](docs/pruebas/evidencia_u3_29_postman_resultados_exitosos.png)

### 10.4. Ejecución automatizada mediante Newman

Newman permite ejecutar la colección Postman desde la línea de comandos y generar reportes estructurados en formato JSON.

Para instalar la versión utilizada durante las pruebas:

```bash
npm install -g newman@6.2.3
```

En Windows PowerShell, si existen restricciones de ejecución de scripts:

```powershell
npm.cmd install -g newman@6.2.3
```

Iniciar la aplicación en una terminal:

```bash
mvn spring-boot:run
```

Desde una segunda terminal, ubicada en la carpeta raíz del proyecto, verificar que exista la carpeta target. En Windows PowerShell puede crearse mediante:

```powershell
New-Item -ItemType Directory -Path target -Force
```

En sistemas con Bash puede utilizarse:

```bash
mkdir -p target
```

Ejecutar Newman mediante:

```bash
newman run "docs/pruebas/BiblioUni.postman_collection.json" -r cli,json --reporter-json-export "target/reporte_postman_newman_reproduccion.json"
```

En Windows PowerShell puede utilizarse:

```powershell
newman.cmd run "docs/pruebas/BiblioUni.postman_collection.json" -r cli,json --reporter-json-export "target/reporte_postman_newman_reproduccion.json"
```

El reporte de reproducción se genera en target para evitar sobrescribir los reportes históricos y actualizados conservados en docs/pruebas.

Los archivos de target son temporales y pueden eliminarse mediante mvn clean.

Se recomienda reiniciar el servidor antes de ejecutar Newman, especialmente si previamente se ejecutó la colección mediante Postman Runner.

### 10.5. Resultados de Newman

| Indicador | Ejecución original | Ejecución actualizada |
|---|---:|---:|
| Iteraciones | 1 | 1 |
| Solicitudes ejecutadas | 30 | 30 |
| Scripts de pruebas ejecutados | 30 | 30 |
| Validaciones exitosas | 73 | 73 |
| Validaciones fallidas | 0 | 0 |
| Validaciones pendientes | 0 | 0 |
| Tasa de éxito | 100 % | 100 % |

![Resultados de Newman con variables dinámicas](docs/pruebas/evidencia_u3_newman_variables_dinamicas.png)

Reportes estructurados conservados:

- [Reporte JSON de la ejecución original](docs/pruebas/reporte_postman_newman.json)
- [Reporte JSON de la ejecución actualizada](docs/pruebas/reporte_postman_newman_variables_dinamicas.json)
- [Evidencia histórica de ejecución Newman](docs/pruebas/evidencia_u3_newman_resultados.png)

Los dos reportes fueron sometidos a una revisión preventiva de información sensible. No se identificaron credenciales ni datos personales o confidenciales dentro del alcance revisado. Esta comprobación no sustituye una auditoría formal de seguridad.

### 10.6. Cobertura de operaciones documentadas en Swagger/OpenAPI

Se compararon las operaciones HTTP documentadas en `/v3/api-docs` con las solicitudes de la colección Postman, considerando el método HTTP y la ruta normalizada de cada operación.

| Método HTTP | Operación documentada | Solicitudes Postman |
|---|---|---:|
| GET | `/api/materiales` | 1 |
| GET | `/api/materiales/{id}` | 4 |
| POST | `/api/materiales` | 8 |
| PUT | `/api/materiales/{id}` | 3 |
| DELETE | `/api/materiales/{id}` | 2 |
| POST | `/api/prestamos` | 6 |
| GET | `/api/prestamos/multa` | 6 |
| **Total** | **7 operaciones documentadas** | **30** |

| Indicador de cobertura | Resultado |
|---|---:|
| Operaciones documentadas | 7 |
| Operaciones cubiertas | 7 |
| Operaciones sin cobertura | 0 |
| Cobertura de operaciones documentadas | 100 % |

![Verificación de cobertura de endpoints Swagger/OpenAPI](docs/pruebas/evidencia_u3_cobertura_endpoints_swagger.png)

### 10.7. Alcance y limitaciones

- Postman Runner y Newman ejecutan la misma colección; sus resultados no representan conjuntos independientes de escenarios.
- Las 16 validaciones del flujo dinámico forman parte de las 73 validaciones totales.
- La captura dinámica reduce la dependencia de identificadores codificados directamente en las solicitudes posteriores a la creación del material.
- La solicitud inicial de creación conserva un identificador predefinido.
- El flujo depende del orden de ejecución y del estado inicial de los datos.
- La cobertura del 100 % de las operaciones documentadas no implica la evaluación exhaustiva de todos los escenarios posibles.
- Las ejecuciones de Postman Runner y Newman se realizaron localmente.
- La incorporación de Newman a GitHub Actions y la ampliación de las pruebas de seguridad, rendimiento y concurrencia constituyen oportunidades de mejora futura.

Para consultar el análisis detallado de las pruebas, los indicadores y las evidencias, acceder al [informe final de calidad](docs/pruebas/informe_final.md).

## 11. Integración continua con GitHub Actions

El repositorio cuenta con un flujo de integración continua configurado en:

[.github/workflows/tests.yml](.github/workflows/tests.yml)

El flujo automatiza las siguientes actividades:

1. Descarga del código fuente.
2. Configuración de Java 21.
3. Ejecución del comando `mvn clean verify`.
4. Verificación del umbral mínimo de cobertura.
5. Generación del informe JaCoCo.
6. Publicación de los resultados como artefactos.

Los artefactos generados incluyen:

- `reporte-jacoco`: informe de cobertura.
- `resultados-pruebas`: resultados de las pruebas automatizadas.

El badge ubicado al inicio del README permite consultar el estado de integración continua de la rama main.

| Indicador de la ejecución exitosa posterior al PR #11 | Resultado |
|---|---|
| Pruebas ejecutadas | 55 |
| Fallos | 0 |
| Errores | 0 |
| Pruebas omitidas | 0 |
| Verificación de cobertura | Satisfactoria |
| Resultado de Maven | BUILD SUCCESS |
| Artefactos publicados | 2 |
| Estado del workflow | Success |

![Evidencia de integración continua exitosa en main](docs/pruebas/evidencia_u3_ci_main_definitiva.png)

[Consultar historial de GitHub Actions](https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2/actions)

[Consultar ejecución histórica posterior al PR #7](https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2/actions/runs/47464059196)

[Consultar ejecución exitosa posterior al PR #11](https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2/actions/runs/47566671146)

La integración continua comprende las pruebas Maven y la verificación de cobertura mediante JaCoCo. Las ejecuciones de Postman Runner y Newman se realizaron localmente.

## 12. Documentación y evidencias

### Unidad 2

- [Estrategia de pruebas](docs/pruebas/estrategia.md)
- [Plan de pruebas](docs/pruebas/plan_de_pruebas.md)
- [Casos de prueba](docs/pruebas/casos_de_prueba.md)
- [Escenarios funcionales](docs/pruebas/escenarios.md)
- [Análisis de calidad ISO/IEC 25010](docs/pruebas/calidad_iso25010.md)
- [Mapa conceptual](docs/pruebas/mapa_conceptual.png)
- [Evidencias de los ciclos TDD](docs/pruebas/evidencias_tdd.md)

### Unidad 3

#### Informe y pruebas automatizadas

- [Informe final de calidad](docs/pruebas/informe_final.md)
- [Evidencia de las 55 pruebas automatizadas](docs/pruebas/evidencia_mvn_test_55_pruebas.png)
- [Evidencia de cobertura JaCoCo](docs/pruebas/evidencia_jacoco_cobertura_final.png)

#### Postman y Newman: evidencias históricas

- [Resultados originales de Postman Runner](docs/pruebas/evidencia_u3_29_postman_resultados_exitosos.png)
- [Resultados originales de Newman](docs/pruebas/evidencia_u3_newman_resultados.png)
- [Reporte JSON original de Newman](docs/pruebas/reporte_postman_newman.json)

#### Postman y Newman: colección actualizada

- [Colección Postman actualizada](docs/pruebas/BiblioUni.postman_collection.json)
- [Configuración de variables de colección](docs/pruebas/evidencia_u3_postman_variables_coleccion.png)
- [Captura automática del identificador](docs/pruebas/evidencia_u3_postman_variable_id_capturado.png)
- [Resultados actualizados de Postman Runner](docs/pruebas/evidencia_u3_postman_variables_dinamicas.png)
- [Resultados actualizados de Newman](docs/pruebas/evidencia_u3_newman_variables_dinamicas.png)
- [Reporte JSON actualizado de Newman](docs/pruebas/reporte_postman_newman_variables_dinamicas.json)
- [Verificación de cobertura de endpoints Swagger/OpenAPI](docs/pruebas/evidencia_u3_cobertura_endpoints_swagger.png)

#### Integración continua y documentación complementaria

- [Evidencia de integración continua exitosa en main](docs/pruebas/evidencia_u3_ci_main_definitiva.png)
- [Historial de integración continua](https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2/actions)
- [Carpeta completa de documentación y evidencias](docs/pruebas/)

Las evidencias históricas se conservan para garantizar la trazabilidad de las mejoras. Los reportes JSON corresponden a ejecuciones de versiones diferentes de la misma colección y no representan conjuntos independientes de escenarios.

## 13. Control de versiones y trazabilidad

El desarrollo se organizó mediante ramas de trabajo y Pull Requests, conservando el historial de cambios y las verificaciones automatizadas.

### 13.1. Estrategia de integración

Flujo principal utilizado para implementar la suite de pruebas:

`feature/suite-pruebas → develop → main`

Las actualizaciones posteriores de documentación y evidencias se realizaron mediante ramas de trabajo independientes, integradas progresivamente hacia develop y main.

### 13.2. Pull Requests históricos

| Pull Request | Propósito |
|---|---|
| [PR #4](https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2/pull/4) | Implementación de la suite de pruebas e informe final de calidad |
| [PR #5](https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2/pull/5) | Integración de la solución en main |
| [PR #6](https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2/pull/6) | Incorporación de evidencias finales en develop |
| [PR #7](https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2/pull/7) | Integración de evidencias en main |
| [PR #8](https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2/pull/8) | Actualización de documentación del proyecto en develop |
| [PR #9](https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2/pull/9) | Integración de documentación en main |
| [PR #10](https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2/pull/10) | Consolidación del informe, evidencias Newman y corrección de configuración Maven |
| [PR #11](https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2/pull/11) | Integración de las mejoras anteriores en main |

### 13.3. Integración de las mejoras de Postman

Las mejoras relacionadas con las variables dinámicas, la cobertura de operaciones Swagger/OpenAPI y la actualización documental se desarrollaron en la rama:

`feature/postman-variables-dinamicas`

Flujo previsto de integración:

`feature/postman-variables-dinamicas → develop → main`

La integración definitiva de esta rama y la comprobación del workflow correspondiente se encuentran pendientes al momento de esta actualización documental.

## 14. Estado del proyecto y conclusiones

Se completaron las actividades de diseño, implementación, ejecución y documentación de pruebas correspondientes al alcance académico desarrollado durante las Unidades 2 y 3.

Los principales resultados del proceso de aseguramiento de calidad fueron:

1. La suite automatizada alcanzó 55 pruebas exitosas, sin fallos, errores ni omisiones, distribuidas en 20 pruebas unitarias de servicios, tres pruebas directas de controlador y 32 pruebas de API REST mediante MockMvc.

2. La cobertura global alcanzó el 98 % de instrucciones, el 98,97 % de líneas y el 100 % de ramas. La capa de servicios obtuvo el 100 % de cobertura de líneas, superando en 40 puntos porcentuales el umbral mínimo exigido.

3. La colección Postman contiene 30 solicitudes organizadas en tres recursos y 73 validaciones exitosas. Las ejecuciones mediante Postman Runner y Newman conservaron estos resultados antes y después de incorporar las variables dinámicas.

4. La variable material_id permite capturar y reutilizar automáticamente el identificador del material temporal en seis solicitudes dependientes. El flujo completo obtuvo 16 de 16 validaciones exitosas, incluidas dentro de las 73 validaciones totales.

5. La comparación entre la documentación Swagger/OpenAPI y la colección Postman permitió verificar la cobertura de las siete operaciones HTTP documentadas, alcanzando el 100 % dentro del alcance evaluado.

6. Se conservaron dos reportes JSON de Newman, correspondientes a las versiones original y actualizada de la colección. Ambos fueron validados y sometidos a una revisión preventiva de información sensible.

7. La integración continua mediante GitHub Actions permitió automatizar las pruebas Maven, verificar el cumplimiento del umbral de cobertura y publicar los resultados como artefactos. La ejecución de Newman se realizó localmente.

8. Se documentaron cuatro hallazgos técnicos y sus respectivas correcciones. Dos hallazgos conservan actividades de verificación pendientes relacionadas con la validación directa en la capa de servicios.

9. El informe final incorpora métricas complementarias, análisis crítico de resultados, una estimación descriptiva de densidad histórica de defectos, 15 riesgos identificados y un plan de mejora compuesto por 20 acciones y 20 indicadores de seguimiento.

10. La documentación, las evidencias y el historial de control de versiones fortalecen la trazabilidad y reproducibilidad del proceso de aseguramiento de calidad.

### 14.1. Limitaciones y oportunidades de mejora

Los resultados obtenidos corresponden al alcance funcional implementado y evaluado. Una cobertura elevada y una tasa de éxito del 100 % no garantizan la ausencia absoluta de defectos.

Las principales oportunidades de mejora incluyen:

- Incorporar Newman al workflow de GitHub Actions.
- Fortalecer las validaciones directas de la capa de servicios.
- Ampliar las pruebas de seguridad, rendimiento y concurrencia.
- Incorporar pruebas de mutación.
- Mejorar el aislamiento de datos y reducir la dependencia del orden de ejecución.
- Fortalecer el registro histórico y seguimiento de defectos.
- Evaluar periódicamente los indicadores del plan de mejora.

El proyecto constituye una implementación académica de referencia. Las funcionalidades no implementadas y los requisitos propios de un entorno de producción requieren desarrollo y validación adicionales.

El análisis detallado de los resultados, hallazgos, riesgos, lecciones aprendidas y acciones de mejora se encuentra disponible en el [informe final de calidad](docs/pruebas/informe_final.md).

## 15. Repositorio

**Proyecto:** BiblioUni.

**Asignatura:** Pruebas de Software.

**Institución:** Uniempresarial.

**Unidades:** 2 y 3.

**Repositorio GitHub:**

https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2
