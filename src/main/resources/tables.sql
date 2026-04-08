CREATE TABLE IF NOT EXISTS fines (
    year INTEGER NOT NULL,
    month INTEGER NOT NULL,
    amount INTEGER NOT NULL,
    PRIMARY KEY (year, month)
);
