CREATE TABLE destinations (
                              id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                              name VARCHAR(120) NOT NULL,
                              state VARCHAR(120),
                              nearby_cities VARCHAR(255),
                              distance_from_addis NUMERIC(8, 2),
                              average_temp VARCHAR(60),
                              estimated_cost NUMERIC(12, 2),
                              category VARCHAR(80),
                              description TEXT
);