CREATE TABLE sip (
    id UUID PRIMARY KEY,
    portfolio_id UUID,
    symbol VARCHAR(255),
    amount NUMERIC,
    cadence VARCHAR(50),
    start_date DATE
);