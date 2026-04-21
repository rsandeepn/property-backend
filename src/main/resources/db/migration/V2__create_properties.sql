CREATE TABLE properties (
    id BIGSERIAL PRIMARY KEY,
    property_code VARCHAR(40) NOT NULL UNIQUE,
    title VARCHAR(160) NOT NULL,
    slug VARCHAR(180) NOT NULL UNIQUE,
    district VARCHAR(50) NOT NULL,
    category VARCHAR(30) NOT NULL,
    property_status VARCHAR(30) NOT NULL,
    verification_stage VARCHAR(40) NOT NULL,
    price NUMERIC(15,2) NOT NULL,
    land_size NUMERIC(12,2) NOT NULL,
    description VARCHAR(2000),
    survey_number VARCHAR(100),
    layout_name VARCHAR(120),
    plot_number VARCHAR(60),
    latitude NUMERIC(10,7),
    longitude NUMERIC(10,7),
    agent_id BIGINT NOT NULL,
    approved_by_admin_id BIGINT,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL
);

CREATE INDEX idx_properties_district ON properties(district);
CREATE INDEX idx_properties_category ON properties(category);
CREATE INDEX idx_properties_status ON properties(property_status);
CREATE INDEX idx_properties_slug ON properties(slug);