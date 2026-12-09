INSERT INTO users (
    username,
    email,
    password,
    name,
    last_name,
    telephone,
    type
)
VALUES (
           'john_doe',
           'john@gmail.com',
           '1234',
           'John',
           'Doe',
           '8888-8888',
           'CUSTOMER'
       )
    ON DUPLICATE KEY UPDATE email = email;