-- PostgreSQL Dog Database Schema (String-based constraints)

-- 1. Reference Tables
CREATE TABLE breeds (
    breed_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    breed_name VARCHAR(100) UNIQUE NOT NULL,
    description TEXT,
    date_deleted DATE,
    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE suppliers (
    supplier_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    supplier_name VARCHAR(150) NOT NULL,
    contact_person VARCHAR(100),
    phone VARCHAR(20),
    email VARCHAR(100),
    address TEXT,
    date_deleted DATE,
    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE kennelling_characteristics (
    characteristic_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    characteristic_name VARCHAR(100) UNIQUE NOT NULL,
    description TEXT,
    date_deleted DATE,
    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
);

-- 2. Core Dog Table
CREATE TABLE dogs (
    dog_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    breed_id INT NOT NULL REFERENCES breeds(breed_id),
    supplier_id INT NOT NULL REFERENCES suppliers(supplier_id),
    badge_id VARCHAR(50) UNIQUE NOT NULL,
    gender VARCHAR(10) NOT NULL CHECK (gender IN ('MALE', 'FEMALE')),
    birth_date DATE NOT NULL,
    date_acquired DATE NOT NULL,
    current_status VARCHAR(20) NOT NULL,
    leaving_date DATE,
    leaving_reason VARCHAR(50),
    date_deleted DATE,
    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
);

-- 3. Junction Table for Characteristics
CREATE TABLE dog_kennelling_characteristics (
    dog_characteristic_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    dog_id INT NOT NULL REFERENCES dogs(dog_id) ON DELETE CASCADE,
    characteristic_id INT NOT NULL REFERENCES kennelling_characteristics(characteristic_id) ON DELETE CASCADE,
    notes TEXT
);

-- 4. Performance Indexes
CREATE INDEX idx_dogs_badge_id ON dogs(badge_id);
CREATE INDEX idx_dogs_current_status ON dogs(current_status);
CREATE INDEX idx_dogs_breed ON dogs(breed_id);
CREATE INDEX idx_dogs_supplier ON dogs(supplier_id);

-- 5. Constraints
CREATE UNIQUE INDEX idx_dog_kennelling_characteristics_unique ON dog_kennelling_characteristics (dog_id, characteristic_id);