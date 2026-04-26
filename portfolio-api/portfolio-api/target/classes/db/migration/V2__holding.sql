CREATE TABLE holdings (
    id UUID PRIMARY KEY,
    portfolio_id UUID,
    symbol VARCHAR(20),
    quantity NUMERIC(19,4),
    avg_price NUMERIC(19,4)
);