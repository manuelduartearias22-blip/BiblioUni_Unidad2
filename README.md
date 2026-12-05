
# BiblioUni — Unidades 2 y 3: Pruebas de Software

[![BiblioUni CI - Suite de pruebas](https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2/actions/workflows/tests.yml/badge.svg?branch=main)](https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2/actions/workflows/tests.yml)

## 1. Descripción del proyecto

BiblioUni es un proyecto académico desarrollado para aplicar estrategias, técnicas y herramientas de aseguramiento de calidad y pruebas de software, como parte de las Unidades 2 y 3 de la asignatura Pruebas de Software de Uniempresarial.

El proyecto utiliza Java 21, Spring Boot y Maven, e incorpora funcionalidades relacionadas con la gestión de materiales bibliográficos, solicitudes de préstamos y consulta de multas.

Durante la Unidad 2 se desarrollaron actividades de planificación, diseño de casos de prueba, pruebas unitarias y desarrollo dirigido por pruebas (TDD).

En la Unidad 3 se amplió la suite de pruebas automatizadas, incorporando pruebas de API REST con MockMvc, validaciones de contrato mediante Postman, análisis de cobertura con JaCoCo e integración continua mediante GitHub Actions.

Como actividad complementaria de la Unidad 3, se ejecutó la colección Postman mediante Newman desde la línea de comandos, obteniendo resultados consistentes con Postman Runner y generando un reporte estructurado en formato JSON.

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
| Swagger / OpenAPI | Documentación de la API |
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

La suite incluye pruebas unitarias de servicios y pruebas de controladores REST, contemplando escenarios positivos, negativos, validaciones de entrada y operaciones HTTP.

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
| Cobertura de líneas en servicios | 100 % |
| Cobertura mínima exigida en servicios | 60 % |
| Solicitudes ejecutadas en Postman | 30 |
| Validaciones exitosas en Postman | 73 |
| Validaciones fallidas en Postman | 0 |
| Solicitudes ejecutadas mediante Newman | 30 |
| Validaciones exitosas mediante Newman | 73 |
| Validaciones fallidas mediante Newman | 0 |
| Tasa de éxito de Newman | 100 % |
| Reporte de ejecución Newman | JSON generado y validado |
| Resultado de Maven | BUILD SUCCESS |
| Integración continua | Success |

Las ejecuciones de Postman Runner y Newman corresponden a la misma colección de pruebas ejecutada en momentos diferentes. Por tanto, sus resultados no representan casos de prueba independientes adicionales.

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

La cobertura representa el código ejercitado por las pruebas y no implica la ausencia absoluta de defectos.

### Evidencia de cobertura

![Cobertura final de JaCoCo](docs/pruebas/evidencia_jacoco_cobertura_final.png)

## 10. Pruebas funcionales y de contrato con Postman y Newman

La colección Postman contiene 30 solicitudes organizadas por recursos:

- Materiales.
- Préstamos.
- Multas.

Las pruebas incluyen escenarios exitosos y negativos, validaciones de códigos HTTP, estructuras JSON y comprobaciones de contrato según el tipo de respuesta.

### Instrucciones de ejecución

1. Iniciar la aplicación mediante `mvn spring-boot:run`.
2. Abrir Postman.
3. Importar la colección disponible en el repositorio.
4. Verificar que la variable de colección `base_url` tenga el valor `http://localhost:8080`.
5. Abrir Collection Runner.
6. Seleccionar las 30 solicitudes.
7. Ejecutar la colección y revisar los resultados.

[Consultar colección Postman](docs/pruebas/BiblioUni.postman_collection.json)

### Resultados de Postman

| Indicador | Resultado |
|---|---:|
| Solicitudes ejecutadas | 30 |
| Validaciones exitosas | 73 |
| Validaciones fallidas | 0 |
| Tasa de éxito de las validaciones | 100 % |

![Resultados de Postman Runner](docs/pruebas/evidencia_u3_29_postman_resultados_exitosos.png)

### Ejecución automatizada mediante Newman

Newman permite ejecutar la colección Postman desde la línea de comandos y conservar los resultados en un reporte estructurado.

Para instalar Newman:

```bash
npm install -g newman
```

En Windows PowerShell, si existen restricciones de ejecución de scripts, utilizar:

```powershell
npm.cmd install -g newman
```

Iniciar la aplicación en una terminal:

```bash
mvn spring-boot:run
```

Desde una segunda terminal, ubicada en la carpeta raíz del proyecto, ejecutar:

```bash
newman run "docs/pruebas/BiblioUni.postman_collection.json" -r cli,json --reporter-json-export "docs/pruebas/reporte_postman_newman.json"
```

En Windows PowerShell puede utilizarse:

```powershell
newman.cmd run "docs/pruebas/BiblioUni.postman_collection.json" -r cli,json --reporter-json-export "docs/pruebas/reporte_postman_newman.json"
```

### Resultados de Newman

| Indicador | Resultado |
|---|---:|
| Solicitudes ejecutadas | 30 |
| Validaciones exitosas | 73 |
| Validaciones fallidas | 0 |
| Validaciones omitidas | 0 |
| Iteraciones | 1 |
| Tasa de éxito | 100 % |
| Reporte JSON | Generado y validado |

![Resultados de ejecución Newman](docs/pruebas/evidencia_u3_newman_resultados.png)

[Consultar reporte JSON de ejecución Newman](docs/pruebas/reporte_postman_newman.json)

El reporte fue sometido a una revisión preventiva de información sensible. No se identificaron credenciales ni datos personales o confidenciales en los elementos revisados.

La ejecución de Newman se realizó en el entorno local. Su incorporación al workflow de GitHub Actions constituye una oportunidad de mejora futura.

## 11. Integración continua con GitHub Actions

El repositorio cuenta con un flujo de integración continua configurado en:

[.github/workflows/tests.yml](.github/workflows/tests.yml)

El flujo automatiza las siguientes actividades:

1. Descarga del código fuente.
2. Configuración de Java 21.
3. Ejecución de pruebas automatizadas.
4. Verificación del umbral mínimo de cobertura.
5. Generación del informe JaCoCo.
6. Publicación de los resultados como artefactos.

Los artefactos generados incluyen:

- `reporte-jacoco`: informe de cobertura.
- `resultados-pruebas`: resultados de las pruebas automatizadas.

[Consultar historial de GitHub Actions](https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2/actions)

[Consultar ejecución exitosa en main posterior al Pull Request #7](https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2/actions/runs/47464059196)

## 12. Documentación y evidencias

### Unidad 2

- [Estrategia de pruebas](docs/pruebas/estrategia.md)
- [Plan de pruebas](docs/pruebas/plan_de_pruebas.md)
- [Casos de prueba](docs/pruebas/casos_de_prueba.md)
- [Escenarios funcionales](docs/pruebas/escenarios.md)
- [Análisis de calidad ISO/IEC 25010](docs/pruebas/calidad_iso25010.md)
- [Mapa conceptual](docs/pruebas/mapa_conceptual.png)
- [Evidencias de los ciclos TDD](docs/pruebas/evidencias_tdd.md)
- [Resultados de ejecución Newman](docs/pruebas/evidencia_u3_newman_resultados.png)
- [Reporte JSON de ejecución Newman](docs/pruebas/reporte_postman_newman.json)
- [Evidencia de integración continua exitosa en main](docs/pruebas/evidencia_u3_ci_main_definitiva.png)

### Unidad 3

- [Informe final de calidad](docs/pruebas/informe_final.md)
- [Colección Postman](docs/pruebas/BiblioUni.postman_collection.json)
- [Evidencia de las 55 pruebas automatizadas](docs/pruebas/evidencia_mvn_test_55_pruebas.png)
- [Evidencia de cobertura JaCoCo](docs/pruebas/evidencia_jacoco_cobertura_final.png)
- [Resultados de Postman Runner](docs/pruebas/evidencia_u3_29_postman_resultados_exitosos.png)
- [Resultados de ejecución Newman](docs/pruebas/evidencia_u3_newman_resultados.png)
- [Reporte JSON de ejecución Newman](docs/pruebas/reporte_postman_newman.json)
- [Evidencia de integración continua exitosa en main](docs/pruebas/evidencia_u3_ci_main_definitiva.png)
- [Carpeta completa de documentación y evidencias](docs/pruebas/)
- [Historial de integración continua](https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2/actions)

## 13. Control de versiones y trazabilidad

El desarrollo se organizó mediante ramas de trabajo y Pull Requests, conservando el historial de cambios y las verificaciones automatizadas.

Flujo principal de integración:

`feature/suite-pruebas → develop → main`

| Pull Request | Propósito |
|---|---|
| [PR #4](https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2/pull/4) | Implementación de la suite de pruebas e informe final de calidad |
| [PR #5](https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2/pull/5) | Integración de la solución en main |
| [PR #6](https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2/pull/6) | Incorporación de evidencias finales en develop |
| [PR #7](https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2/pull/7) | Integración definitiva de evidencias en main |

## 14. Estado del proyecto y conclusiones

Se completaron las actividades de diseño, implementación, ejecución y documentación de pruebas correspondientes al alcance académico desarrollado durante las Unidades 2 y 3.

La suite automatizada alcanzó 55 pruebas exitosas, sin fallos, errores ni omisiones. La cobertura global de instrucciones fue del 98 %, mientras que la capa de servicios alcanzó el 100 % de cobertura de líneas.


Adicionalmente, se ejecutaron 30 solicitudes mediante Postman Runner, obteniendo 73 validaciones exitosas. La ejecución complementaria de la misma colección mediante Newman reprodujo estos resultados, con una tasa de éxito del 100 % y la generación de un reporte estructurado en formato JSON.

La integración continua mediante GitHub Actions permitió verificar automáticamente las pruebas Maven y el cumplimiento del umbral mínimo de cobertura, fortaleciendo la reproducibilidad y trazabilidad de los resultados.

Durante el proceso de aseguramiento de calidad se documentaron cuatro hallazgos técnicos, incluyendo un defecto de configuración del archivo pom.xml, cuya corrección fue verificada mediante el inicio exitoso de la aplicación, la ejecución de Newman y una nueva ejecución satisfactoria de las 55 pruebas automatizadas.

Los resultados obtenidos corresponden al alcance evaluado y no garantizan la ausencia absoluta de defectos. La incorporación de Newman a GitHub Actions y la ampliación de las pruebas de seguridad, rendimiento, concurrencia y mutación constituyen oportunidades de mejora futura.

El proyecto constituye una implementación académica de referencia. Las funcionalidades no implementadas y los requisitos propios de un entorno de producción requieren desarrollo y validación adicionales.

## 15. Repositorio

**Proyecto:** BiblioUni.

**Asignatura:** Pruebas de Software.

**Institución:** Uniempresarial.

**Unidades:** 2 y 3.

**Repositorio GitHub:**

https://github.com/manuelduartearias22-blip/BiblioUni_Unidad2
