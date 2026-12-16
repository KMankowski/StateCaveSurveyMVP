CREATE DATABASE IF NOT EXISTS state_cave_survey;

USE state_cave_survey;

CREATE TABLE IF NOT EXISTS cave (
    id SMALLINT UNSIGNED
        AUTO_INCREMENT
        PRIMARY KEY,
    external_id VARCHAR(10)
        NOT NULL
        UNIQUE,
    name VARCHAR(50)
        NOT NULL
        UNIQUE,
    description TEXT
        NOT NULL,
    horizontal_length_feet INT UNSIGNED,
    vertical_depth_feet INT UNSIGNED,
    number_of_pits SMALLINT UNSIGNED,
    deepest_pit_length_feet SMALLINT UNSIGNED,
    first_submitted DATETIME
        NOT NULL
        DEFAULT CURRENT_TIMESTAMP,
    last_updated DATETIME
        NOT NULL
        DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS entrance (
    id SMALLINT UNSIGNED
        AUTO_INCREMENT
        PRIMARY KEY,
    cave_id SMALLINT UNSIGNED
        NOT NULL,
    location POINT
        NOT NULL
        SRID 4326,
    is_open BOOLEAN,

    CONSTRAINT fk_entrance_cave
        FOREIGN KEY (cave_id) REFERENCES cave (id)
        ON DELETE CASCADE
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS cave_photo (
    id MEDIUMINT UNSIGNED
        AUTO_INCREMENT
        PRIMARY KEY,
    cave_id SMALLINT UNSIGNED
        NOT NULL,
    s3_key VARCHAR(255)
        NOT NULL
        UNIQUE,
    uploaded_at DATETIME
        NOT NULL
        DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_cave_photo_cave
        FOREIGN KEY (cave_id) REFERENCES cave (id)
        ON DELETE CASCADE
) ENGINE = InnoDB;
