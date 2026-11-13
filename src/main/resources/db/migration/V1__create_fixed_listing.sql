CREATE TABLE fixed_listing (
    id          UUID                        PRIMARY KEY,
    title       VARCHAR(100)                NOT NULL,
    description VARCHAR(1000)               NOT NULL,
    price       NUMERIC(10, 2)              NOT NULL,
    status      VARCHAR(20)                 NOT NULL,
    created_at  TIMESTAMP(6) WITH TIME ZONE NOT NULL
);
