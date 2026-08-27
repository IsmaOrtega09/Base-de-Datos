02/06/2026 (práctica personal de consultas y creación de tablas sobre un gimnasio)



Ejercicio práctico: Base de datos de gimnasio



Base de datos



CREATE DATABASE gimnasio\_practica;

USE gimnasio\_practica;



⸻



1\. Crear las tablas



Tabla 1: plan



CREATE TABLE plan (

&#x20;   id\_plan INT,

&#x20;   nombre VARCHAR(50) NOT NULL,

&#x20;   duracion\_meses INT NOT NULL,

&#x20;   precio FLOAT NOT NULL,

&#x20;   CONSTRAINT pk\_plan PRIMARY KEY (id\_plan),

&#x20;   CONSTRAINT uq\_plan\_nombre UNIQUE (nombre),

&#x20;   CONSTRAINT chk\_plan\_duracion CHECK (duracion\_meses BETWEEN 1 AND 12),

&#x20;   CONSTRAINT chk\_plan\_precio CHECK (precio > 0)

);



⸻



Tabla 2: cliente



CREATE TABLE cliente (

&#x20;   id\_cliente INT,

&#x20;   cedula VARCHAR(20) NOT NULL,

&#x20;   nombre VARCHAR(50) NOT NULL,

&#x20;   apellido VARCHAR(50) NOT NULL,

&#x20;   sexo VARCHAR(1) NOT NULL,

&#x20;   fecha\_nacimiento DATE NOT NULL,

&#x20;   telefono VARCHAR(20),

&#x20;   CONSTRAINT pk\_cliente PRIMARY KEY (id\_cliente),

&#x20;   CONSTRAINT uq\_cliente\_cedula UNIQUE (cedula),

&#x20;   CONSTRAINT chk\_cliente\_sexo CHECK (sexo IN ('M', 'F'))

);



⸻



Tabla 3: entrenador



CREATE TABLE entrenador (

&#x20;   id\_entrenador INT,

&#x20;   cedula VARCHAR(20) NOT NULL,

&#x20;   nombre VARCHAR(50) NOT NULL,

&#x20;   apellido VARCHAR(50) NOT NULL,

&#x20;   especialidad VARCHAR(60) NOT NULL,

&#x20;   salario FLOAT NOT NULL,

&#x20;   fecha\_contratacion DATE NOT NULL,

&#x20;   CONSTRAINT pk\_entrenador PRIMARY KEY (id\_entrenador),

&#x20;   CONSTRAINT uq\_entrenador\_cedula UNIQUE (cedula),

&#x20;   CONSTRAINT chk\_entrenador\_salario CHECK (salario > 0)

);



⸻



Tabla 4: membresia



CREATE TABLE membresia (

&#x20;   id\_membresia INT,

&#x20;   id\_cliente INT NOT NULL,

&#x20;   id\_plan INT NOT NULL,

&#x20;   id\_entrenador INT NOT NULL,

&#x20;   fecha\_inicio DATE NOT NULL,

&#x20;   fecha\_fin DATE NOT NULL,

&#x20;   estado VARCHAR(20) NOT NULL,

&#x20;   CONSTRAINT pk\_membresia PRIMARY KEY (id\_membresia),

&#x20;   CONSTRAINT fk\_membresia\_cliente FOREIGN KEY (id\_cliente)

&#x20;       REFERENCES cliente(id\_cliente),

&#x20;   CONSTRAINT fk\_membresia\_plan FOREIGN KEY (id\_plan)

&#x20;       REFERENCES plan(id\_plan),

&#x20;   CONSTRAINT fk\_membresia\_entrenador FOREIGN KEY (id\_entrenador)

&#x20;       REFERENCES entrenador(id\_entrenador),

&#x20;   CONSTRAINT chk\_membresia\_estado CHECK (estado IN ('Activa', 'Vencida', 'Cancelada')),

&#x20;   CONSTRAINT chk\_membresia\_fechas CHECK (fecha\_fin > fecha\_inicio),

&#x20;   CONSTRAINT uq\_cliente\_fecha\_inicio UNIQUE (id\_cliente, fecha\_inicio)

);



⸻



2\. Insertar datos



Insertar planes



INSERT INTO plan VALUES

(1, 'Mensual Basico', 1, 1500),

(2, 'Trimestral', 3, 4000),

(3, 'Semestral', 6, 7500),

(4, 'Anual Premium', 12, 14000);



⸻



Insertar clientes



INSERT INTO cliente VALUES

(1, '001-0000010-1', 'Carlos', 'Mendez', 'M', '1998-04-12', '809-111-1111'),

(2, '001-0000011-2', 'Ana', 'Perez', 'F', '2001-09-25', '809-222-2222'),

(3, '001-0000012-3', 'Luis', 'Rodriguez', 'M', '1995-01-18', '809-333-3333'),

(4, '001-0000013-4', 'Marta', 'Gomez', 'F', '2003-06-08', '809-444-4444'),

(5, '001-0000014-5', 'Pedro', 'Santos', 'M', '1999-11-30', '809-555-5555'),

(6, '001-0000015-6', 'Laura', 'Reyes', 'F', '2000-02-14', '809-666-6666'),

(7, '001-0000016-7', 'Jose', 'Fernandez', 'M', '1997-07-20', '809-777-7777'),

(8, '001-0000017-8', 'Claudia', 'Jimenez', 'F', '2002-12-05', '809-888-8888');



⸻



Insertar entrenadores



INSERT INTO entrenador VALUES

(1, '002-0000010-1', 'Rafael', 'Torres', 'Musculacion', 35000, '2020-01-15'),

(2, '002-0000011-2', 'Carmen', 'Diaz', 'Cardio', 32000, '2021-03-10'),

(3, '002-0000012-3', 'Miguel', 'Castillo', 'Crossfit', 38000, '2019-08-22'),

(4, '002-0000013-4', 'Elena', 'Vargas', 'Yoga', 30000, '2022-05-01');



⸻



Insertar membresías



INSERT INTO membresia VALUES

(1, 1, 1, 1, '2026-05-01', '2026-06-01', 'Activa'),

(2, 2, 2, 2, '2026-04-15', '2026-07-15', 'Activa'),

(3, 3, 3, 3, '2026-01-10', '2026-07-10', 'Activa'),

(4, 4, 1, 4, '2026-03-01', '2026-04-01', 'Vencida'),

(5, 5, 4, 1, '2026-02-20', '2027-02-20', 'Activa'),

(6, 6, 2, 2, '2026-05-10', '2026-08-10', 'Activa'),

(7, 7, 1, 3, '2026-01-05', '2026-02-05', 'Vencida'),

(8, 8, 3, 4, '2026-05-12', '2026-11-12', 'Activa'),

(9, 1, 2, 1, '2026-06-02', '2026-09-02', 'Activa'),

(10, 3, 1, 3, '2026-07-15', '2026-08-15', 'Cancelada');



⸻



3\. Consultas para practicar



Hazlas primero tú. La mayoría son para resolver con la forma tradicional:



FROM tabla1 t1, tabla2 t2

WHERE t1.fk = t2.pk;



⸻



Consultas básicas



1\. Mostrar todos los planes.



2\. Mostrar todos los clientes.



3\. Mostrar nombre, apellido y teléfono de los clientes. **select nombre, apellido, telefono from cliente;**



4\. Mostrar clientes de sexo femenino.  **select nombre, sexo from cliente where sexo = 'F';**



5\. Mostrar clientes nacidos después del año 2000. **select nombre, fecha\_nacimiento from cliente where fecha\_nacimiento > '2000-12-31';**



6\. Mostrar entrenadores con salario mayor a 33000. **select nombre, salario from entrenador where salario > 33000;**



7\. Mostrar planes con precio mayor a 5000. **select nombre from plan where precio > 5000;**



8\. Mostrar membresías activas. **select estado, id\_membresia from membresia where estado = 'activa';**



9\. Mostrar membresías vencidas. **select estado, id\_membresia from membresia where estado = 'vencida';**



10\. Mostrar membresías canceladas. **select estado, id\_membresia from membresia where estado = 'Cancelada';**



⸻



4\. Consultas multitabla tradicionales



11\. Mostrar cada membresía con el nombre del cliente.



Tablas:



membresia

cliente



Condición:



membresia.id\_cliente = cliente.id\_cliente



**select membresia.id\_membresia, cliente.nombre, cliente.apellido from membresia, cliente where cliente.id\_cliente = membresia.id\_cliente;**



⸻



12\. Mostrar cada membresía con el nombre del plan.

forma 1: **select plan.nombre, membresia.id\_membresia, plan.id\_plan from membresia inner join plan on membresia.id\_plan = plan.id\_plan;**



forma 2: **select plan.nombre, plan.id\_plan, membresia.id\_membresia from plan, membresia where plan.id\_plan = membresia.id\_plan;**



Tablas:



membresia

plan



⸻



13\. Mostrar cada membresía con el entrenador asignado.



Tablas:



membresia

entrenador



forma 1: **select entrenador.nombre, membresia.id\_membresia from entrenador, membresia where entrenador.id\_entrenador = membresia.id\_entrenador;**



forma 2: **select entrenador.nombre, membresia.id\_membresia from entrenador inner join membresia on entrenador.id\_entrenador = membresia.id\_entrenador;**

⸻



14\. Mostrar cliente, plan, fecha de inicio y fecha de fin.



Tablas:



cliente

membresia

plan



**select cliente.nombre, cliente.apellido, plan.nombre as nombre\_del\_plan, membresia.fecha\_inicio, membresia.fecha\_fin from cliente, plan, membresia where cliente.id\_cliente = membresia.id\_cliente AND plan.id\_plan = membresia.id\_plan;**

⸻



15\. Mostrar cliente, entrenador y estado de la membresía.



Tablas:



cliente

membresia

entrenador



**select cliente.nombre as nombre\_cliente, entrenador.nombre as nombre\_entrenador, membresia.id\_membresia, membresia.estado from cliente, entrenador, membresia where cliente.id\_cliente = membresia.id\_cliente and entrenador.id\_entrenador = membresia.id\_entrenador;**

⸻



16\. Mostrar cliente, plan, entrenador, fecha de inicio y estado.



Tablas:



cliente

membresia

plan

entrenador



**select cliente.nombre as nombrec, plan.nombre as nombrep, entrenador.nombre as nombreE, membresia.fecha\_inicio, membresia.estado from cliente, plan, membresia, entrenador where cliente.id\_cliente = membresia.id\_cliente and plan.id\_plan = membresia.id\_plan and membresia.id\_entrenador = entrenador.id\_entrenador;**

⸻



17\. Mostrar solo las membresías activas con cliente y plan.

**select cliente.nombre as nombreC, plan.nombre as nombreP, membresia.estado from cliente, plan, membresia where cliente.id\_cliente = membresia.id\_cliente and plan.id\_plan = membresia.id\_plan and estado = 'activa';**



⸻



18\. Mostrar solo las membresías vencidas con cliente, plan y entrenador.

**select cliente.nombre as nombreC, plan.nombre as nombreP, membresia.estado from cliente, plan, membresia where cliente.id\_cliente = membresia.id\_cliente and plan.id\_plan = membresia.id\_plan and estado = 'vencida';**



⸻



19\. Mostrar clientes que tienen plan Mensual Basico.

**select cliente.nombre as nombreC, plan.nombre as nombreP from cliente, membresia, plan where cliente.id\_cliente = membresia.id\_cliente and plan.id\_plan = membresia.id\_plan and plan.nombre = 'Mensual Basico';**



⸻



20\. Mostrar clientes entrenados por Rafael Torres.

**select cliente.nombre as nombreCliente, entrenador.nombre as nombreEntrenador, entrenador.apellido as apellidoEntrenador from cliente, entrenador, membresia where membresia.id\_cliente = cliente.id\_cliente and entrenador.id\_entrenador = membresia.id\_entrenador and entrenador.nombre = 'Rafael' and entrenador.apellido = 'Torres';**



⸻



5\. Consultas con operaciones de fechas



Estas son importantes porque pediste practicar fechas.



21\. Mostrar la edad de cada cliente.



Pista en MariaDB/MySQL:



TIMESTAMPDIFF(YEAR, fecha\_nacimiento, CURDATE())



**select cliente.nombre, timestampdiff(year, fecha\_nacimiento, curdate()) as edad from cliente;**

⸻



22\. Mostrar cuántos días dura cada membresía.



Pista:



DATEDIFF(fecha\_fin, fecha\_inicio)



**select membresia.fecha\_inicio, membresia.fecha\_fin, datediff(fecha\_fin, fecha\_inicio) as duracionmembresia from membresia;**



⸻



23\. Mostrar cuántos días faltan para que termine cada membresía activa.



Pista:



DATEDIFF(fecha\_fin, CURDATE())



**select membresia.fecha\_inicio, membresia.fecha\_fin, datediff(fecha\_fin, curdate()) as tiempo\_fin from membresia;**

⸻



24\. Mostrar membresías que ya vencieron según la fecha actual.



Pista:



fecha\_fin < CURDATE()





**select cliente.nombre as nombre\_cliente, plan.nombre as nombre\_plan, membresia.fecha\_inicio, membresia.fecha\_fin, membresia.estado from cliente, plan, membresia where membresia.id\_cliente = cliente.id\_cliente and plan.id\_plan = membresia.id\_plan and membresia.fecha\_fin < now();**

⸻



25\. Mostrar membresías que vencen en los próximos 30 días.



Pista:



fecha\_fin BETWEEN CURDATE() AND DATE\_ADD(CURDATE(), INTERVAL 30 DAY)



**select plan.id\_plan, membresia.id\_membresia, membresia.fecha\_inicio, membresia.fecha\_fin, datediff(membresia.fecha\_fin, membresia.fecha\_inicio) as se\_vencen\_pronto from plan, membresia where membresia.id\_plan = plan.id\_plan and datediff(membresia.fecha\_fin, membresia.fecha\_inicio) < 90;**



⸻



26\. Mostrar clientes que tienen más de 25 años.



**select cliente.nombre as nombre\_cliente, cliente.fecha\_nacimiento, timestampdiff(year, cliente.fecha\_nacimiento, curdate()) as edad from cliente where timestampdiff(year, cliente.fecha\_nacimiento, curdate()) > 25 order by edad desc;**



⸻



27\. Mostrar entrenadores que tienen más de 4 años trabajando.



Pista:



TIMESTAMPDIFF(YEAR, fecha\_contratacion, CURDATE())



⸻



**select entrenador.nombre, entrenador.fecha\_contratacion, timestampdiff(year, entrenador.fecha\_contratacion, curdate()) as anios\_trabajando from entrenador where timestampdiff(year, entrenador.fecha\_contratacion, curdate()) > 4 order by anios\_trabajando;**



28\. Mostrar el mes y año de inicio de cada membresía.



Pista:



MONTH(fecha\_inicio)

YEAR(fecha\_inicio)



⸻



29\. Mostrar membresías iniciadas en mayo de 2026.



Pista:



MONTH(fecha\_inicio) = 5

AND YEAR(fecha\_inicio) = 2026



⸻



30\. Mostrar clientes cuya membresía inició después del 1 de mayo de 2026.



⸻



6\. Consultas con agrupaciones



31\. Contar cuántas membresías hay en total.



32\. Contar cuántas membresías hay por estado.



33\. Contar cuántos clientes tiene cada plan.



34\. Contar cuántas membresías tiene cada entrenador.



35\. Mostrar planes que tienen 2 o más membresías.



Usa:



GROUP BY

HAVING



⸻



7\. Operaciones extra



36\. Cambiar el teléfono de un cliente.



37\. Cambiar el salario de un entrenador.



38\. Cambiar una membresía de Activa a Cancelada.



39\. Agregar una columna correo a la tabla cliente.



Tipo:



VARCHAR(100)



40\. Agregar un constraint UNIQUE al correo del cliente.



⸻



Reglas importantes para hacerlo bien



Cuando crees las tablas, recuerda el orden:



1\. plan

2\. cliente

3\. entrenador

4\. membresia



Porque membresia depende de las otras tres.



Cuando insertes datos, también usa ese mismo orden.



Cuando hagas consultas multitabla tradicionales, recuerda este patrón:



SELECT columnas

FROM tabla1 a, tabla2 b

WHERE a.clave\_foranea = b.clave\_primaria;



Ejemplo:



SELECT c.nombre, c.apellido, p.nombre AS plan

FROM cliente c, membresia m, plan p

WHERE c.id\_cliente = m.id\_cliente

AND m.id\_plan = p.id\_plan;



Ahí estás conectando:



cliente → membresia

membresia → plan

