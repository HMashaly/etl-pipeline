-- ========================================
-- Drop Schemas if Exist
-- ========================================
DROP SCHEMA IF EXISTS tracking;
DROP SCHEMA IF EXISTS affiliate;
DROP SCHEMA IF EXISTS merchant;

-- ========================================
-- Create Schemas
-- ========================================
CREATE SCHEMA IF NOT EXISTS affiliate;
CREATE SCHEMA IF NOT EXISTS merchant;
CREATE SCHEMA IF NOT EXISTS tracking;

-- ========================================
-- 2️⃣ Create Tables in affiliate schema
-- ========================================
SET SCHEMA affiliate;

CREATE TABLE IF NOT EXISTS publisher (
    affiliate_id INT PRIMARY KEY AUTO_INCREMENT,
    name         VARCHAR(150) NOT NULL,
    email        VARCHAR(150) UNIQUE NOT NULL,
    website      VARCHAR(255),
    join_date    TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
    status       VARCHAR(10) DEFAULT 'active'
);

CREATE TABLE IF NOT EXISTS affiliate_campaigns (
    id           INT PRIMARY KEY AUTO_INCREMENT,
    affiliate_id INT NOT NULL,
    campaign_id  INT NOT NULL,
    assigned_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
    status       VARCHAR(10) DEFAULT 'active',
    CONSTRAINT fk_affiliate FOREIGN KEY (affiliate_id) REFERENCES publisher(affiliate_id)
);

-- ========================================
-- 3️⃣ Create Tables in merchant schema
-- ========================================
SET SCHEMA merchant;

CREATE TABLE IF NOT EXISTS merchant.merchant_profile (
    merchant_id   INT PRIMARY KEY AUTO_INCREMENT,
    name          VARCHAR(150) NOT NULL,
    contact_email VARCHAR(150) UNIQUE,
    website       VARCHAR(255),
    country       VARCHAR(100),
    join_date     TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
    status        VARCHAR(10) DEFAULT 'active'
);

CREATE TABLE IF NOT EXISTS merchant.merchant_campaign (
    campaign_id   INT PRIMARY KEY AUTO_INCREMENT,
    merchant_id   INT NOT NULL,
    name          VARCHAR(150) NOT NULL,
    payout_type   VARCHAR(10) NOT NULL,
    payout_value  DECIMAL(10,2) NOT NULL,
    start_date    DATE NOT NULL,
    end_date      DATE,
    status        VARCHAR(10) DEFAULT 'active',
    CONSTRAINT fk_merchant FOREIGN KEY (merchant_id) REFERENCES merchant_profile(merchant_id)

);

-- ========================================
-- 4️⃣ Create Tables in tracking schema
-- ========================================
SET SCHEMA tracking;

CREATE TABLE IF NOT EXISTS clicks (
    click_id     BIGINT PRIMARY KEY AUTO_INCREMENT,
    affiliate_id INT NOT NULL,
    campaign_id  INT NOT NULL,
    clicked_at   TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
    user_ip      VARCHAR(45),
    device       VARCHAR(50),
    user_agent   VARCHAR(255),
    CONSTRAINT fk_click_affiliate FOREIGN KEY (affiliate_id)
        REFERENCES affiliate.publisher(affiliate_id),
    CONSTRAINT fk_click_campaign FOREIGN KEY (campaign_id)
        REFERENCES merchant.merchant_campaign(campaign_id)
        ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS conversions (
    conversion_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    click_id      BIGINT NOT NULL,
    revenue       DECIMAL(10,2) NOT NULL,
    commission    DECIMAL(10,2) NOT NULL,
    status        VARCHAR(10) DEFAULT 'pending',
    converted_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
    CONSTRAINT fk_conversion_click FOREIGN KEY (click_id)
        REFERENCES clicks(click_id)
        ON DELETE CASCADE
);

-- ========================================
-- 5️⃣ Insert Sample Data
-- ========================================

-- Affiliates
SET SCHEMA affiliate;
INSERT INTO publisher (name, email, website, status) VALUES
('Alice Johnson', 'alice@example.com', 'https://aliceart.com', 'active'),
('Bob Smith', 'bob@example.com', 'https://bobrecipes.com', 'active'),
('Carol Lee', 'carol@example.com', NULL, 'inactive');

INSERT INTO affiliate_campaigns (affiliate_id, campaign_id, status) VALUES
(1, 1, 'active'),
(2, 2, 'active'),
(2, 3, 'active'),
(3, 1, 'inactive');

-- Merchant
SET SCHEMA merchant;
INSERT INTO merchant_profile (name, contact_email, website, country, status) VALUES
('MyBag', 'contact@mybag.com', 'https://www.mybag.com', 'UK', 'active'),
('FitLife', 'info@fitlife.com', 'https://www.fitlife.com', 'US', 'active'),
('HealthyKitchen', 'support@healthykitchen.com', 'https://www.healthykitchen.com', 'US', 'active');

INSERT INTO merchant_campaign (merchant_id, name, payout_type, payout_value, start_date, end_date, status) VALUES
(1, 'MyBag Autumn Collection', 'CPS', 15.00, '2025-09-01', '2025-12-31', 'active'),
(2, 'FitLife Protein Powder', 'CPL', 5.00, '2025-09-10', NULL, 'active'),
(3, 'Healthy Recipes eBook', 'CPA', 3.50, '2025-09-15', '2025-11-30', 'active');

-- Clicks and Conversions
SET SCHEMA tracking;
INSERT INTO clicks (affiliate_id, campaign_id, user_ip, device, user_agent) VALUES
(1, 1, '192.168.1.10', 'desktop', 'Chrome'),
(2, 2, '192.168.1.11', 'mobile', 'Safari'),
(2, 3, '192.168.1.12', 'tablet', 'Firefox');

INSERT INTO conversions (click_id, revenue, commission, status) VALUES
(1, 200.00, 15.00, 'approved'),
(2, 0.00, 5.00, 'approved'),
(3, 0.00, 3.50, 'pending');
