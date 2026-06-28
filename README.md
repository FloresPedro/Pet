Pet Management API
Este es un proyecto backend desarrollado con Java y Spring Boot que proporciona una API REST básica para la gestión y consulta de mascotas (Pet).

🚀 Tecnologías Utilizadas
Java 17 (o la versión configurada en tu build.gradle)

Spring Boot 3.x

Spring Web (para la creación de los endpoints REST)

Gradle (Gestor de dependencias y construcción)

🛠️ Requisitos Previos
Antes de ejecutar la aplicación, asegúrate de tener instalado:

Java JDK (Versión 17 o superior recomendada).

🏃 Ejecución en Local
Clona este repositorio en tu máquina local:

Bash
git clone https://github.com/FloresPedro/Pet.git
cd Pet
Compila y ejecuta la aplicación utilizando el Gradle Wrapper incluido:

Bash
./gradlew bootRun
(Si estás en Windows, utiliza gradlew.bat bootRun)

La aplicación estará disponible en: http://localhost:8080

🛣️ Endpoints de la API
La API expone sus servicios bajo el prefijo base /api/v1/pets.

1. Registrar / Actualizar una Mascota
   HTTP Method: POST

URL: /api/v1/pets

Headers: Content-Type: application/json

2. Consultar una Mascota por ID
   HTTP Method: GET

URL: /api/v1/pets/{id}

🧪 Pruebas de Integración (Postman / cURL)
Puedes probar el correcto funcionamiento de los endpoints utilizando las siguientes instrucciones curl desde tu terminal o importándolas directamente en Postman:

Crear una nueva mascota
Bash
curl --location 'http://localhost:8080/api/v1/pets' \
--header 'Content-Type: application/json' \
--data '{
"id": 123456789,
"status": "available",
"name": "Chilindrina",
"photoUrls": "https://miurldeprueba.com/mascota-chilindrina.jpg"
}'
Obtener una mascota por su ID
Bash
curl --location 'http://localhost:8080/api/v1/pets/9223372036854775807'