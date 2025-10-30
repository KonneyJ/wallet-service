DROP TABLE IF EXISTS wallets;

CREATE TABLE IF NOT EXISTS wallets (
    id       UUID PRIMARY KEY,
    amount   INT NOT NULL
);