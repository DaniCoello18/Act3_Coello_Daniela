
por si la base de datos no esta creada

ingresamos por consola
docker exec -it crdb-node1 ./cockroach sql --insecure

creamos la base de datos
CREATE DATABASE publicaciones_db;

para instalar 

mvn clean install

mvn spring-boot:run