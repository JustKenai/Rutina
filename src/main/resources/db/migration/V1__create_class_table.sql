CREATE TABLE IF NOT EXISTS rutina (
  id bigint(20) NOT NULL PRIMARY KEY AUTO_INCREMENT,
  descripcion varchar(255) NOT NULL,
  entrenador_id bigint(20) NOT NULL,
  socio_id bigint(20) DEFAULT NULL
);


INSERT INTO rutina (`id`, `descripcion`, `entrenador_id`, `socio_id`) VALUES
                                                                            (1, 'Clase de Pilates 2hrs', 1, 1),
                                                                            (2, 'Clase de Brazo 2hrs', 2, 2),
                                                                            (3, 'Clase de Fuerza 1:30hrs', 3, 3);
