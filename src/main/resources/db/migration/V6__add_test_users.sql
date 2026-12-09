INSERT INTO users (username, password, role)
VALUES
    ('fra', '$2b$12$H5CnIjIF1ZvD8BvibRH/UOl3sVSmUeXknHx3kmDOWJSubKn9NIXTK', 'ROLE_USER'),
    ('jo', '$2b$12$kxa4Mx5EcNLABc6skaVkC.dijkiFEQxJzdzRK2aFZwGN24NUcTC56', 'ROLE_ADMIN')
ON CONFLICT (username) DO NOTHING;