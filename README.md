# RematePos-API

## Descripción

Backend basado en microservicios (Java/Spring Boot) para plataforma de remates tipo POS. Desplegable con Docker, expone APIs REST para autenticación, usuarios, productos y remates. Diseñado con enfoque en seguridad y preparado para futura integración de facturación electrónica según lineamientos DIAN.

### Características:
- **API REST** para interactuar con servicios de autenticación, inventarios, ventas y facturación.
- **Autenticación JWT** para asegurar la comunicación entre los microservicios.
- Diseño orientado a microservicios para facilitar la escalabilidad.
- Listo para la integración de **facturación electrónica DIAN**.

## Requisitos

- **Java 11 o superior**: Necesario para ejecutar la aplicación.
- **Docker**: Usado para el despliegue del servicio en contenedores.
- **Maven**: Para gestionar las dependencias y la construcción del proyecto.
- **Postman** o **Insomnia**: Para probar las APIs.

## Instalación

1. Clona el repositorio:
   ```bash
   git clone https://github.com/RematePos/RematePos-Backend.git

Ingresa al directorio del proyecto:

cd RematePos-Backend

Si necesitas usar Docker, construye las imágenes de los contenedores:

docker-compose up --build

Si deseas correr el proyecto localmente sin Docker:

Asegúrate de tener Java 11+ y Maven instalados.

Construye el proyecto:

mvn clean install

Ejecuta la aplicación:

mvn spring-boot:run

La API estará disponible en http://localhost:8080.

Endpoints de la API
Auth Service

POST /auth/login: Inicia sesión y obtiene un JWT.

POST /auth/register: Registra un nuevo usuario en el sistema.

Sales Service

POST /sales: Registra una nueva venta.

GET /sales/{saleId}: Obtiene la información de una venta.

Inventory Service

GET /inventory/products/{id}: Obtiene los detalles de un producto.

PUT /inventory/stock/decrease: Actualiza el stock de un producto después de una venta.

Billing Service

POST /billing/generate: Genera la factura para una venta.

DIAN

POST /billing/dian: Envía la factura electrónica al DIAN para su validación.

Contribuciones

Las contribuciones son bienvenidas. Para contribuir, por favor sigue estos pasos:

Forkea el repositorio.

Crea una nueva rama (git checkout -b feature/nueva-característica).

Realiza tus cambios.

Haz commit de tus cambios (git commit -am 'Añadir nueva característica').

Push a la rama (git push origin feature/nueva-característica).

Crea un nuevo Pull Request.

Licencia

Este proyecto está bajo la Licencia MIT. Consulta el archivo LICENSE
 para más detalles.



   
