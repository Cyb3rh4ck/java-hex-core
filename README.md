# 🛡️ Microservicio Blindaje Total (BlindajeTotal Microservice)

Bienvenido(a) al microservicio **Blindaje Total**, un proyecto que demuestra la aplicación práctica de la **Arquitectura Hexagonal (Puertos y Adaptadores)** y los principios de **Domain-Driven Design (DDD)** en un entorno moderno de **Java 17** y **Spring Boot 3.x**.

El objetivo principal es tomar una decisión crítica de negocio (si se puede vender un seguro a un cliente) aislando la lógica central (Core) de los detalles de infraestructura como las llamadas a APIs externas y la consulta a bases de datos.

---

## 🚀 Pila Tecnológica (Stack)

* **Lenguaje:** Java 17
* **Framework:** Spring Boot 3.x (Spring Web, Spring Data, Spring JDBC)
* **Diseño:** Arquitectura Hexagonal (Ports & Adapters)
* **Metodología:** Domain-Driven Design (DDD)
* **Patrones Clave:** Value Objects (`Java Records`), Entidades, Puertos (Interfaces), Adaptadores.

---

## 💎 Principios Arquitectónicos Aplicados

El diseño se estructura rigurosamente en tres capas (Dominio, Aplicación e Infraestructura), garantizando que las dependencias fluyan siempre hacia adentro, cumpliendo con el **Principio de Inversión de Dependencia (DIP)** de **SOLID**.

### I. Capa de Dominio (Domain Layer)

El corazón del sistema. **No tiene dependencias de Spring Boot ni de ninguna tecnología externa.**

* **Modelos de Dominio:** `Cliente` (Entidad).
* **Value Objects:** `BUC` y `CorreoElectronico` (`Java Records`). Encapsulan validación y son inmutables, reemplazando primitivos para dar significado al código.

### II. Capa de Aplicación (Application Layer)

Define los contratos y orquesta el flujo de negocio.

* **Puertos de Entrada (Driving Ports):** `ConsultarBlindajeTotalPort`. La interfaz que expone la funcionalidad del microservicio.
* **Puertos de Salida (Driven Ports):** `ConsultarDatosClientePort` y `ListaNegraPort`. Interfaces definidas por el Core para declarar sus necesidades de infraestructura.
* **Caso de Uso (Application Service):** `ConsultarClienteUseCase`. Implementa la lógica de orquestación, llamando a los Puertos de Salida.

### III. Capa de Infraestructura (Infrastructure Layer)

Contiene los detalles tecnológicos de Spring Boot, HTTP y BD. **Implementa los Puertos definidos por el Core.**

* **Adaptador de Entrada (Driving Adapter):** `BlindajeTotalController`. Recibe la petición HTTP, traduce el `String` a un `BUC` de Dominio y llama al Puerto de Entrada.
* **Adaptadores de Salida (Driven Adapters):**
    * `ClienteHttpAdapter`: Implementa `ConsultarDatosClientePort`. Contiene la lógica de llamada a la API externa (`RestTemplate` o `WebClient`). Mapea DTOs crudos a la Entidad `Cliente` del Dominio.
    * `ListaNegraDbAdapter`: Implementa `ListaNegraPort`. Contiene la lógica de consulta SQL a la base de datos de lista negra (`JdbcTemplate`).

---

## 🛠️ Cómo Ejecutar (Quick Start)

Este proyecto puede ejecutarse como cualquier aplicación estándar de Spring Boot.

1.  **Clonar el Repositorio:**
    ```bash
    git clone [https://www.youtube.com/watch?v=GtN6N11qSgA](https://www.youtube.com/watch?v=GtN6N11qSgA)
    cd blindajetotal-microservice
    ```
2.  **Compilar y Ejecutar:**
    ```bash
    ./mvnw clean package
    java -jar target/blindajetotal-microservice-0.0.1-SNAPSHOT.jar
    ```

### Endpoint de Prueba

Una vez iniciado, puedes probar el endpoint principal (el `buc` debe tener el formato `AAA12345678`):

```bash
# Petición: GET /v1/blindajetotal/cliente/{buc}
curl -X GET "http://localhost:8080/v1/blindajetotal/cliente/ABC123456789"