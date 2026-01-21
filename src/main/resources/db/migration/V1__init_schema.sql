-- Enable UUID generation extension
CREATE EXTENSION IF NOT EXISTS pgcrypto;

-- Create countries table
CREATE TABLE countries (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    code VARCHAR(10) UNIQUE NOT NULL,
    name VARCHAR(255) NOT NULL
);

-- Create currencies table
CREATE TABLE currencies (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    code VARCHAR(10) UNIQUE NOT NULL,
    name VARCHAR(255) NOT NULL
);

-- Create places table
CREATE TABLE places (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    country_id UUID NOT NULL,
    name VARCHAR(255) NOT NULL,
    CONSTRAINT fk_places_country FOREIGN KEY (country_id) REFERENCES countries(id) ON DELETE CASCADE
);

-- Create journeys table
CREATE TABLE journeys (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(255) NOT NULL,
    description TEXT,
    country_id UUID NOT NULL,
    place_id UUID,  -- NOT a foreign key - intentional design
    currency_id UUID NOT NULL,
    from_date DATE,
    to_date DATE,
    amount BIGINT,
    duration_day INT,
    duration_night INT,
    status VARCHAR(50),
    image_url TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_journeys_country FOREIGN KEY (country_id) REFERENCES countries(id) ON DELETE RESTRICT,
    CONSTRAINT fk_journeys_currency FOREIGN KEY (currency_id) REFERENCES currencies(id) ON DELETE RESTRICT
);

-- Create indexes for better query performance
CREATE INDEX idx_places_country_id ON places(country_id);
CREATE INDEX idx_journeys_country_id ON journeys(country_id);
CREATE INDEX idx_journeys_currency_id ON journeys(currency_id);
