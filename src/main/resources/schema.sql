CREATE TABLE IF NOT EXISTS masters
(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    birth_date DATE
);

CREATE TABLE IF NOT EXISTS telecasts
(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    publication_year INT,
    master_id BIGINT,
    FOREIGN KEY (master_id) REFERENCES masters(id)
);