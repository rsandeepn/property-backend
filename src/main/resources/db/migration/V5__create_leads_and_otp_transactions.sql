CREATE TABLE leads (
    id BIGSERIAL PRIMARY KEY,
    buyer_name VARCHAR(120) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    property_id BIGINT NOT NULL,
    assigned_agent_id BIGINT NOT NULL,
    status VARCHAR(30) NOT NULL,
    source VARCHAR(50) NOT NULL,
    notes VARCHAR(1000),
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL
);

CREATE INDEX idx_leads_phone ON leads(phone);
CREATE INDEX idx_leads_property_id ON leads(property_id);
CREATE INDEX idx_leads_assigned_agent_id ON leads(assigned_agent_id);
CREATE INDEX idx_leads_status ON leads(status);

CREATE TABLE otp_transactions (
    id BIGSERIAL PRIMARY KEY,
    phone VARCHAR(20) NOT NULL,
    reference_id VARCHAR(40) NOT NULL UNIQUE,
    verified BOOLEAN NOT NULL DEFAULT FALSE,
    expires_at TIMESTAMP WITH TIME ZONE NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL
);

CREATE INDEX idx_otp_transactions_phone ON otp_transactions(phone);
CREATE INDEX idx_otp_transactions_reference_id ON otp_transactions(reference_id);