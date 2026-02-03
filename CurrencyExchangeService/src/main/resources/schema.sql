DROP TABLE IF EXISTS currency_exchange;

CREATE TABLE currency_exchange (
    id BIGINT PRIMARY KEY,
    conversion_rate DOUBLE NOT NULL,
    from_currency VARCHAR(255) NOT NULL,
    to_currency VARCHAR(255) NOT NULL
);
