🔌 RematePos-API

API REST para el Sistema de Punto de Venta RematePOS

📖 Descripción

RematePos-API es la puerta de entrada para todos los servicios del sistema rematePOS, una plataforma distribuida diseñada para la gestión eficiente de remates y comercios tipo POS. Utilizando Java y Spring Boot, esta API expone los servicios necesarios para interactuar con las funciones esenciales del sistema, tales como autenticación, gestión de usuarios, inventarios, ventas y facturación electrónica.

Diseñada con un enfoque en seguridad, escalabilidad y facilidad de integración, RematePos-API garantiza la correcta comunicación entre los microservicios que conforman el backend, y está preparada para integrarse con los requisitos legales de facturación electrónica de la DIAN.

🏗️ Características Principales

🚀 API REST para la gestión de usuarios, ventas, inventarios y facturación electrónica.

🔐 Autenticación JWT: Implementación de tokens JWT para asegurar la comunicación entre microservicios.

🧑‍💻 Enfoque Microservicios: Arquitectura desacoplada para una mayor escalabilidad y flexibilidad.

🧾 Preparada para Facturación Electrónica DIAN: Integración futura con los sistemas de la DIAN para cumplir con la normativa colombiana.

📦 Despliegue con Docker: Facilita el proceso de despliegue y escalado en contenedores.

🔧 Requisitos

Java 11+: Necesario para ejecutar la aplicación.

Docker: Usado para el despliegue del servicio en contenedores.

Maven: Para gestionar dependencias y la construcción del proyecto.

Postman/Insomnia: Herramientas recomendadas para probar los endpoints de la API.

🚀 Instalación

Clona el repositorio:

git clone https://github.com/RematePos/RematePos-API.git

Ingresa al directorio del proyecto:

cd RematePos-API

Si deseas usar Docker, construye las imágenes de los contenedores:

docker-compose up --build

Si prefieres ejecutar el proyecto localmente, asegúrate de tener Java 11+ y Maven instalados. Luego, sigue estos pasos:

Construye el proyecto:

mvn clean install

Ejecuta la aplicación:

mvn spring-boot:run

La API estará disponible en http://localhost:8080
.

🔑 Endpoints de la API
Auth Service

POST /auth/login: Inicia sesión y obtiene un JWT.

POST /auth/register: Registra un nuevo usuario en el sistema.

Sales Service

POST /sales: Registra una nueva venta.

GET /sales/{saleId}: Obtiene la información de una venta específica.

Inventory Service

GET /inventory/products/{id}: Obtiene los detalles de un producto.

PUT /inventory/stock/decrease: Actualiza el stock de un producto después de una venta.

Billing Service

POST /billing/generate: Genera la factura para una venta.

POST /billing/dian: Envía la factura electrónica al DIAN para su validación.

🤝 Contribuciones

Las contribuciones son bienvenidas. Para colaborar, sigue estos pasos:

Forkea el repositorio.

Crea una nueva rama:

git checkout -b feature/nueva-característica

Realiza tus cambios.

Haz commit de tus cambios:

git commit -am 'Añadir nueva característica'

Push a la rama:

git push origin feature/nueva-característica

Crea un Pull Request.


   
