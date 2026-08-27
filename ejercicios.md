1/06/2026

**PUNTO 1.**

MySQL \[PRUEBA]> select telefono from estudiante where id like 10145335

&#x20;   -> ;

+------------+

| telefono   |

+------------+

| 8298212960 |

+------------+

1 row in set (0.034 sec)



**PUNTO 2.**

MySQL \[PRUEBA]> select telefono from estudiante where id like 10145336 or id like 10145338;

+------------+

| telefono   |

+------------+

| 8295551111 |

| 8295555555 |

+------------+

2 rows in set (0.018 sec)



**PUNTO 3.**

MySQL \[PRUEBA]> select carrera.nombrec, estudiante.id from estudiante, carrera where estudiante.codigocarrera = carrera.codigocarrera and estudiante.id like 10145335;

+------------------------+----------+

| nombrec                | id       |

+------------------------+----------+

| Ingenería Telemática   | 10145335 |

+------------------------+----------+    



**PUNTO 4A.**

MySQL \[PRUEBA]> select estudiante.nombre, estudiante.apellido, estudiante.codigocarrera, carrera.nombrec from estudiante, carrera where estudiante.codigocarrera = carrera.codigocarrera;

+----------------+----------------+---------------+-----------------------------+

| nombre         | apellido       | codigocarrera | nombrec                     |

+----------------+----------------+---------------+-----------------------------+

| Ismael Ricardo | Ortega Almonte |             1 | Ingenería Telemática        |

| Ana            | Martínez       |             1 | Ingenería Telemática        |

| Luis           | Fernández      |             1 | Ingenería Telemática        |

| Sofía          | Ramírez        |             4 | Medicina General            |

| Andrés         | Morales        |             4 | Medicina General            |

| Clara          | Torres         |             7 | Filosofía                   |

| Miguel         | Pérez          |             7 | Filosofía                   |

| Daniela        | Castillo       |             8 | Administración de Empresas  |

| José           | Martínez       |             8 | Administración de Empresas  |

+----------------+----------------+---------------+-----------------------------+

9 rows in set (0.001 sec)



**PUNTO 4B.**

MySQL \[PRUEBA]> select estudiante.nombre, estudiante.apellido, estudiante.codigocarrera, carrera.nombrec from estudiante, carrera where estudiante.codigocarrera = carrera.codigocarrera order by estudiante.nombre asc;

+----------------+----------------+---------------+-----------------------------+

| nombre         | apellido       | codigocarrera | nombrec                     |

+----------------+----------------+---------------+-----------------------------+

| Ana            | Martínez       |             1 | Ingenería Telemática        |

| Andrés         | Morales        |             4 | Medicina General            |

| Clara          | Torres         |             7 | Filosofía                   |

| Daniela        | Castillo       |             8 | Administración de Empresas  |

| Ismael Ricardo | Ortega Almonte |             1 | Ingenería Telemática        |

| José           | Martínez       |             8 | Administración de Empresas  |

| Luis           | Fernández      |             1 | Ingenería Telemática        |

| Miguel         | Pérez          |             7 | Filosofía                   |

| Sofía          | Ramírez        |             4 | Medicina General            |

+----------------+----------------+---------------+-----------------------------+

9 rows in set (0.021 sec)



MySQL [PRUEBA]> select estudiante.nombre, estudiante.apellido, estudiante.codigocarrera, carrera.nombrec from estudiante, carrera where estudiante.codigocarrera = carrera.codigocarrera order by estudiante.apellido, estudiante.nombre;
+----------------+----------------+---------------+-----------------------------+
| nombre         | apellido       | codigocarrera | nombrec                     |
+----------------+----------------+---------------+-----------------------------+
| Daniela        | Castillo       |             8 | Administración de Empresas  |
| Luis           | Fernández      |             1 | Ingenería Telemática        |
| Ana            | Martínez       |             1 | Ingenería Telemática        |
| José           | Martínez       |             8 | Administración de Empresas  |
| Andrés         | Morales        |             4 | Medicina General            |
| Ismael Ricardo | Ortega Almonte |             1 | Ingenería Telemática        |
| Miguel         | Pérez          |             7 | Filosofía                   |
| Sofía          | Ramírez        |             4 | Medicina General            |
| Clara          | Torres         |             7 | Filosofía                   |
+----------------+----------------+---------------+-----------------------------+
9 rows in set (0.000 sec)



**PUNTO 4C.**

MySQL \[PRUEBA]> select estudiante.id, estudiante.nombre, estudiante.apellido, estudiante.codigocarrera, carrera.nombrec from estudiante, carrera where estudiante.codigocarrera = carrera.codigocarrera order by estudiante.id asc;

+----------+----------------+----------------+---------------+-----------------------------+

| id       | nombre         | apellido       | codigocarrera | nombrec                     |

+----------+----------------+----------------+---------------+-----------------------------+

| 10145335 | Ismael Ricardo | Ortega Almonte |             1 | Ingenería Telemática        |

| 10145336 | Ana            | Martínez       |             1 | Ingenería Telemática        |

| 10145337 | Luis           | Fernández      |             1 | Ingenería Telemática        |

| 10145338 | Sofía          | Ramírez        |             4 | Medicina General            |

| 10145339 | Andrés         | Morales        |             4 | Medicina General            |

| 10145340 | Clara          | Torres         |             7 | Filosofía                   |

| 10145341 | Miguel         | Pérez          |             7 | Filosofía                   |

| 10145342 | Daniela        | Castillo       |             8 | Administración de Empresas  |

| 10145343 | José           | Martínez       |             8 | Administración de Empresas  |

+----------+----------------+----------------+---------------+-----------------------------+

9 rows in set (0.001 sec)

**PUNTO 5.**
MySQL [PRUEBA]> select estudiante.nombre, estudiante.apellido, estudiante.codigocarrera, carrera.nombrec, timestampdiff(YEAR, estudiante.fechanacimiento, CURDATE()) as edad from estudiante, carrera where estudiante.codigocarrera = carrera.codigocarrera order by carrera.nombrec, edad desc;
+----------------+----------------+---------------+-----------------------------+------+
| nombre         | apellido       | codigocarrera | nombrec                     | edad |
+----------------+----------------+---------------+-----------------------------+------+
| José           | Martínez       |             8 | Administración de Empresas  |   23 |
| Daniela        | Castillo       |             8 | Administración de Empresas  |   22 |
| Miguel         | Pérez          |             7 | Filosofía                   |   22 |
| Clara          | Torres         |             7 | Filosofía                   |   21 |
| Ismael Ricardo | Ortega Almonte |             1 | Ingenería Telemática        |   23 |
| Luis           | Fernández      |             1 | Ingenería Telemática        |   23 |
| Ana            | Martínez       |             1 | Ingenería Telemática        |   21 |
| Sofía          | Ramírez        |             4 | Medicina General            |   23 |
| Andrés         | Morales        |             4 | Medicina General            |   23 |
+----------------+----------------+---------------+-----------------------------+------+
9 rows in set (0.001 sec)

**PUNTO 6.**
MySQL [PRUEBA]> select estudiante.nombre, estudiante.apellido, timestampdiff(YEAR, estudiante.fechanacimiento, CURDATE()) as edad from estudiante where timestampdiff(YEAR, estudiante.fechanacimiento, CURDATE()) between 21 AND 24 order by edad asc;
+----------------+----------------+------+
| nombre         | apellido       | edad |
+----------------+----------------+------+
| Ana            | Martínez       |   21 |
| Clara          | Torres         |   21 |
| Miguel         | Pérez          |   22 |
| Daniela        | Castillo       |   22 |
| Ismael Ricardo | Ortega Almonte |   23 |
| Luis           | Fernández      |   23 |
| Sofía          | Ramírez        |   23 |
| Andrés         | Morales        |   23 |
| José           | Martínez       |   23 |
+----------------+----------------+------+
9 rows in set (0.002 sec)


**PUNTO 7.**
MySQL [PRUEBA]> select estudiante.nombre, estudiante.apellido from estudiante where estudiante.apellido like "%EZ";
+--------+------------+
| nombre | apellido   |
+--------+------------+
| Ana    | Martínez   |
| Luis   | Fernández  |
| Sofía  | Ramírez    |
| Miguel | Pérez      |
| José   | Martínez   |
+--------+------------+
5 rows in set (0.018 sec)

**PUNTO 8. (Dos formas)**
MySQL [PRUEBA]> select carrera.nombrec from carrera, facultad where carrera.codigo_facultad = facultad.codigo_facultad AND facultad.nombref like 'Ciencias e Ingenierías';
+------------------------+
| nombrec                |
+------------------------+
| Ingenería Telemática   |
+------------------------+
1 row in set (0.000 sec)

MySQL [PRUEBA]> select carrera.nombrec from carrera, facultad where carrera.codigo_facultad = facultad.codigo_facultad AND facultad.nombref like '%Ingenierías%';
+------------------------+
| nombrec                |
+------------------------+
| Ingenería Telemática   |
+------------------------+
1 row in set (0.001 sec)