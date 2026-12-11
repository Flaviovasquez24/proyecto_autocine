INSERT INTO usuarios (nombre, email, password, rol, estado) VALUES
('Administrador',   'admin@cine.com',            '$2a$10$lEbEQfAJANT/M0bsrkVIruKaki6CEOTc1XYvLfZiu4zAJqn4nn7wq', 'ADMIN', 1),
('Carlos Ramírez',  'carlos.ramirez@correo.com', '$2a$10$b4NbfRZpPeBUFlCzRu/ZGehXr63xmjRILn89pNDrQARahyfFNqcV2', 'USER',  1),
('María Torres',    'maria.torres@correo.com',   '$2a$10$b4NbfRZpPeBUFlCzRu/ZGehXr63xmjRILn89pNDrQARahyfFNqcV2', 'USER',  1),
('Luis Fernández',  'luis.fernandez@correo.com', '$2a$10$b4NbfRZpPeBUFlCzRu/ZGehXr63xmjRILn89pNDrQARahyfFNqcV2', 'USER',  1),
('Ana Gutiérrez',   'ana.gutierrez@correo.com',  '$2a$10$b4NbfRZpPeBUFlCzRu/ZGehXr63xmjRILn89pNDrQARahyfFNqcV2', 'USER',  1),
('Jorge Mendoza',   'jorge.mendoza@correo.com',  '$2a$10$b4NbfRZpPeBUFlCzRu/ZGehXr63xmjRILn89pNDrQARahyfFNqcV2', 'USER',  1);

INSERT INTO categorias (descripcion, nombre) VALUES
('Tramas futuristas, tecnología avanzada y universos alternativos.', 'Ciencia Ficción'),
('Filmes diseñados para asustar, generar suspense y tensión psicológica.', 'Terror'),
('Películas humorísticas orientadas a la diversión y entretenimiento.', 'Comedia'),
('Historias profundas enfocadas en conflictos emocionales y dramáticos.', 'Drama'),
('Contenido animado por computadora o tradicional para toda la familia.', 'Animación'),
('Viajes épicos, exploración de mundos desconocidos y misiones.', 'Aventura'),
('Intriga constante, giros de guion y misterios por resolver.', 'Suspenso'),
('Mundos mágicos, criaturas mitológicas y elementos sobrenaturales.', 'Fantasía'),
('Historias de amor, relaciones de pareja y vínculos afectivos.', 'Romance');

INSERT INTO sedes (ciudad, direccion, estado, nombre, telefono) VALUES
('Lima', 'Malecón de la Marina 320, Miraflores', b'1', 'Sede Costa Verde', '987654321'),
('Lima', 'Panamericana Norte Km. 18.5, Independencia', b'1', 'Sede Norte Plaza', '912345678'),
('Lima', 'Av. Primavera 1550, Surco', b'1', 'Sede Surco Autocine', '923456789'),
('Lima', 'Av. La Molina 1180, La Molina', b'1', 'Sede La Molina', '934567890'),
('Lima', 'Av. Costanera 1050, San Miguel', b'1', 'Sede Callao Costanera', '945678901'),
('Arequipa', 'Av. Ejército 1009, Cayma', b'1', 'Sede Arequipa Mall', '956789012'),
('Trujillo', 'Av. César Vallejo 1345, Trujillo', b'1', 'Sede Trujillo Real', '967890123'),
('Piura', 'Av. Andrés Avelino Cáceres s/n, Piura', b'1', 'Sede Piura Sun', '978901234'),
('Chiclayo', 'Carretera Pimentel Km. 3, Chiclayo', b'1', 'Sede Chiclayo Park', '989012345'),
('Cusco', 'Av. de la Cultura 2502, Cusco', b'1', 'Sede Cusco Imperial', '990123456');

INSERT INTO salas (capacidad, estado, nombre, tipo, sede_id) VALUES
(60, b'1', 'Pantalla 1', 'SALA_2D', 1),
(60, b'1', 'Pantalla 2', 'SALA_3D', 1),
(50, b'1', 'Pantalla Norte 1', 'SALA_3D', 2),
(70, b'1', 'Pantalla Surco Drive', 'SALA_2D', 3),
(45, b'1', 'Pantalla Molina VIP', 'IMAX', 4),
(60, b'1', 'Pantalla Costanera', 'IMAX', 5),
(55, b'1', 'Pantalla Arequipa 1', 'IMAX', 6),
(50, b'1', 'Pantalla Trujillo 1', 'IMAX', 7),
(60, b'1', 'Pantalla Piura Sol', 'SALA_2D', 8),
(40, b'1', 'Pantalla Cusco Inca', 'SALA_3D', 10);

INSERT INTO peliculas (clasificacion, duracion_min, estado, fecha_estreno, imagen_url, sinopsis, titulo, categoria_id) VALUES
('+14', 166, b'1', '2024-03-01', 'https://image.tmdb.org/t/p/w500/8b8R8l88Qje9dn9OE8PY05Nxl1X.jpg', 'Paul Atreides se une a Chani y a los fremen mientras busca venganza.', 'Duna: Parte Dos', 2),
('+18', 148, b'1', '2024-05-22', 'https://image.tmdb.org/t/p/w500/iADOJ8Zymht2JPMoy3R7xceZprc.jpg', 'La joven Furiosa es arrebatada y cae en manos de una gran horda.', 'Furiosa: Saga Mad Max', 1),
('ATP', 96, b'1', '2024-06-14', 'https://image.tmdb.org/t/p/w500/vpnVM9B6NMmQpWeZvzLvDESb2QY.jpg', 'Regreso a la mente de la ahora adolescente Riley.', 'Intensa-Mente 2', 6),
('+14', 100, b'1', '2024-06-26', 'https://image.tmdb.org/t/p/w500/hUu9zyZmDD8VZegKi1iK1Vk0RYS.jpg', 'Cómo el mundo quedó en silencio el primer día de la invasión.', 'Un Lugar en Silencio: Día Uno', 3),
('+18', 128, b'1', '2024-07-25', 'https://image.tmdb.org/t/p/w500/8cdWjvZQUExUUTzyp4t6EDMubfO.jpg', 'Wade Wilson se esfuerza por adaptarse a la vida civil.', 'Deadpool y Wolverine', 1),
('+14', 180, b'1', '2023-07-20', 'https://image.tmdb.org/t/p/w500/8Gxv8gSFCU0XGDykEGv7zR1n2ua.jpg', 'La historia del físico J. Robert Oppenheimer y la bomba atómica.', 'Oppenheimer', 5),
('ATP', 140, b'1', '2023-06-02', 'https://image.tmdb.org/t/p/w500/8Vt6mWEReuy4Of61Lnj5Xj704m8.jpg', 'Miles Morales tropieza con una nueva red de multiversos.', 'Spider-Man: Across the Spider-Verse', 6),
('+13', 115, b'1', '2024-03-27', 'https://image.tmdb.org/t/p/w500/tMefBSflR6PGQLv7WvFPpKLZkyk.jpg', 'Kong y Godzilla se unen contra una colosal amenaza desconocida.', 'Godzilla y Kong: El Nuevo Imperio', 1),
('ATP', 94, b'1', '2024-03-07', 'https://image.tmdb.org/t/p/w500/kDp1vUBnMpe8akpaVYgj3njqYSq.jpg', 'Po se prepara para convertirse en el líder espiritual.', 'Kung Fu Panda 4', 6),
('+14', 176, b'1', '2022-03-03', 'https://image.tmdb.org/t/p/w500/74xTEgt7R36Fpooo50r9T25onhq.jpg', 'Batman investiga los rincones ocultos de Gotham.', 'The Batman', 8);

INSERT INTO confiteria (descripcion, estado, nombre, precio, stock, tipo, sede_id) VALUES
('Cancha de maíz gigante recién hecha con sal tradicional.', b'1', 'Popcorn Gigante Salado', 22.00, 150, 'SNACK', 1),
('Cancha acaramelada crujiente en presentación familiar.', b'1', 'Popcorn Caramelo Extra', 26.00, 120, 'SNACK', 1),
('Incluye 2 Popcorn medianos, 2 gaseosas y tequeños.', b'1', 'Combo Autocine Dúo', 45.00, 80, 'COMBO', 2),
('Salchicha frankfurter jumbo con queso parmesano.', b'1', 'Hot Dog Gigante Parmesano', 16.00, 90, 'COMIDA_RAPIDA', 3),
('Bastoncillos rellenos de queso con salsa huancaína.', b'1', 'Tequeños de Queso', 18.00, 100, 'SNACK', 4),
('Botella de gaseosa de 1.5 litros ideal para el auto.', b'1', 'Gaseosa Coca-Cola 1.5L', 12.00, 200, 'BEBIDA', 5),
('Agua sin gas bien fría para refrescar la función.', b'1', 'Agua Mineral 600ml', 7.00, 250, 'BEBIDA', 6),
('Bolsa de chocolates con maní de 150g.', b'1', 'Chocolates M&Ms', 10.00, 150, 'DULCE', 7),
('Totopos de maíz con dip caliente de queso cheddar.', b'1', 'Nachos con Queso', 20.00, 110, 'SNACK', 8),
('3 Canchas gigantes, 4 bebidas grandes y pizza.', b'1', 'Combo Familiar Full Auto', 75.00, 40, 'COMBO', 10);

INSERT INTO funciones (estado, fecha_hora, precio, pelicula_id, sala_id) VALUES
(b'1', '2025-04-12 21:30:00', 45.00, 3, 4),
(b'1', '2027-08-19 22:00:00', 55.00, 7, 2),
(b'1', '2024-11-05 19:15:00', 40.00, 1, 9),
(b'1', '2028-02-14 23:00:00', 70.00, 5, 1),
(b'1', '2026-06-25 18:45:00', 50.00, 10, 6),
(b'1', '2025-09-30 21:00:00', 60.00, 2, 8),
(b'0', '2027-01-11 20:30:00', 45.00, 6, 3),
(b'1', '2024-05-22 22:15:00', 55.00, 4, 10),
(b'1', '2028-10-03 19:00:00', 50.00, 9, 5),
(b'1', '2026-12-31 23:45:00', 75.00, 8, 7);