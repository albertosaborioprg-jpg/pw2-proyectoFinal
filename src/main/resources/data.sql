INSERT INTO users (
    username,
    email,
    password,
    name,
    last_name,
    telephone,
    address,
    type
)
VALUES (
           'john_doe',
           'john@gmail.com',
           '$2a$12$CdxKbiQ3GsCgt34LLsM8ZejgUFk47tVwDwLFtFqKT26mEo9abb2Jq',
           'John',
           'Doe',
           '8888-8888',
           'Calle 17, Avenida 4 Bis, 20101',
           'REGULAR'
       ),
    (   'bto',
        'bto@gmail.com',
        '$2a$12$UhtfFfAU23b9e5c1tE64RusL1BMB8YWip9JdWIUwt.RAwrSpwYJtq',
        'Alberto',
        'Saborio',
        '84041817',
        'Calle 17, Avenida 4 Bis, 20101',
        'ADMIN'

)
    ON DUPLICATE KEY UPDATE email = email;

INSERT INTO products (name, sku, description, image_url, price, stock, thumbnail_url, dimensions) VALUES
        (
        'Balón de Fútbol Americano',
        'SPO-AMF-001',
        'Balón clásico utilizado en partidos de fútbol americano.',
        'https://cdn.dummyjson.com/product-images/sports-accessories/american-football/thumbnail.webp',
        19.99,
        53,
        'https://cdn.dummyjson.com/product-images/sports-accessories/american-football/thumbnail.webp',
        '{"width": 28.0, "height": 15.0, "depth": 15.0}'
        ),
        (
        'Pelota de Béisbol',
        'SPO-BSB-001',
        'Pelota oficial de béisbol diseñada para lanzar, batear y atrapar.',
        'https://cdn.dummyjson.com/product-images/sports-accessories/baseball-ball/thumbnail.webp',
        8.99,
        100,
        'https://cdn.dummyjson.com/product-images/sports-accessories/baseball-ball/thumbnail.webp',
        '{"width": 7.4, "height": 7.4, "depth": 7.4}'
        ),
        (
        'Guante de Béisbol',
        'SPO-BSG-001',
        'Guante protector utilizado por jugadores de béisbol.',
        'https://cdn.dummyjson.com/product-images/sports-accessories/baseball-glove/thumbnail.webp',
        24.99,
        35,
        'https://cdn.dummyjson.com/product-images/sports-accessories/baseball-glove/thumbnail.webp',
        '{"width": 30.0, "height": 22.0, "depth": 10.0}'
        ),
        (
        'Balón de Baloncesto',
        'SPO-BKB-001',
        'Balón oficial para entrenamientos y partidos de baloncesto.',
        'https://cdn.dummyjson.com/product-images/sports-accessories/basketball/thumbnail.webp',
        17.99,
        75,
        'https://cdn.dummyjson.com/product-images/sports-accessories/basketball/thumbnail.webp',
        '{"width": 24.0, "height": 24.0, "depth": 24.0}'
        ),
        (
        'Aro de Baloncesto',
        'SPO-BKR-001',
        'Aro metálico resistente para canastas de baloncesto.',
        'https://cdn.dummyjson.com/product-images/sports-accessories/basketball-rim/thumbnail.webp',
        39.99,
        20,
        'https://cdn.dummyjson.com/product-images/sports-accessories/basketball-rim/thumbnail.webp',
        '{"width": 45.0, "height": 10.0, "depth": 45.0}'
        ),
        (
        'Pelota de Cricket',
        'SPO-CRK-001',
        'Pelota profesional para prácticas y competiciones de cricket.',
        'https://cdn.dummyjson.com/product-images/sports-accessories/cricket-ball/thumbnail.webp',
        12.99,
        40,
        'https://cdn.dummyjson.com/product-images/sports-accessories/cricket-ball/thumbnail.webp',
        '{"width": 7.2, "height": 7.2, "depth": 7.2}'
        ),
        (
        'Bate de Cricket',
        'SPO-CRB-001',
        'Bate de madera equilibrado para jugadores de cricket.',
        'https://cdn.dummyjson.com/product-images/sports-accessories/cricket-bat/thumbnail.webp',
        54.99,
        18,
        'https://cdn.dummyjson.com/product-images/sports-accessories/cricket-bat/thumbnail.webp',
        '{"width": 96.0, "height": 11.0, "depth": 6.0}'
        ),
        (
        'Casco de Cricket',
        'SPO-CRH-001',
        'Casco protector con rejilla de seguridad para cricket.',
        'https://cdn.dummyjson.com/product-images/sports-accessories/cricket-helmet/thumbnail.webp',
        44.99,
        22,
        'https://cdn.dummyjson.com/product-images/sports-accessories/cricket-helmet/thumbnail.webp',
        '{"width": 28.0, "height": 26.0, "depth": 30.0}'
        ),
        (
        'Balón de Fútbol',
        'SPO-FTB-001',
        'Balón de fútbol adecuado para entrenamientos y partidos.',
        'https://cdn.dummyjson.com/product-images/sports-accessories/football/thumbnail.webp',
        15.99,
        90,
        'https://cdn.dummyjson.com/product-images/sports-accessories/football/thumbnail.webp',
        '{"width": 22.0, "height": 22.0, "depth": 22.0}'
        ),
        (
        'Pelota de Golf',
        'SPO-GLF-001',
        'Pelota de golf de alto rendimiento para juego profesional.',
        'https://cdn.dummyjson.com/product-images/sports-accessories/golf-ball/thumbnail.webp',
        4.99,
        150,
        'https://cdn.dummyjson.com/product-images/sports-accessories/golf-ball/thumbnail.webp',
        '{"width": 4.3, "height": 4.3, "depth": 4.3}'
        ),
        (
        'Palo de Golf de Hierro',
        'SPO-GLI-001',
        'Palo de golf diseñado para golpes precisos y controlados.',
        'https://cdn.dummyjson.com/product-images/sports-accessories/iron-golf/thumbnail.webp',
        89.99,
        12,
        'https://cdn.dummyjson.com/product-images/sports-accessories/iron-golf/thumbnail.webp',
        '{"width": 100.0, "height": 8.0, "depth": 3.0}'
        ),
        (
        'Pelota de Tenis',
        'SPO-TEN-001',
        'Pelota de tenis profesional con gran durabilidad.',
        'https://cdn.dummyjson.com/product-images/sports-accessories/tennis-ball/thumbnail.webp',
        6.99,
        120,
        'https://cdn.dummyjson.com/product-images/sports-accessories/tennis-ball/thumbnail.webp',
        '{"width": 6.7, "height": 6.7, "depth": 6.7}'
        ),
        (
        'Raqueta de Tenis',
        'SPO-TER-001',
        'Raqueta ligera y resistente para competición y entrenamiento.',
        'https://cdn.dummyjson.com/product-images/sports-accessories/tennis-racket/thumbnail.webp',
        79.99,
        15,
        'https://cdn.dummyjson.com/product-images/sports-accessories/tennis-racket/thumbnail.webp',
        '{"width": 68.0, "height": 27.0, "depth": 4.0}'
        ),
        (
        'Balón de Voleibol',
        'SPO-VOL-001',
        'Balón de voleibol apto para canchas interiores y playa.',
        'https://cdn.dummyjson.com/product-images/sports-accessories/volleyball/thumbnail.webp',
        14.99,
        65,
        'https://cdn.dummyjson.com/product-images/sports-accessories/volleyball/thumbnail.webp',
        '{"width": 21.0, "height": 21.0, "depth": 21.0}'
        ),
        (
        'Cricket Wicket',
        'SPO-CRW-001',
        'Juego de tres stumps y dos bails utilizado en cricket.',
        'https://cdn.dummyjson.com/product-images/sports-accessories/cricket-wicket/thumbnail.webp',
        29.99,
        25,
        'https://cdn.dummyjson.com/product-images/sports-accessories/cricket-wicket/thumbnail.webp',
        '{"width": 15.99, "height": 15.23, "depth": 22.81}'
        ),
        (
        'Feather Shuttlecock',
        'SPO-FEA-001',
        'Volante de plumas naturales para bádminton de alta velocidad.',
        'https://cdn.dummyjson.com/product-images/sports-accessories/feather-shuttlecock/thumbnail.webp',
        5.99,
        95,
        'https://cdn.dummyjson.com/product-images/sports-accessories/feather-shuttlecock/thumbnail.webp',
        '{"width": 19.63, "height": 23.73, "depth": 18.56}'
        ),
        (
        'Metal Baseball Bat',
        'SPO-MET-001',
        'Bate de béisbol de aleación metálica, ligero y duradero.',
        'https://cdn.dummyjson.com/product-images/sports-accessories/metal-baseball-bat/thumbnail.webp',
        29.99,
        16,
        'https://cdn.dummyjson.com/product-images/sports-accessories/metal-baseball-bat/thumbnail.webp',
        '{"width": 28.43, "height": 14.3, "depth": 7.36}'
        )
    ON DUPLICATE KEY UPDATE
                         name          = VALUES(name),
                         description   = VALUES(description),
                         image_url     = VALUES(image_url),
                         price         = VALUES(price),
                         stock         = VALUES(stock),
                         thumbnail_url = VALUES(thumbnail_url),
                         dimensions    = VALUES(dimensions);