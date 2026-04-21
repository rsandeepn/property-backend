CREATE TABLE property_media (
    id BIGSERIAL PRIMARY KEY,
    property_id BIGINT NOT NULL,
    media_type VARCHAR(20) NOT NULL,
    media_url VARCHAR(500) NOT NULL,
    display_order INT NOT NULL DEFAULT 1,
    cover_image BOOLEAN NOT NULL DEFAULT FALSE,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL
);

CREATE INDEX idx_property_media_property_id ON property_media(property_id);
CREATE INDEX idx_property_media_cover_image ON property_media(cover_image);
CREATE INDEX idx_property_media_active ON property_media(active);