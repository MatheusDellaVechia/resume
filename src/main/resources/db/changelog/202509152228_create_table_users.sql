-- liquibase formatted sql

-- changeset matheus_della_vechia:create-users-table
CREATE TABLE users (
                       user_id BIGINT NOT NULL,
                       name VARCHAR(100) NOT NULL,
                       email VARCHAR(150) NOT NULL UNIQUE,
                       PRIMARY KEY (user_id)
);

-- changeset matheus_della_vechia:create-user-sequence
CREATE SEQUENCE user_sequence START WITH 1 INCREMENT BY 1;