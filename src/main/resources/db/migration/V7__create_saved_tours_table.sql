CREATE TABLE saved_tours (
                             id BIGSERIAL PRIMARY KEY,
                             user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
                             destination_id BIGINT NOT NULL REFERENCES destinations(id) ON DELETE CASCADE,
                             planned_date DATE,
                             notes VARCHAR(500),
                             created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
                             CONSTRAINT uq_saved_tours_user_destination UNIQUE (user_id, destination_id)
);

CREATE INDEX idx_saved_tours_user_id ON saved_tours(user_id);