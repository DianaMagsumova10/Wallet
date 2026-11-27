
CREATE TABLE wallets
(
    id      uuid PRIMARY KEY,
    balance BIGINT
);
INSERT INTO wallets(id, balance)
VALUES (gen_random_uuid(), 100000),
       (gen_random_uuid(), 200000),
       (gen_random_uuid(), 300000),
       (gen_random_uuid(), 400000),
       (gen_random_uuid(), 500000),
       (gen_random_uuid(), 600000);
