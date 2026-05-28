CREATE TABLE tb_scheduling(
    id SERIAL PRIMARY KEY,
    title VARCHAR(120) NOT NULL,
    description TEXT,
    startDate TIMESTAMP NOT NULL,
    endDate TIMESTAMP NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'AGENDADO'
    user VARCHAR(80) NOT NULL,
    createdAt TIMESTAMP NOT NULL DEFAULT NOW(),
    updateAt TIMESTAMP NOT NULL DEFAULT NOW()
    CONSTRAINT ckStatus CHECK (status IN ('AGENDADO', 'CANCELADO', CONCLUIDO))
    CONSTRAINT ckInterval CHECK (startDate < endDate)
);

CREATE INDEX idx_ag_user_start-end
    ON tb_scheduling (user, startDate, endDate); 

CREATE OR REPLACE FUNCTION setUpdateAt()
RETURN TRIGGER AS $$
BEGIN
    NEW.updateAt := NOW();
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_setUpdateAt
BEFORE UPDATE ON tb_scheduling
FOR EACH ROW
EXECUTE FUNCTION setUpdateAt()