INSERT INTO mision (nombre, categoria, dificultad, recompensa, descripcion, completada)
VALUES
    -- MISIONES DE CAPTURA
    ('Capturar un Pikachu salvaje', 'Captura', 3, '500 monedas + Poción Super', 'Un Pikachu eléctrico está causando problemas en el Bosque Viridian. Captúralo sin dañarlo demasiado.', FALSE),
    ('Atrapar un Charizard en el Monte Corona', 'Captura', 8, '3000 monedas + Revivir x3', 'Un Charizard dominante ha tomado control del cráter del volcán. Se requiere equipo de fuego.', FALSE),
    ('Rescatar un Eevee perdido', 'Captura', 2, '300 monedas + Caramelo Raro', 'Un Eevee se ha perdido en las afueras de Ciudad Azulona. Llévalo sano y salvo al Centro Pokémon.', TRUE),
    ('Capturar un Gyarados enfurecido', 'Captura', 7, '2000 monedas + Superball x5', 'Un Gyarados está destruyendo barcos en la Ruta 19. Usa un Pokémon eléctrico para debilitarlo.', FALSE),
    ('Atrapar un Mewtwo fugitivo', 'Captura', 10, '10000 monedas + Masterball', 'Mewtwo ha escapado del Laboratorio Pokémon. ¡Extrema precaución! Nivel de poder impredecible.', FALSE),

    -- MISIONES DE ENTREGA
    ('Entregar una carta al Profesor Oak', 'Entrega', 1, '100 monedas + Pokéball x3', 'Lleva una carta urgente del Profesor Elm al Profesor Oak en Pueblo Paleta.', TRUE),
    ('Transportar medicinas a Ciudad Lavanda', 'Entrega', 4, '800 monedas + Poción Max', 'Las medicinas deben llegar antes del anochecer. Cuidado con los Pokémon fantasmas en la torre.', FALSE),
    ('Entregar el Trofeo Liga a la Reina', 'Entrega', 2, '400 monedas + Insignia Honor', 'Transporta el trofeo de la Liga Pokémon al castillo de la región para la ceremonia.', TRUE),
    ('Repartir paquetes en la Ruta 1', 'Entrega', 3, '600 monedas + Repelente Max', 'Entrega 5 paquetes a entrenadores en la Ruta 1. No te desvíes del camino.', FALSE),
    ('Llevar el Fósil Dome a Ciudad Fucsia', 'Entrega', 5, '1200 monedas + Fósil Helix', 'Transporta con cuidado el fósil recién descubierto al laboratorio de Ciudad Fucsia.', FALSE),

    -- MISIONES DE EXPLORACIÓN
    ('Explorar las Ruinas Alfa', 'Exploracion', 6, '1500 monedas + MT Psíquico', 'Investiga las ruinas antiguas en busca de inscripciones sobre Pokémon legendarios.', FALSE),
    ('Mapear la Cueva Celeste', 'Exploracion', 5, '1000 monedas + Roca Lunar', 'Crea un mapa detallado de la Cueva Celeste. Lleva repelentes y linternas.', TRUE),
    ('Descubrir un nuevo bioma en la Zona Safari', 'Exploracion', 4, '900 monedas + Cebos Especiales', 'Explora la zona norte de la Safari Zone. Documenta nuevas especies.', FALSE),
    ('Investigar fenómenos en la Torre Quemada', 'Exploracion', 7, '1800 monedas + Gafa Elegida', 'Extrañas señales de energía provienen de la torre. Investiga con equipo especializado.', FALSE),
    ('Expedición al Fondo del Mar', 'Exploracion', 9, '2500 monedas + Escama Marina', 'Bucea hasta las profundidades marinas usando HM Buceo. Busca restos del barco A-1.', FALSE),

    -- MISIONES DE COMBATE
    ('Derrotar al Líder de Gimnasio Brock', 'Combate', 4, '1000 monedas + Medalla Roca', 'Enfrenta a Brock en el Gimnasio de Ciudad Plateada. Prepara Pokémon de agua o planta.', TRUE),
    ('Vencer al Alto Mando Lorelei', 'Combate', 8, '3500 monedas + Medalla Honor', 'Desafía a Lorelei del Alto Mando en la Liga Pokémon. Cuidado con sus Pokémon de hielo.', FALSE),
    ('Ganar el Torneo de la Isla Valencia', 'Combate', 6, '2000 monedas + Cinturón de Campeón', 'Participa y gana el torneo anual. Debes vencer a 5 entrenadores consecutivos.', FALSE),
    ('Derrotar al Equipo Rocket en la Base Oculta', 'Combate', 7, '2200 monedas + Llave Secreta', 'Infiltrate en la base del Team Rocket y derrota al líder de la sucursal.', FALSE),
    ('Combate definitivo contra el Campeón Blue', 'Combate', 10, '5000 monedas + Medalla de Campeón Regional', 'El combate final por el título de Campeón. Solo los mejores entrenadores sobreviven.', TRUE);