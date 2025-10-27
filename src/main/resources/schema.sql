DROP TABLE IF EXISTS wallets;

CREATE TABLE IF NOT EXISTS wallets (
     id       UUID PRIMARY KEY DEFAULT gen_random_uuid(),
     amount   INT NOT NULL
);