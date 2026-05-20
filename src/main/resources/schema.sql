CREATE TABLE orders (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    trader_id VARCHAR(50) NOT NULL,
    stock VARCHAR(20) NOT NULL,
    sector VARCHAR(20) NOT NULL,
    quantity INT NOT NULL CHECK (quantity > 0),
    side VARCHAR(10) NOT NULL,
    status VARCHAR(20) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE portfolio (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    trader_id VARCHAR(50) NOT NULL,
    stock VARCHAR(20) NOT NULL,
    sector VARCHAR(20) NOT NULL,
    quantity INT NOT NULL,
    UNIQUE(trader_id, stock)
);