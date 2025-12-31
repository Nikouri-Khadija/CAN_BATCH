-- =========================
-- TABLE SPECTATOR
-- =========================
DROP TABLE IF EXISTS spectator;

CREATE TABLE spectator (
                           spectator_id VARCHAR(50) PRIMARY KEY,
                           age INTEGER,
                           nationality VARCHAR(100),
                           ticket_type VARCHAR(50),
                           total_matches INTEGER,
                           category VARCHAR(100)
);

CREATE INDEX idx_nationality ON spectator(nationality);
CREATE INDEX idx_category ON spectator(category);

-- =========================
-- TABLE ENTRY
-- =========================
DROP TABLE IF EXISTS entry;

CREATE TABLE entry (
                       id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       spectator_id VARCHAR(50),
                       match_id VARCHAR(50),
                       entry_time TIMESTAMP,
                       gate VARCHAR(10),
                       ticket_number VARCHAR(50),
                       tribune VARCHAR(50),
                       bloc VARCHAR(10),
                       rang INTEGER,
                       siege INTEGER
);
