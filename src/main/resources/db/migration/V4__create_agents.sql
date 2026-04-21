CREATE TABLE agents (
    id BIGSERIAL PRIMARY KEY,
    full_name VARCHAR(120) NOT NULL,
    phone VARCHAR(20) NOT NULL UNIQUE,
    email VARCHAR(120) UNIQUE,
    password_hash VARCHAR(255),
    kyc_status VARCHAR(30) NOT NULL,
    record_status VARCHAR(20) NOT NULL,
    aadhaar_document_url VARCHAR(255),
    pan_document_url VARCHAR(255),
    approved BOOLEAN NOT NULL DEFAULT FALSE,
    approval_remarks VARCHAR(500),
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL
);

CREATE INDEX idx_agents_phone ON agents(phone);
CREATE INDEX idx_agents_email ON agents(email);
CREATE INDEX idx_agents_kyc_status ON agents(kyc_status);
CREATE INDEX idx_agents_approved ON agents(approved);