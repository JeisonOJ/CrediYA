CREATE TABLE public.users
(
    user_id         UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name            VARCHAR(100) NOT NULL,
    lastname         VARCHAR(100) NOT NULL,
    email           VARCHAR(150) UNIQUE NOT NULL,
    birth_date      DATE,
    address         VARCHAR(250),
    phone_number    VARCHAR(20),
    base_salary     NUMERIC(12,2) NOT NULL,
    created_at      TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);