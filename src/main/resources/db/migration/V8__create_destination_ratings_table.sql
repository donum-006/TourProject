CREATE TABLE IF NOT EXISTS destination_ratings (
                                                   id BIGSERIAL PRIMARY KEY,
                                                   destination_id BIGINT NOT NULL,
                                                   user_id BIGINT NOT NULL,
                                                   stars INT NOT NULL CHECK (stars >= 1 AND stars <= 5),
                                                   comment VARCHAR(500),
                                                   created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                                   updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                                   CONSTRAINT uq_destination_user_rating UNIQUE (destination_id, user_id)
);

CREATE INDEX IF NOT EXISTS idx_destination_ratings_destination_id
    ON destination_ratings (destination_id);