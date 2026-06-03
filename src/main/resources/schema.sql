CREATE TABLE IF NOT EXISTS tb_scheduling (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(120) NOT NULL,
    description TEXT,
    start_date TIMESTAMP NOT NULL,
    end_date TIMESTAMP NOT NULL,
    "user" VARCHAR(80) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'AGENDADO',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT ck_status CHECK (status IN ('AGENDADO', 'CANCELADO', 'CONCLUIDO')),
    CONSTRAINT ck_interval CHECK (start_date < end_date)
);

CREATE INDEX IF NOT EXISTS idx_ag_user_start_end ON tb_scheduling ("user", start_date, end_date);
