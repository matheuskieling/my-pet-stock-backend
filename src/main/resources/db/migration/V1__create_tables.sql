CREATE TABLE users (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    username VARCHAR(255) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    salt VARCHAR(64) NOT NULL
);
CREATE TABLE products (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(255) NOT NULL,
    img_path VARCHAR(255),
    total_quantity BIGINT,
    remaining_quantity BIGINT,
    opened BOOLEAN,
    quantity_per_day BIGINT,
    opening_date TIMESTAMP,
    notify_date TIMESTAMP,
    notify_window_in_days BIGINT,
    end_date TIMESTAMP,
    user_id UUID,
    CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES users(id)
);