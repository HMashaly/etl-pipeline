drop schema  tracking;
drop schema IF EXISTS affiliate;
drop schema IF EXISTS merchants;


-- ========================================
-- 1️⃣ Create Schemas
-- ========================================
CREATE DATABASE IF NOT EXISTS affiliate;
CREATE DATABASE IF NOT EXISTS merchants;
CREATE DATABASE IF NOT EXISTS tracking;

-- ========================================
-- 2️⃣ Create Tables in affiliate schema
-- ========================================
USE affiliate;

CREATE TABLE IF NOT EXISTS publisher (
    affiliate_id INT AUTO_INCREMENT PRIMARY KEY,
    name         VARCHAR(150) NOT NULL,
    email        VARCHAR(150) UNIQUE NOT NULL,
    website      VARCHAR(255),
    join_date    DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    status       ENUM('active','inactive','banned') DEFAULT 'active'
);

CREATE TABLE IF NOT EXISTS affiliate_campaigns (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    affiliate_id INT NOT NULL,
    campaign_id  INT NOT NULL,
    assigned_at  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    status       ENUM('active','inactive') DEFAULT 'active',
    FOREIGN KEY (affiliate_id) REFERENCES publisher(affiliate_id)
) ENGINE=InnoDB;

-- ========================================
-- 3️⃣ Create Tables in merchants schema
-- ========================================
USE merchants;

CREATE TABLE IF NOT EXISTS merchant (
    merchant_id   INT AUTO_INCREMENT PRIMARY KEY,
    name          VARCHAR(150) NOT NULL,
    contact_email VARCHAR(150) UNIQUE,
    website       VARCHAR(255),
    country       VARCHAR(100),
    join_date     DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    status        ENUM('active','inactive') DEFAULT 'active'
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS advertiser (
    campaign_id   INT AUTO_INCREMENT PRIMARY KEY,
    merchant_id   INT NOT NULL,
    name          VARCHAR(150) NOT NULL,
    payout_type   ENUM('CPS','CPL','CPA') NOT NULL,
    payout_value  DECIMAL(10,2) NOT NULL,
    start_date    DATE NOT NULL,
    end_date      DATE,
    status        ENUM('active','paused','ended') DEFAULT 'active',
    FOREIGN KEY (merchant_id) REFERENCES merchant(merchant_id)
) ENGINE=InnoDB;

-- ========================================
-- 4️⃣ Create Tables in tracking schema
-- ========================================
USE tracking;

CREATE TABLE IF NOT EXISTS clicks (
    click_id     BIGINT AUTO_INCREMENT PRIMARY KEY,
    affiliate_id INT NOT NULL,
    campaign_id  INT NOT NULL,
    clicked_at   DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    user_ip      VARCHAR(45),
    device       VARCHAR(50),
    user_agent   VARCHAR(255),
    FOREIGN KEY (affiliate_id) REFERENCES affiliate.publisher(affiliate_id),
    FOREIGN KEY (campaign_id)  REFERENCES merchants.advertiser(campaign_id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS conversions (
    conversion_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    click_id      BIGINT NOT NULL,
    revenue       DECIMAL(10,2) NOT NULL,
    commission    DECIMAL(10,2) NOT NULL,
    status        ENUM('pending','approved','rejected') DEFAULT 'pending',
    converted_at  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (click_id) REFERENCES clicks(click_id)
) ENGINE=InnoDB;

-- ========================================
-- 5️⃣ Insert Sample Data
-- ========================================

-- Affiliates
USE affiliate;
INSERT INTO publisher (name, email, website, status) VALUES
('Alice Johnson', 'alice@example.com', 'https://aliceart.com', 'active'),
('Bob Smith', 'bob@example.com', 'https://bobrecipes.com', 'active'),
('Carol Lee', 'carol@example.com', NULL, 'inactive');

-- Merchants
USE merchants;
INSERT INTO merchant (name, contact_email, website, country, status) VALUES
('MyBag', 'contact@mybag.com', 'https://www.mybag.com', 'UK', 'active'),
('FitLife', 'info@fitlife.com', 'https://www.fitlife.com', 'US', 'active'),
('HealthyKitchen', 'support@healthykitchen.com', 'https://www.healthykitchen.com', 'US', 'active');

-- Campaigns
INSERT INTO advertiser (merchant_id, name, payout_type, payout_value, start_date, end_date, status) VALUES
(1, 'MyBag Autumn Collection', 'CPS', 15.00, '2025-09-01', '2025-12-31', 'active'),
(2, 'FitLife Protein Powder', 'CPL', 5.00, '2025-09-10', NULL, 'active'),
(3, 'Healthy Recipes eBook', 'CPA', 3.50, '2025-09-15', '2025-11-30', 'active');

-- Affiliate Campaign Assignments
USE affiliate;
INSERT INTO affiliate_campaigns (affiliate_id, campaign_id, status) VALUES
(1, 1, 'active'),
(2, 2, 'active'),
(2, 3, 'active'),
(3, 1, 'inactive');

-- Clicks
USE tracking;
INSERT INTO clicks (affiliate_id, campaign_id, user_ip, device, user_agent) VALUES
(1, 1, '192.168.1.10', 'desktop', 'Chrome'),
(2, 2, '192.168.1.11', 'mobile', 'Safari'),
(2, 3, '192.168.1.12', 'tablet', 'Firefox');

-- Conversions
INSERT INTO conversions (click_id, revenue, commission, status) VALUES
(1, 200.00, 15.00, 'approved'),
(2, 0.00, 5.00, 'approved'),
(3, 0.00, 3.50, 'pending');