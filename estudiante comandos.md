**INSERTAR ESTUDIANTE**

INSERT INTO estudiante

(nombre, carrera, facultad, indice, fechanacimiento, fechaingreso, sexo)

VALUES

('Carlos Pérez', 'Ingeniería Civil', 'Ingeniería', 3.40, '2004-07-18', '2023-08-15', 'M');



**AGREGAR UNA COLUMNA**

ALTER TABLE estudiante

ADD correo VARCHAR(100);



**AGREGAR DOS AL MISMO TIEMPO**

ALTER TABLE estudiante

ADD correo VARCHAR(100),

ADD telefono VARCHAR(15);



**ACTUALIZAR**

UPDATE estudiante

SET correo = 'ismael@correo.com'

WHERE id = 1;



**HACER LA LLAVE PRIMARIA**

ALTER TABLE estudiante

ADD PRIMARY KEY (id);



**HACER LA LLAVE PRIMARIA Y QUE SE INCREMENTE AUTOMÁTICAMENTE**

ALTER TABLE estudiante

MODIFY id INT NOT NULL AUTO\_INCREMENT;



**HACER AMBAS COSAS**

ALTER TABLE estudiante

MODIFY id INT NOT NULL AUTO\_INCREMENT,

ADD PRIMARY KEY (id);

**Creación de la vista de estudiantes**

CREATE VIEW vw\_estudiantes\_detalle AS

SELECT e.id,

&#x20;      CONCAT(e.nombre, ' ', e.apellido) AS nombre\_completo,

&#x20;      e.fechanacimiento,

&#x20;      DAYNAME(e.fechanacimiento) AS dia\_nacimiento,

&#x20;      TIMESTAMPDIFF(YEAR, e.fechanacimiento, CURDATE()) AS edad,

&#x20;      CASE

&#x20;        WHEN TIMESTAMPDIFF(YEAR, e.fechanacimiento, CURDATE()) < 18 THEN 'Menor de 18'

&#x20;        WHEN TIMESTAMPDIFF(YEAR, e.fechanacimiento, CURDATE()) BETWEEN 18 AND 20 THEN '18-20'

&#x20;        WHEN TIMESTAMPDIFF(YEAR, e.fechanacimiento, CURDATE()) BETWEEN 21 AND 24 THEN '21-24'

&#x20;        ELSE '25 o más'

&#x20;      END AS rango\_edad,

&#x20;      e.indice\_acumulado,

&#x20;      c.nombrec AS carrera,

&#x20;      f.nombref AS facultad

FROM estudiante e, carrera c, facultad f

WHERE e.codigocarrera = c.codigocarrera

&#x20; AND c.codigo\_facultad = f.codigo\_facultad;

**CREACIÓN DE VISTA DE INGENIERÍA**

CREATE VIEW vw\_estudiantes\_ciencias\_ingenierias AS

SELECT e.id,

&#x20;      CONCAT(e.nombre, ' ', e.apellido) AS nombre\_completo,

&#x20;      e.fechanacimiento,

&#x20;      DAYNAME(e.fechanacimiento) AS dia\_nacimiento,

&#x20;      TIMESTAMPDIFF(YEAR, e.fechanacimiento, CURDATE()) AS edad,

&#x20;      CASE

&#x20;        WHEN TIMESTAMPDIFF(YEAR, e.fechanacimiento, CURDATE()) < 18 THEN 'Menor de 18'

&#x20;        WHEN TIMESTAMPDIFF(YEAR, e.fechanacimiento, CURDATE()) BETWEEN 18 AND 20 THEN '18-20'

&#x20;        WHEN TIMESTAMPDIFF(YEAR, e.fechanacimiento, CURDATE()) BETWEEN 21 AND 24 THEN '21-24'

&#x20;        ELSE '25 o más'

&#x20;      END AS rango\_edad,

&#x20;      e.indice\_acumulado,

&#x20;      c.nombrec AS carrera,

&#x20;      f.nombref AS facultad

FROM estudiante e, carrera c, facultad f

WHERE e.codigocarrera = c.codigocarrera

&#x20; AND c.codigo\_facultad = f.codigo\_facultad

&#x20; AND f.nombref = 'Ciencias e Ingenierías';





