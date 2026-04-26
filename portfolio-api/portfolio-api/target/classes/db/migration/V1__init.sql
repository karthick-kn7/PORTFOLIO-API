CREATE TABLE portfolios (
    id UUID PRIMARY KEY,
    client_name VARCHAR(255) NOT NULL,
    risk_profile VARCHAR(50) NOT NULL,
    cash_balance NUMERIC(19,4) DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
)