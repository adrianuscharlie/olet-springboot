-- ========================
-- USERS
-- ========================
CREATE TABLE users (
    id SERIAL PRIMARY KEY,
    email VARCHAR(255) UNIQUE NOT NULL,
    full_name VARCHAR(255) NOT NULL,
    phone_number VARCHAR(20) UNIQUE,
    dbo DATE,
    password_hash TEXT NOT NULL,
    role VARCHAR(20) CHECK (role IN ('Admin', 'User', 'Merchant')) NOT NULL,
    deleted_at TIMESTAMP NULL
);

-- ========================
-- MERCHANTS
-- ========================
CREATE TABLE merchants (
    id SERIAL PRIMARY KEY,
    user_id INT NOT NULL,
    merchant_name VARCHAR(255) NOT NULL,
    business_type VARCHAR(100),
    website VARCHAR(255),
    CONSTRAINT fk_merchant_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE
);

-- ========================
-- WALLETS
-- ========================
CREATE TABLE wallets (
    id SERIAL PRIMARY KEY,
    user_id INT UNIQUE NOT NULL, -- 1-1 relation with users
    balance NUMERIC(18,2) DEFAULT 0,
    pending_balance NUMERIC(18,2) DEFAULT 0,
    CONSTRAINT fk_wallet_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE
);

-- ========================
-- PROMOTIONS
-- ========================
CREATE TABLE promotions (
    id SERIAL PRIMARY KEY,
    code VARCHAR(50) UNIQUE NOT NULL,
    discount_value NUMERIC(5,2) NOT NULL, -- percentage
    min_spend NUMERIC(18,2),
    max_discount NUMERIC(18,2),
    is_active BOOLEAN DEFAULT true,
    max_use INT,
    valid_from TIMESTAMP,
    valid_until TIMESTAMP
);

-- ========================
-- TRANSACTIONS
-- ========================
CREATE TABLE transactions (
    id SERIAL PRIMARY KEY,
    txn_id VARCHAR(100) NOT NULL UNIQUE,
    wallet_id INT NOT NULL,
    ref_id VARCHAR(100),
    status VARCHAR(20) CHECK (status IN ('SUCCESS', 'FAILED', 'PENDING')) NOT NULL,
    amount NUMERIC(18,2) NOT NULL,
    paid_amount NUMERIC(18,2),
    type VARCHAR(20) CHECK (type IN ('WITHDRAW', 'TOPUP', 'PAYMENT', 'TRANSFER', 'BILL')) NOT NULL,
    description TEXT,
    idempotency_key VARCHAR(255),
    promo_id INT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_transaction_wallet FOREIGN KEY (wallet_id) REFERENCES wallets (id) ON DELETE CASCADE,
    CONSTRAINT fk_transaction_promo FOREIGN KEY (promo_id) REFERENCES promotions (id)
);

CREATE INDEX idx_transactions_txn_id ON transactions (txn_id);

-- ========================
-- USER PROMO USAGE
-- ========================
CREATE TABLE user_promo_usage (
    user_id INT NOT NULL,
    promo_id INT NOT NULL,
    count INT DEFAULT 0,
    PRIMARY KEY (user_id, promo_id),
    CONSTRAINT fk_usage_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE,
    CONSTRAINT fk_usage_promo FOREIGN KEY (promo_id) REFERENCES promotions (id) ON DELETE CASCADE
);
